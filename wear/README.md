# Game 1024 for Wear OS

Build and test: `./gradlew testDebugUnitTest assembleDebug`

## Release for Google Play

1. Create the upload key once, and keep it and its password outside git:

       keytool -genkeypair -v -keystore ~/keys/game1024-upload.jks -alias upload -keyalg RSA -keysize 2048 -validity 10000

2. Create `wear/keystore.properties` (ignored by git):

       storeFile=/home/<you>/keys/game1024-upload.jks
       storePassword=...
       keyAlias=upload
       keyPassword=...

3. Raise `versionCode` in `app/build.gradle` for every upload after the first.
4. `./gradlew bundleRelease` writes `app/build/outputs/bundle/release/app-release.aab`.
   Without `keystore.properties` the bundle is unsigned and Play rejects it.
