const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = process.env.GCP_PROJECT || "demo-no-project";
const ALICE_UID = "alice_soundwave_1";
const BOB_UID = "bob_soundwave_2";

const [emulatorHost, emulatorPortStr] = (
  process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085"
).split(":");
const emulatorPort = parseInt(emulatorPortStr, 10);

before(async () => {
  const rules = fs.readFileSync("./firestore.rules", "utf8");
  testEnv = await initializeTestEnvironment({
    projectId: PROJECT_ID,
    firestore: {
      rules,
      host: emulatorHost,
      port: emulatorPort,
    },
  });
});

after(async () => {
  if (testEnv) {
    await testEnv.cleanup();
  }
});

beforeEach(async () => {
  if (testEnv) {
    await testEnv.clearFirestore();
  }
});

test("Unauthenticated users cannot read or write any SoundWave collection", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  const past = new Date(Date.now() - 2000);

  await assertFails(unauthDb.collection("users").doc(ALICE_UID).get());
  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).set({
      userId: ALICE_UID,
      displayName: "Hacker",
      preferredLanguages: ["English"],
      onboardingCompleted: true,
      audioQuality: "LOSSLESS",
      offlineMode: false,
      createdAt: past,
      updatedAt: past,
    })
  );
  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).collection("liked_tracks").get()
  );
  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).collection("playlists").get()
  );
  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).collection("recently_played").get()
  );
});

test("UserProfile: owner can create, read, and partially update preferences; shadow/immutable fields rejected", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const created = new Date(Date.now() - 5000);

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).set({
      userId: ALICE_UID,
      displayName: "Alice",
      preferredLanguages: ["English", "Kannada", "Hindi", "Malayalam", "Tamil", "Telugu"],
      onboardingCompleted: true,
      audioQuality: "LOSSLESS",
      offlineMode: false,
      createdAt: created,
      updatedAt: created,
    })
  );

  await assertSucceeds(aliceDb.collection("users").doc(ALICE_UID).get());

  // Partial update: languages & onboarding
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).update({
      preferredLanguages: ["Kannada", "Malayalam", "Tamil", "Telugu", "Hindi", "English"],
      onboardingCompleted: true,
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Partial update: audioQuality & offlineMode
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).update({
      audioQuality: "VERY_HIGH",
      offlineMode: true,
      updatedAt: new Date(Date.now() - 500),
    })
  );

  // Reject ghost/shadow field
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      isAdmin: true,
      updatedAt: new Date(Date.now() - 500),
    })
  );

  // Reject immutable createdAt modification
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      createdAt: new Date(Date.now() - 100),
      updatedAt: new Date(Date.now() - 100),
    })
  );

  // Reject future timestamp
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      offlineMode: false,
      updatedAt: new Date(Date.now() + 60000),
    })
  );

  // Reject invalid audioQuality enum
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      audioQuality: "INVALID_TIER",
      offlineMode: false,
      updatedAt: new Date(Date.now() - 500),
    })
  );
});

test("Cross-user isolation: Bob cannot read or mutate Alice's profile, likes, playlists, or history", async () => {
  const past = new Date(Date.now() - 5000);
  await testEnv.withSecurityRulesDisabled(async (ctx) => {
    const db = ctx.firestore();
    await db.collection("users").doc(ALICE_UID).set({
      userId: ALICE_UID,
      displayName: "Alice",
      preferredLanguages: ["English", "Kannada"],
      onboardingCompleted: true,
      audioQuality: "LOSSLESS",
      offlineMode: false,
      createdAt: past,
      updatedAt: past,
    });
    await db.collection("users").doc(ALICE_UID).collection("liked_tracks").doc("kn_01").set({
      userId: ALICE_UID,
      trackId: "kn_01",
      title: "Belageddu",
      artist: "Vijay Prakash",
      album: "Kirik Party",
      language: "Kannada",
      durationMs: 215000,
      accentHex: 0xFF1DB954,
      createdAt: past,
    });
    await db.collection("users").doc(ALICE_UID).collection("playlists").doc("pl_1").set({
      userId: ALICE_UID,
      name: "Roadtrip",
      description: "South Indian hits",
      trackIds: ["kn_01"],
      coverColorHex: 0xFF1DB954,
      createdAt: past,
      updatedAt: past,
    });
  });

  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  await assertFails(bobDb.collection("users").doc(ALICE_UID).get());
  await assertFails(bobDb.collection("users").doc(ALICE_UID).collection("liked_tracks").get());
  await assertFails(bobDb.collection("users").doc(ALICE_UID).collection("playlists").get());
  await assertFails(bobDb.collection("users").doc(ALICE_UID).collection("playlists").doc("pl_1").delete());
});

test("LikedTracks, Playlists, and RecentlyPlayed: Kotlin-aligned CRUD & list queries succeed", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const past = new Date(Date.now() - 3000);

  // Liked track create & list
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("liked_tracks").doc("en_01").set({
      userId: ALICE_UID,
      trackId: "en_01",
      title: "Blinding Lights",
      artist: "The Weeknd",
      album: "After Hours",
      language: "English",
      durationMs: 200040,
      accentHex: 0xFFE53935,
      createdAt: past,
    })
  );
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("liked_tracks").get()
  );

  // Reject extra @DocumentId 'id' field on create
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("liked_tracks").doc("en_02").set({
      id: "en_02",
      userId: ALICE_UID,
      trackId: "en_02",
      title: "Bad Payload",
      artist: "Artist",
      album: "Album",
      language: "English",
      durationMs: 180000,
      accentHex: 0xFF1DB954,
      createdAt: past,
    })
  );

  // Playlist create, update trackIds, list, delete
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("playlists").doc("my_mix_1").set({
      userId: ALICE_UID,
      name: "Midnight Drive",
      description: "Tamil & Malayalam vibes",
      trackIds: ["ta_01", "ml_01"],
      coverColorHex: 0xFF7C4DFF,
      createdAt: past,
      updatedAt: past,
    })
  );
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("playlists").doc("my_mix_1").update({
      trackIds: ["ta_01", "ml_01", "kn_01"],
      updatedAt: new Date(Date.now() - 500),
    })
  );
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("playlists").get()
  );

  // Recently played upsert & list
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("recently_played").doc("hi_01").set({
      userId: ALICE_UID,
      trackId: "hi_01",
      title: "Kesariya",
      artist: "Arijit Singh",
      language: "Hindi",
      accentHex: 0xFFFF8F00,
      playedAt: past,
    })
  );
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("recently_played").get()
  );
});
