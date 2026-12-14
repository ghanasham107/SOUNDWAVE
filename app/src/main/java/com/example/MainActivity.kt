package com.example

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Color as AndroidColor
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateIntAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DownloadDone
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LibraryMusic
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.DownloadForOffline
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.LibraryMusic
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.credentials.CredentialManager
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.auth.signOutFromSoundWave
import com.example.data.firestore.SoundWaveFirestoreRepository
import com.example.data.local.SoundWaveDatabase
import com.example.model.AudioQuality
import com.example.model.EditorialPlaylist
import com.example.model.Track
import com.example.player.SoundWavePlaybackRegistry
import com.example.player.SoundWavePlaybackService
import com.example.ui.components.AddToPlaylistSheet
import com.example.ui.components.MiniPlayerBar
import com.example.ui.components.PlayerCustomizeSheet
import com.example.ui.screens.CreatePlaylistDialog
import com.example.ui.screens.DownloadsScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LanguageSelectionScreen
import com.example.ui.screens.LibraryScreen
import com.example.ui.screens.LoginScreen
import com.example.ui.screens.NowPlayingScreen
import com.example.ui.screens.PlaylistDetailScreen
import com.example.ui.screens.ProfileSettingsSheet
import com.example.ui.screens.SearchScreen
import com.example.ui.theme.AmoledBlack
import com.example.ui.theme.EchoAccentBlue
import com.example.ui.theme.EchoActivePill
import com.example.ui.theme.EchoBorderSubtle
import com.example.ui.theme.EchoPillSurface
import com.example.ui.theme.SoundWaveTheme
import com.example.ui.theme.SurfaceDark1
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.viewmodel.SoundWaveViewModel
import com.example.viewmodel.UiState
import com.example.viewmodel.toTrack
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestore

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(AndroidColor.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(AndroidColor.TRANSPARENT)
        )
        setContent {
            SoundWaveTheme {
                SoundWaveAppRoot()
            }
        }
    }

    override fun startActivity(intent: Intent?) {
        if (isBlockedExternalMusicRedirect(intent)) return
        super.startActivity(intent)
    }

    override fun startActivity(intent: Intent?, options: Bundle?) {
        if (isBlockedExternalMusicRedirect(intent)) return
        super.startActivity(intent, options)
    }

    private fun isBlockedExternalMusicRedirect(intent: Intent?): Boolean {
        if (intent?.action != Intent.ACTION_VIEW) return false
        val scheme = intent.data?.scheme?.lowercase().orEmpty()
        val host = intent.data?.host?.lowercase().orEmpty()
        return scheme == "vnd.youtube" ||
            host.contains("youtube.com") ||
            host.contains("youtu.be") ||
            host.contains("googlevideo.com") ||
            host.contains("ytimg.com")
    }
}

private enum class SoundWaveTab(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
) {
    HOME("home", "Home", Icons.Filled.Home, Icons.Outlined.Home),
    SEARCH("search", "Search", Icons.Filled.Search, Icons.Outlined.Search),
    LIBRARY("library", "Library", Icons.Filled.LibraryMusic, Icons.Outlined.LibraryMusic),
    DOWNLOADS("downloads", "Offline", Icons.Filled.DownloadDone, Icons.Outlined.DownloadForOffline)
}

private data class ActivePlaylistView(
    val title: String,
    val subtitle: String,
    val accentHex: Long,
    val coverRes: Int? = null,
    val tracks: List<Track>
)

private sealed interface ActivePlaylistSource {
    data class Editorial(val playlistId: String) : ActivePlaylistSource
    data class Language(val languageName: String) : ActivePlaylistSource
    data class Country(val countryCode: String) : ActivePlaylistSource
    data class Creator(val creatorId: String) : ActivePlaylistSource
    data class ChartPlaylist(val playlistId: String) : ActivePlaylistSource
    data object Liked : ActivePlaylistSource
    data class User(val playlistId: String) : ActivePlaylistSource
}

@Composable
private fun SoundWaveAppRoot() {
    var currentUser by remember { mutableStateOf<FirebaseUser?>(Firebase.auth.currentUser) }

    DisposableEffect(Unit) {
        val listener = FirebaseAuth.AuthStateListener { auth ->
            currentUser = auth.currentUser
        }
        Firebase.auth.addAuthStateListener(listener)
        onDispose { Firebase.auth.removeAuthStateListener(listener) }
    }

    val user = currentUser
    if (user == null) {
        LoginScreen(
            onAuthSuccess = {
                currentUser = Firebase.auth.currentUser
            }
        )
    } else {
        val uid = user.uid
        key(uid) {
            SoundWaveAuthenticatedShell(
                currentUser = user,
                currentUserId = uid
            )
        }
    }
}

@Composable
private fun SoundWaveAuthenticatedShell(
    currentUser: FirebaseUser,
    currentUserId: String
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val credentialManager = remember(context) { CredentialManager.create(context) }

    val viewModel: SoundWaveViewModel = viewModel(
        key = currentUserId,
        factory = viewModelFactory {
            initializer {
                val app = checkNotNull(this[APPLICATION_KEY]) {
                    "APPLICATION_KEY missing from CreationExtras"
                }
                val databaseId = app.getString(R.string.firestore_database_id)
                val firestore = FirebaseFirestore.getInstance(databaseId)
                val firestoreRepo = SoundWaveFirestoreRepository(firestore)
                val spotifyRepo = SoundWavePlaybackRegistry.getSpotifyRepository()
                val downloadDao = SoundWaveDatabase.getInstance(app).downloadedTrackDao()
                val playerEngine = SoundWavePlaybackRegistry.getPlayerEngine(app)
                SoundWaveViewModel(
                    appContext = app,
                    currentUserId = currentUserId,
                    userDisplayName = currentUser.displayName ?: "SoundWave Listener",
                    userPhotoUrl = currentUser.photoUrl?.toString(),
                    firestoreRepository = firestoreRepo,
                    spotifyRepository = spotifyRepo,
                    downloadDao = downloadDao,
                    playerEngine = playerEngine
                )
            }
        }
    )

    val notificationPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { /* Background playback continues smoothly whether granted or denied */ }

    LaunchedEffect(Unit) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            val granted = ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.POST_NOTIFICATIONS
            ) == PackageManager.PERMISSION_GRANTED
            if (!granted) {
                notificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
            }
        }
    }

    val profileState by viewModel.profileState.collectAsStateWithLifecycle()
    val likedTracks by viewModel.likedTracks.collectAsStateWithLifecycle()
    val userPlaylists by viewModel.userPlaylists.collectAsStateWithLifecycle()
    val recentlyPlayed by viewModel.recentlyPlayed.collectAsStateWithLifecycle()
    val downloadedTracks by viewModel.downloadedTracks.collectAsStateWithLifecycle()
    val downloadingProgress by viewModel.downloadingProgress.collectAsStateWithLifecycle()
    val playbackState by viewModel.playbackState.collectAsStateWithLifecycle()
    val catalogTracks by viewModel.catalogTracks.collectAsStateWithLifecycle()
    val spotifyStatus by viewModel.spotifyStatus.collectAsStateWithLifecycle()
    val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()
    val searchResults by viewModel.searchResults.collectAsStateWithLifecycle()
    val recentSearches by viewModel.recentSearches.collectAsStateWithLifecycle()
    val isSearching by viewModel.isSearching.collectAsStateWithLifecycle()
    val isRefreshingTrends by viewModel.isRefreshingTrends.collectAsStateWithLifecycle()
    val lastUpdatedLabel by viewModel.lastUpdatedLabel.collectAsStateWithLifecycle()
    val snackbarMessage by viewModel.snackbarMessage.collectAsStateWithLifecycle()
    val playerUiConfig by viewModel.playerUiConfig.collectAsStateWithLifecycle()

    val lifecycleOwner = LocalLifecycleOwner.current
    DisposableEffect(lifecycleOwner, viewModel) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) {
                viewModel.onAppResumed()
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }

    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(snackbarMessage) {
        val msg = snackbarMessage ?: return@LaunchedEffect
        snackbarHostState.showSnackbar(msg)
        viewModel.consumeMessage()
    }

    LaunchedEffect(playbackState.errorMessage) {
        val err = playbackState.errorMessage ?: return@LaunchedEffect
        snackbarHostState.showSnackbar(err)
        viewModel.playerEngine.clearError()
    }

    val profile = (profileState as? UiState.Success)?.data
    val preferredLanguages = profile?.preferredLanguages?.ifEmpty {
        listOf("English", "Hindi", "Kannada", "Malayalam", "Tamil", "Telugu")
    } ?: listOf("English", "Hindi", "Kannada", "Malayalam", "Tamil", "Telugu")
    val audioQuality = AudioQuality.fromRaw(profile?.audioQuality)
    val offlineMode = profile?.offlineMode == true

    if (profileState is UiState.Loading) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(AmoledBlack),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator(color = EchoAccentBlue)
        }
        return
    }

    if (profile != null && !profile.onboardingCompleted) {
        LanguageSelectionScreen(
            initialSelection = preferredLanguages,
            isOnboarding = true,
            onConfirmSelection = { chosen ->
                viewModel.saveLanguagePreferences(chosen)
            }
        )
        return
    }

    var currentTab by remember { mutableStateOf(SoundWaveTab.HOME) }
    var activePlaylistSource by remember { mutableStateOf<ActivePlaylistSource?>(null) }
    var showNowPlaying by remember { mutableStateOf(false) }
    var showLanguageEditor by remember { mutableStateOf(false) }
    var showProfileSheet by remember { mutableStateOf(false) }
    var showPlayerCustomizeFromSettings by remember { mutableStateOf(false) }
    var trackForPlaylistSheet by remember { mutableStateOf<Track?>(null) }
    var showCreatePlaylistFromSheet by remember { mutableStateOf(false) }

    val likedIds = remember(likedTracks) { likedTracks.map { it.trackId }.toSet() }
    val downloadedIds = remember(downloadedTracks) { downloadedTracks.map { it.trackId }.toSet() }
    val editorialPlaylists = remember(preferredLanguages, catalogTracks, downloadedIds) {
        viewModel.getAllEditorialPlaylists()
    }

    val activePlaylistView: ActivePlaylistView? = remember(
        activePlaylistSource,
        editorialPlaylists,
        catalogTracks,
        likedTracks,
        userPlaylists,
        downloadedTracks
    ) {
        when (val src = activePlaylistSource) {
            null -> null
            is ActivePlaylistSource.Editorial -> {
                val pl = editorialPlaylists.firstOrNull { it.id == src.playlistId }
                pl?.let {
                    ActivePlaylistView(
                        title = it.title,
                        subtitle = it.subtitle,
                        accentHex = it.accentHex,
                        coverRes = it.coverRes,
                        tracks = viewModel.resolveTracksByIds(it.trackIds)
                    )
                }
            }
            is ActivePlaylistSource.Language -> {
                val pl = viewModel.buildLanguagePlaylist(src.languageName)
                ActivePlaylistView(
                    title = pl.title,
                    subtitle = pl.subtitle,
                    accentHex = pl.accentHex,
                    coverRes = pl.coverRes,
                    tracks = viewModel.resolveTracksByIds(pl.trackIds)
                )
            }
            is ActivePlaylistSource.Country -> {
                val pl = viewModel.buildCountryPlaylist(src.countryCode)
                ActivePlaylistView(
                    title = pl.title,
                    subtitle = pl.subtitle,
                    accentHex = pl.accentHex,
                    coverRes = pl.coverRes,
                    tracks = viewModel.resolveTracksByIds(pl.trackIds)
                )
            }
            is ActivePlaylistSource.Creator -> {
                val pl = viewModel.buildCreatorPlaylist(src.creatorId)
                ActivePlaylistView(
                    title = pl.title,
                    subtitle = pl.subtitle,
                    accentHex = pl.accentHex,
                    coverRes = pl.coverRes,
                    tracks = viewModel.resolveTracksByIds(pl.trackIds)
                )
            }
            is ActivePlaylistSource.ChartPlaylist -> {
                val pl = viewModel.buildChartPlaylist(src.playlistId)
                ActivePlaylistView(
                    title = pl.title,
                    subtitle = pl.subtitle,
                    accentHex = pl.accentHex,
                    coverRes = pl.coverRes,
                    tracks = viewModel.resolveTracksByIds(pl.trackIds)
                )
            }
            ActivePlaylistSource.Liked -> ActivePlaylistView(
                title = "Liked Songs",
                subtitle = "Your cloud-synced favorites across devices",
                accentHex = 0xFF7C4DFF,
                tracks = likedTracks.map { it.toTrack() }
            )
            is ActivePlaylistSource.User -> {
                val userPl = userPlaylists.firstOrNull { it.id == src.playlistId }
                userPl?.let {
                    ActivePlaylistView(
                        title = it.name,
                        subtitle = it.description.ifBlank { "Custom SoundWave Playlist" },
                        accentHex = it.coverColorHex,
                        tracks = viewModel.resolveTracksByIds(it.trackIds)
                    )
                }
            }
        }
    }

    val hasMiniPlayer = playbackState.currentTrack != null
    val listBottomPadding = if (hasMiniPlayer) 188.dp else 112.dp

    val openEditorialPlaylist: (EditorialPlaylist) -> Unit = { pl ->
        when {
            pl.id.startsWith("sp_chart_") -> {
                viewModel.ensureChartPlaylistLoaded(pl.id)
            }
            pl.id.startsWith("creator_") -> {
                viewModel.ensureCreatorTracksLoaded(pl.id.removePrefix("creator_"))
            }
            pl.id == "pl_hanuman_ansh" -> {
                viewModel.ensureHanumanAnshTracksLoaded()
            }
            pl.id == "pl_indian_creators_bangers_mega" -> {
                viewModel.refreshMusicCatalog()
            }
        }
        activePlaylistSource = ActivePlaylistSource.Editorial(pl.id)
    }

    val openLanguagePlaylist: (String) -> Unit = { langName ->
        viewModel.ensureLanguageTracksLoaded(langName)
        activePlaylistSource = ActivePlaylistSource.Language(langName)
    }

    val openCountryPlaylist: (String) -> Unit = { countryCode ->
        viewModel.ensureCountryTracksLoaded(countryCode)
        activePlaylistSource = ActivePlaylistSource.Country(countryCode)
    }

    val openCreatorPlaylist: (String) -> Unit = { creatorId ->
        viewModel.ensureCreatorTracksLoaded(creatorId)
        activePlaylistSource = ActivePlaylistSource.Creator(creatorId)
    }

    val openChartPlaylist: (String) -> Unit = { playlistId ->
        viewModel.ensureChartPlaylistLoaded(playlistId)
        activePlaylistSource = ActivePlaylistSource.ChartPlaylist(playlistId)
    }

    val openLikedSongs: () -> Unit = {
        activePlaylistSource = ActivePlaylistSource.Liked
    }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(AmoledBlack)
    ) {
        val isExpanded = maxWidth >= 720.dp

        Scaffold(
            containerColor = AmoledBlack,
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
            snackbarHost = {
                SnackbarHost(
                    hostState = snackbarHostState,
                    modifier = Modifier
                        .navigationBarsPadding()
                        .padding(bottom = if (hasMiniPlayer) 152.dp else 84.dp)
                )
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (isExpanded) {
                    NavigationRail(
                        containerColor = SurfaceDark1,
                        contentColor = TextPrimary,
                        modifier = Modifier
                            .fillMaxHeight()
                            .windowInsetsPadding(WindowInsets.navigationBars)
                    ) {
                        Spacer(modifier = Modifier.weight(0.2f))
                        SoundWaveTab.entries.forEach { tab ->
                            val selected = currentTab == tab && activePlaylistView == null
                            NavigationRailItem(
                                selected = selected,
                                onClick = {
                                    activePlaylistSource = null
                                    currentTab = tab
                                },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = tab.label
                                    )
                                },
                                label = { Text(tab.label) },
                                colors = NavigationRailItemDefaults.colors(
                                    selectedIconColor = TextPrimary,
                                    selectedTextColor = TextPrimary,
                                    indicatorColor = EchoActivePill,
                                    unselectedIconColor = TextSecondary,
                                    unselectedTextColor = TextSecondary
                                )
                            )
                        }
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }

                Box(modifier = Modifier.weight(1f).fillMaxHeight()) {
                    val playlistView = activePlaylistView
                    if (playlistView != null) {
                        PlaylistDetailScreen(
                            title = playlistView.title,
                            subtitle = playlistView.subtitle,
                            accentHex = playlistView.accentHex,
                            coverRes = playlistView.coverRes,
                            tracks = playlistView.tracks,
                            likedTrackIds = likedIds,
                            downloadedTrackIds = downloadedIds,
                            downloadingProgress = downloadingProgress,
                            playbackState = playbackState,
                            onBack = { activePlaylistSource = null },
                            onPlayAll = { shuffle ->
                                val list = if (shuffle) playlistView.tracks.shuffled() else playlistView.tracks
                                val firstPlayable = list.firstOrNull { t ->
                                    t.isFullLengthStream ||
                                        !t.youtubeVideoId.isNullOrBlank() ||
                                        !t.previewUrl.isNullOrBlank() ||
                                        t.id in downloadedIds
                                } ?: list.firstOrNull()
                                firstPlayable?.let {
                                    viewModel.playTrack(it, list, playlistView.title, autoSkipUnavailable = true)
                                }
                            },
                            onPausePlayback = { viewModel.playerEngine.pausePlayback() },
                            onDownloadAll = {
                                viewModel.downloadPlaylistTracks(playlistView.tracks, playlistView.title)
                            },
                            onPlayTrack = { track ->
                                viewModel.playTrack(track, playlistView.tracks, playlistView.title)
                            },
                            onToggleLike = { viewModel.toggleLikeTrack(it) },
                            onDownloadTrack = { viewModel.downloadTrack(it) },
                            onAddToPlaylist = { trackForPlaylistSheet = it },
                            bottomPadding = listBottomPadding
                        )
                    } else {
                        when (currentTab) {
                            SoundWaveTab.HOME -> HomeScreen(
                                displayName = profile?.displayName ?: currentUser.displayName ?: "Listener",
                                photoUrl = profile?.photoUrl ?: currentUser.photoUrl?.toString(),
                                preferredLanguages = preferredLanguages,
                                spotifyStatus = spotifyStatus,
                                isRefreshingTrends = isRefreshingTrends,
                                lastUpdatedLabel = lastUpdatedLabel,
                                editorialPlaylists = editorialPlaylists,
                                allTracks = catalogTracks,
                                likedTrackIds = likedIds,
                                downloadedTrackIds = downloadedIds,
                                downloadingProgress = downloadingProgress,
                                recentlyPlayed = recentlyPlayed,
                                playbackState = playbackState,
                                onOpenProfile = { showProfileSheet = true },
                                onOpenLanguagePicker = { showLanguageEditor = true },
                                onRefreshMusic = { viewModel.refreshMusicCatalog() },
                                onOpenLikedSongs = openLikedSongs,
                                onOpenDownloads = { currentTab = SoundWaveTab.DOWNLOADS },
                                onOpenPlaylist = openEditorialPlaylist,
                                onOpenLanguagePlaylist = openLanguagePlaylist,
                                onOpenCountryPlaylist = openCountryPlaylist,
                                onOpenCreatorPlaylist = openCreatorPlaylist,
                                onOpenChartPlaylist = openChartPlaylist,
                                onPlayTrack = { track, queue, title ->
                                    viewModel.playTrack(track, queue, title)
                                },
                                onToggleLike = { viewModel.toggleLikeTrack(it) },
                                onDownloadTrack = { viewModel.downloadTrack(it) },
                                onAddToPlaylist = { trackForPlaylistSheet = it },
                                bottomPadding = listBottomPadding
                            )

                            SoundWaveTab.SEARCH -> SearchScreen(
                                query = searchQuery,
                                searchResults = searchResults,
                                isSearching = isSearching,
                                spotifyStatus = spotifyStatus,
                                recentlyPlayed = recentlyPlayed,
                                recentSearches = recentSearches,
                                likedTrackIds = likedIds,
                                downloadedTrackIds = downloadedIds,
                                downloadingProgress = downloadingProgress,
                                playbackState = playbackState,
                                onQueryChange = { viewModel.updateSearchQuery(it) },
                                onCommitSearchQuery = { viewModel.commitSearchQuery(it) },
                                onRemoveSearchHistory = { viewModel.removeSearchHistory(it) },
                                onClearSearchHistory = { viewModel.clearSearchHistory() },
                                onPlayRecentEntry = { viewModel.playRecentEntry(it) },
                                onRemoveRecentPlay = { viewModel.removeRecentPlay(it) },
                                onClearMusicHistory = { viewModel.clearMusicHistory() },
                                onPlayTrack = { track, queue, title ->
                                    viewModel.playTrack(track, queue, title)
                                },
                                onToggleLike = { viewModel.toggleLikeTrack(it) },
                                onDownloadTrack = { viewModel.downloadTrack(it) },
                                onAddToPlaylist = { trackForPlaylistSheet = it },
                                bottomPadding = listBottomPadding
                            )

                            SoundWaveTab.LIBRARY -> LibraryScreen(
                                displayName = profile?.displayName ?: currentUser.displayName ?: "Listener",
                                photoUrl = profile?.photoUrl ?: currentUser.photoUrl?.toString(),
                                likedCount = likedTracks.size,
                                downloadedCount = downloadedTracks.size,
                                preferredLanguages = preferredLanguages,
                                userPlaylists = userPlaylists,
                                curatedPlaylists = editorialPlaylists,
                                onOpenProfile = { showProfileSheet = true },
                                onOpenLikedSongs = openLikedSongs,
                                onOpenDownloads = { currentTab = SoundWaveTab.DOWNLOADS },
                                onOpenLanguagePicker = { showLanguageEditor = true },
                                onOpenUserPlaylist = { userPl ->
                                    activePlaylistSource = ActivePlaylistSource.User(userPl.id)
                                },
                                onOpenEditorialPlaylist = openEditorialPlaylist,
                                onCreatePlaylist = { name, desc -> viewModel.createPlaylist(name, desc) },
                                onDeletePlaylist = { viewModel.deletePlaylist(it) },
                                onOpenCountryPlaylist = openCountryPlaylist,
                                onCustomizePlayer = { showPlayerCustomizeFromSettings = true },
                                onOpenHitsPlaylist = {
                                    editorialPlaylists.firstOrNull { it.id == "pl_every_music_2025_2026" }
                                        ?.let(openEditorialPlaylist)
                                },
                                bottomPadding = listBottomPadding
                            )

                            SoundWaveTab.DOWNLOADS -> {
                                val pack = remember(preferredLanguages, catalogTracks) {
                                    catalogTracks.filter { t ->
                                        preferredLanguages.any { it.equals(t.language, ignoreCase = true) }
                                    }.take(6)
                                }
                                DownloadsScreen(
                                    downloads = downloadedTracks,
                                    offlineModeEnabled = offlineMode,
                                    recommendedOfflinePack = pack,
                                    playbackState = playbackState,
                                    onToggleOfflineMode = { viewModel.toggleOfflineMode(it) },
                                    onDownloadRecommendedPack = {
                                        viewModel.downloadPlaylistTracks(pack, "Your Top Language Hits")
                                    },
                                    onImportDeviceSongs = { uris ->
                                        viewModel.importDeviceSongs(uris)
                                    },
                                    onPlayOfflineTrack = { track, list ->
                                        viewModel.playTrack(track, list, "Offline Downloads")
                                    },
                                    onRemoveDownload = { id, title -> viewModel.removeDownload(id, title) },
                                    bottomPadding = listBottomPadding
                                )
                            }
                        }
                    }

                    // Reference-style Floating Mini Player + Floating Pill Navigation Dock
                    if (!isExpanded) {
                        Box(
                            modifier = Modifier
                                .align(Alignment.BottomCenter)
                                .fillMaxWidth()
                                .background(
                                    Brush.verticalGradient(
                                        0.0f to Color.Transparent,
                                        0.35f to AmoledBlack.copy(alpha = 0.80f),
                                        1.0f to AmoledBlack
                                    )
                                )
                                .navigationBarsPadding()
                                .padding(horizontal = 16.dp, vertical = 10.dp)
                        ) {
                            Column(
                                modifier = Modifier.fillMaxWidth(),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                if (hasMiniPlayer) {
                                    MiniPlayerBar(
                                        playbackState = playbackState,
                                        isLiked = playbackState.currentTrack?.id in likedIds,
                                        onBarClick = { showNowPlaying = true },
                                        onPlayPauseClick = {
                                            viewModel.playerEngine.togglePlayPause()
                                        },
                                        onLikeClick = {
                                            playbackState.currentTrack?.let { viewModel.toggleLikeTrack(it) }
                                        },
                                        onNextClick = {
                                            viewModel.playerEngine.playNext(offlineOnly = offlineMode)
                                        }
                                    )
                                }

                                FloatingPillNavigationBar(
                                    currentTab = currentTab,
                                    isSubScreenOpen = activePlaylistView != null,
                                    onSelectTab = { tab ->
                                        activePlaylistSource = null
                                        currentTab = tab
                                    }
                                )
                            }
                        }
                    } else if (hasMiniPlayer) {
                        Box(
                            modifier = Modifier
                                .align(Alignment.BottomCenter)
                                .navigationBarsPadding()
                                .padding(horizontal = 24.dp, vertical = 14.dp)
                        ) {
                            MiniPlayerBar(
                                playbackState = playbackState,
                                isLiked = playbackState.currentTrack?.id in likedIds,
                                onBarClick = { showNowPlaying = true },
                                onPlayPauseClick = {
                                    viewModel.playerEngine.togglePlayPause()
                                },
                                onLikeClick = {
                                    playbackState.currentTrack?.let { viewModel.toggleLikeTrack(it) }
                                },
                                onNextClick = {
                                    viewModel.playerEngine.playNext(offlineOnly = offlineMode)
                                }
                            )
                        }
                    }
                }
            }
        }

        // Full-Screen Language Preference Editor Overlay
        AnimatedVisibility(
            visible = showLanguageEditor,
            enter = fadeIn(),
            exit = fadeOut()
        ) {
            LanguageSelectionScreen(
                initialSelection = preferredLanguages,
                isOnboarding = false,
                onConfirmSelection = { chosen ->
                    viewModel.saveLanguagePreferences(chosen)
                    showLanguageEditor = false
                },
                onBack = { showLanguageEditor = false }
            )
        }

        // Full-Screen Immersive Now Playing Overlay
        val activeTrack = playbackState.currentTrack
        if (activeTrack != null) {
            val fullHeightPx = with(LocalDensity.current) { maxHeight.roundToPx() }
            val nowPlayingOffsetPx by animateIntAsState(
                targetValue = if (showNowPlaying) 0 else fullHeightPx + 64,
                animationSpec = tween(durationMillis = 260),
                label = "now_playing_offset"
            )
            if (showNowPlaying || nowPlayingOffsetPx < fullHeightPx) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .offset { IntOffset(0, nowPlayingOffsetPx) }
                ) {
                    NowPlayingScreen(
                        playbackState = playbackState,
                        audioQuality = audioQuality,
                        playerUiConfig = playerUiConfig,
                        isLiked = activeTrack.id in likedIds,
                        isDownloaded = activeTrack.id in downloadedIds,
                        downloadProgress = downloadingProgress[activeTrack.id],
                        onUpdatePlayerUiConfig = { viewModel.updatePlayerUiConfig(it) },
                        onDismiss = { showNowPlaying = false },
                        onTogglePlayPause = { viewModel.playerEngine.togglePlayPause() },
                        onNext = { viewModel.playerEngine.playNext(offlineOnly = offlineMode) },
                        onPrevious = { viewModel.playerEngine.playPrevious(offlineOnly = offlineMode) },
                        onSeekTo = { viewModel.playerEngine.seekTo(it) },
                        onToggleShuffle = { viewModel.playerEngine.toggleShuffle() },
                        onCycleRepeat = { viewModel.playerEngine.cycleRepeatMode() },
                        onToggleLike = { viewModel.toggleLikeTrack(it) },
                        onDownloadTrack = { viewModel.downloadTrack(it) },
                        onAddToPlaylist = { trackForPlaylistSheet = it },
                        onSelectQueueTrack = { selected ->
                            viewModel.playTrack(selected, playbackState.queue, playbackState.queueTitle)
                        }
                    )
                }
            }
        }
    }

    if (showProfileSheet) {
        ProfileSettingsSheet(
            displayName = profile?.displayName ?: currentUser.displayName ?: "SoundWave Listener",
            email = currentUser.email,
            photoUrl = profile?.photoUrl ?: currentUser.photoUrl?.toString(),
            preferredLanguages = preferredLanguages,
            audioQuality = audioQuality,
            offlineMode = offlineMode,
            spotifyStatus = spotifyStatus,
            onEditLanguages = {
                showProfileSheet = false
                showLanguageEditor = true
            },
            onCustomizePlayer = {
                showProfileSheet = false
                showPlayerCustomizeFromSettings = true
            },
            onSelectQuality = { viewModel.updateAudioQuality(it) },
            onToggleOfflineMode = { viewModel.toggleOfflineMode(it) },
            onSignOut = {
                showProfileSheet = false
                signOutFromSoundWave(
                    credentialManager = credentialManager,
                    scope = scope,
                    onBeforeSignOut = {
                        viewModel.playerEngine.stopPlayback()
                        SoundWavePlaybackService.stopService(context)
                    }
                )
            },
            onDismiss = { showProfileSheet = false }
        )
    }

    if (showPlayerCustomizeFromSettings) {
        PlayerCustomizeSheet(
            config = playerUiConfig,
            trackAccentColor = playbackState.currentTrack?.let { Color(it.accentHex) } ?: EchoAccentBlue,
            onUpdateConfig = { viewModel.updatePlayerUiConfig(it) },
            onDismiss = { showPlayerCustomizeFromSettings = false }
        )
    }

    val pendingTrack = trackForPlaylistSheet
    if (pendingTrack != null) {
        AddToPlaylistSheet(
            track = pendingTrack,
            playlists = userPlaylists,
            onSelectPlaylist = { pl ->
                viewModel.addTrackToPlaylist(pl, pendingTrack)
                trackForPlaylistSheet = null
            },
            onCreateNewPlaylistClick = {
                trackForPlaylistSheet = null
                showCreatePlaylistFromSheet = true
            },
            onDismiss = { trackForPlaylistSheet = null }
        )
    }

    if (showCreatePlaylistFromSheet) {
        CreatePlaylistDialog(
            onConfirm = { name, desc ->
                viewModel.createPlaylist(name, desc)
                showCreatePlaylistFromSheet = false
            },
            onDismiss = { showCreatePlaylistFromSheet = false }
        )
    }
}

/**
 * Floating rounded pill bottom navigation dock matching the Echo Music / M3 Expressive reference.
 * Selected destination expands into a filled capsule showing icon + label; unselected show crisp icons.
 */
@Composable
private fun FloatingPillNavigationBar(
    currentTab: SoundWaveTab,
    isSubScreenOpen: Boolean,
    onSelectTab: (SoundWaveTab) -> Unit
) {
    Surface(
        shape = RoundedCornerShape(32.dp),
        color = EchoPillSurface.copy(alpha = 0.96f),
        border = BorderStroke(1.dp, EchoBorderSubtle),
        shadowElevation = 14.dp,
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp)
            .testTag("floating_pill_nav_bar")
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            SoundWaveTab.entries.forEach { tab ->
                val selected = currentTab == tab && !isSubScreenOpen
                val pillColor by animateColorAsState(
                    targetValue = if (selected) EchoActivePill else Color.Transparent,
                    animationSpec = tween(200),
                    label = "nav_pill_bg"
                )
                val iconTint by animateColorAsState(
                    targetValue = if (selected) TextPrimary else TextSecondary,
                    animationSpec = tween(200),
                    label = "nav_icon_tint"
                )

                Row(
                    modifier = Modifier
                        .height(48.dp)
                        .clip(RoundedCornerShape(24.dp))
                        .background(pillColor)
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null,
                            onClick = { onSelectTab(tab) }
                        )
                        .padding(horizontal = if (selected) 16.dp else 14.dp)
                        .testTag("nav_tab_${tab.route}"),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                        contentDescription = tab.label,
                        tint = iconTint,
                        modifier = Modifier.size(23.dp)
                    )
                    if (selected) {
                        Spacer(modifier = Modifier.width(7.dp))
                        Text(
                            text = tab.label,
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.SemiBold,
                            color = TextPrimary,
                            maxLines = 1
                        )
                    }
                }
            }
        }
    }
}
