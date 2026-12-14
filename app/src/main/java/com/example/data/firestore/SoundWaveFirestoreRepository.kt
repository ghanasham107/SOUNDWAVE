package com.example.data.firestore

import android.content.Context
import com.example.R
import com.example.model.AudioQuality
import com.example.model.LikedTrack
import com.example.model.RecentPlayEntry
import com.example.model.Track
import com.example.model.UserPlaylist
import com.example.model.UserProfile
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.firebase.firestore.Query
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await

class SoundWaveFirestoreRepository(
    private val db: FirebaseFirestore,
    private val auth: FirebaseAuth = Firebase.auth
) {
    constructor(context: Context) : this(
        FirebaseFirestore.getInstance(
            context.applicationContext.getString(R.string.firestore_database_id)
        )
    )

    private fun requireUserId(): String {
        return auth.currentUser?.uid
            ?: throw IllegalStateException("User must be signed in with Google before accessing Firestore.")
    }

    private fun sanitizeDocId(raw: String): String {
        val cleaned = raw.replace(Regex("[^a-zA-Z0-9_\\-]"), "_").take(100)
        return cleaned.ifBlank { "track_${System.currentTimeMillis()}" }
    }

    // --- USER PROFILE ---

    fun observeUserProfile(userId: String): Flow<UserProfile?> = flow {
        val path = "users/$userId"
        emitAll(
            db.collection("users").document(userId)
                .snapshots()
                .map { snapshot ->
                    if (snapshot.exists()) {
                        snapshot.toObject(UserProfile::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                    } else {
                        null
                    }
                }
                .catch { error ->
                    logStreamErrorIfActive(error, OperationType.GET, path, userId)
                    throw error
                }
        )
    }

    suspend fun ensureUserProfileExists(
        displayName: String,
        photoUrl: String?
    ): Result<UserProfile> {
        val uid = auth.currentUser?.uid ?: return Result.failure(IllegalStateException("Not authenticated"))
        val path = "users/$uid"
        return try {
            val docRef = db.collection("users").document(uid)
            val snap = docRef.get().await()
            if (snap.exists()) {
                val existing = snap.toObject(UserProfile::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                if (existing != null) return Result.success(existing)
            }
            val safeName = displayName.trim().ifBlank { "SoundWave Listener" }.take(80)
            val payload = mutableMapOf<String, Any>(
                "userId" to uid,
                "displayName" to safeName,
                "preferredLanguages" to listOf("English", "Hindi", "Kannada", "Malayalam", "Tamil", "Telugu"),
                "onboardingCompleted" to false,
                "audioQuality" to AudioQuality.LOSSLESS.name,
                "offlineMode" to false,
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp()
            )
            if (!photoUrl.isNullOrBlank()) {
                payload["photoUrl"] = photoUrl.take(500)
            }
            docRef.set(payload).await()
            Result.success(
                UserProfile(
                    id = uid,
                    userId = uid,
                    displayName = safeName,
                    photoUrl = photoUrl?.take(500),
                    preferredLanguages = listOf("English", "Hindi", "Kannada", "Malayalam", "Tamil", "Telugu"),
                    onboardingCompleted = false,
                    audioQuality = AudioQuality.LOSSLESS.name,
                    offlineMode = false
                )
            )
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, path)
            Result.failure(e)
        }
    }

    suspend fun updateLanguagePreferences(
        languages: List<String>,
        onboardingCompleted: Boolean = true
    ): Result<Unit> {
        val uid = auth.currentUser?.uid ?: return Result.failure(IllegalStateException("Not authenticated"))
        val path = "users/$uid"
        return try {
            val bounded = languages.distinct().take(20)
            db.collection("users").document(uid).update(
                mapOf(
                    "preferredLanguages" to bounded,
                    "onboardingCompleted" to onboardingCompleted,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, path)
            Result.failure(e)
        }
    }

    suspend fun updatePlaybackSettings(
        audioQuality: AudioQuality,
        offlineMode: Boolean
    ): Result<Unit> {
        val uid = auth.currentUser?.uid ?: return Result.failure(IllegalStateException("Not authenticated"))
        val path = "users/$uid"
        return try {
            db.collection("users").document(uid).update(
                mapOf(
                    "audioQuality" to audioQuality.name,
                    "offlineMode" to offlineMode,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, path)
            Result.failure(e)
        }
    }

    // --- LIKED TRACKS ---

    fun observeLikedTracks(userId: String): Flow<List<LikedTrack>> = flow {
        val path = "users/$userId/liked_tracks"
        emitAll(
            db.collection("users").document(userId).collection("liked_tracks")
                .orderBy("createdAt", Query.Direction.DESCENDING)
                .snapshots()
                .map { snapshot ->
                    snapshot.toObjects(LikedTrack::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                }
                .catch { error ->
                    logStreamErrorIfActive(error, OperationType.LIST, path, userId)
                    throw error
                }
        )
    }

    suspend fun likeTrack(track: Track): Result<Unit> {
        var docPath = "users/unauthenticated/liked_tracks"
        return try {
            val uid = requireUserId()
            val docId = sanitizeDocId(track.id)
            val docRef = db.collection("users").document(uid).collection("liked_tracks").document(docId)
            docPath = docRef.path
            val payload = mapOf(
                "userId" to uid,
                "trackId" to docId,
                "title" to track.title.ifBlank { "Untitled" }.take(140),
                "artist" to track.artist.ifBlank { "Unknown Artist" }.take(140),
                "album" to track.album.take(140),
                "language" to track.language.ifBlank { "English" }.take(40),
                "durationMs" to track.durationMs.coerceIn(1_000L, 3_600_000L),
                "coverUrl" to track.coverUrl?.take(500),
                "previewUrl" to track.previewUrl?.take(500),
                "accentHex" to track.accentHex,
                "createdAt" to FieldValue.serverTimestamp()
            ).filterValues { it != null }
            docRef.set(payload).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun unlikeTrack(trackId: String): Result<Unit> {
        var docPath = "users/unauthenticated/liked_tracks"
        return try {
            val uid = requireUserId()
            val docId = sanitizeDocId(trackId)
            val docRef = db.collection("users").document(uid).collection("liked_tracks").document(docId)
            docPath = docRef.path
            docRef.delete().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, docPath)
            Result.failure(e)
        }
    }

    // --- USER PLAYLISTS ---

    fun observePlaylists(userId: String): Flow<List<UserPlaylist>> = flow {
        val path = "users/$userId/playlists"
        emitAll(
            db.collection("users").document(userId).collection("playlists")
                .orderBy("updatedAt", Query.Direction.DESCENDING)
                .snapshots()
                .map { snapshot ->
                    snapshot.toObjects(UserPlaylist::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                }
                .catch { error ->
                    logStreamErrorIfActive(error, OperationType.LIST, path, userId)
                    throw error
                }
        )
    }

    suspend fun createPlaylist(
        name: String,
        description: String,
        initialTrackIds: List<String> = emptyList(),
        coverColorHex: Long = 0xFF1DB954L
    ): Result<Unit> {
        var docPath = "users/unauthenticated/playlists"
        return try {
            val uid = requireUserId()
            val safeName = name.trim().take(80)
            require(safeName.isNotEmpty()) { "Playlist name cannot be empty" }
            val docRef = db.collection("users").document(uid).collection("playlists").document()
            docPath = docRef.path
            val payload = mapOf(
                "userId" to uid,
                "name" to safeName,
                "description" to description.trim().take(300),
                "trackIds" to initialTrackIds.distinct().take(100),
                "coverColorHex" to coverColorHex,
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp()
            )
            docRef.set(payload).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun addTrackToPlaylist(playlist: UserPlaylist, trackId: String): Result<Unit> {
        var docPath = "users/unauthenticated/playlists"
        return try {
            val uid = requireUserId()
            require(playlist.id.isNotBlank()) { "Playlist ID is blank" }
            val docRef = db.collection("users").document(uid).collection("playlists").document(playlist.id)
            docPath = docRef.path
            val updatedIds = (playlist.trackIds + trackId).distinct().take(100)
            docRef.update(
                mapOf(
                    "trackIds" to updatedIds,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun deletePlaylist(playlistId: String): Result<Unit> {
        var docPath = "users/unauthenticated/playlists"
        return try {
            val uid = requireUserId()
            require(playlistId.isNotBlank()) { "Playlist ID is blank" }
            val docRef = db.collection("users").document(uid).collection("playlists").document(playlistId)
            docPath = docRef.path
            docRef.delete().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, docPath)
            Result.failure(e)
        }
    }

    // --- RECENTLY PLAYED ---

    fun observeRecentlyPlayed(userId: String): Flow<List<RecentPlayEntry>> = flow {
        val path = "users/$userId/recently_played"
        emitAll(
            db.collection("users").document(userId).collection("recently_played")
                .orderBy("playedAt", Query.Direction.DESCENDING)
                .limit(20)
                .snapshots()
                .map { snapshot ->
                    snapshot.toObjects(RecentPlayEntry::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                }
                .catch { error ->
                    logStreamErrorIfActive(error, OperationType.LIST, path, userId)
                    throw error
                }
        )
    }

    suspend fun recordRecentPlay(track: Track): Result<Unit> {
        var docPath = "users/unauthenticated/recently_played"
        return try {
            val uid = requireUserId()
            val docId = sanitizeDocId(track.id)
            val docRef = db.collection("users").document(uid).collection("recently_played").document(docId)
            docPath = docRef.path
            val payload = mapOf(
                "userId" to uid,
                "trackId" to docId,
                "title" to track.title.ifBlank { "Untitled" }.take(140),
                "artist" to track.artist.ifBlank { "Unknown Artist" }.take(140),
                "language" to track.language.ifBlank { "English" }.take(40),
                "coverUrl" to track.coverUrl?.take(500),
                "accentHex" to track.accentHex,
                "playedAt" to FieldValue.serverTimestamp()
            ).filterValues { it != null }
            docRef.set(payload).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, docPath)
            Result.failure(e)
        }
    }

    suspend fun deleteRecentPlay(entryId: String): Result<Unit> {
        var docPath = "users/unauthenticated/recently_played"
        return try {
            val uid = requireUserId()
            val docId = sanitizeDocId(entryId)
            val docRef = db.collection("users").document(uid).collection("recently_played").document(docId)
            docPath = docRef.path
            docRef.delete().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, docPath)
            Result.failure(e)
        }
    }

    suspend fun clearRecentlyPlayed(entryIds: List<String>): Result<Unit> {
        var docPath = "users/unauthenticated/recently_played"
        return try {
            val uid = requireUserId()
            val col = db.collection("users").document(uid).collection("recently_played")
            docPath = col.path
            for (rawId in entryIds) {
                val docId = sanitizeDocId(rawId)
                col.document(docId).delete().await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, docPath)
            Result.failure(e)
        }
    }

    private fun logStreamErrorIfActive(
        error: Throwable,
        operationType: OperationType,
        path: String,
        expectedUid: String
    ) {
        val firestoreError = generateSequence(error) { it.cause }
            .filterIsInstance<FirebaseFirestoreException>()
            .firstOrNull()
        if (firestoreError == null && error is CancellationException) throw error
        val exceptionToLog = firestoreError ?: (error as? Exception)
        if (exceptionToLog != null && auth.currentUser?.uid == expectedUid) {
            handleFirestoreError(exceptionToLog, operationType, path)
        }
    }
}
