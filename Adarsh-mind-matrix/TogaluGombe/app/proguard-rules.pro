# Default ProGuard rules for Android Compose + Hilt + Room.
-keepattributes *Annotation*, InnerClasses
-dontwarn javax.annotation.**

# --- Hilt Rules ---
# Hilt generates classes; let R8 figure out shrinking.
-keep class dagger.hilt.** { *; }
-keep class * extends android.app.Application
-keep class * extends android.app.Activity
-keep class * extends androidx.lifecycle.ViewModel

# --- Room Rules ---
# Room generated classes
-keep class androidx.room.** { *; }
-keep class * extends androidx.room.RoomDatabase
-keep class * extends androidx.room.Entity
-dontwarn androidx.room.paging.**

# --- Jetpack Compose Rules ---
# Fixes the "failed lock verification" and "run slower" warnings in Logcat
-keepclassmembers class androidx.compose.runtime.snapshots.SnapshotStateList { *; }
-dontwarn androidx.compose.runtime.snapshots.SnapshotStateList

# --- Image Loading (Coil) ---
-keep class coil.** { *; }
-dontwarn coil.**

# --- Media3 / ExoPlayer ---
-keep class androidx.media3.** { *; }
-dontwarn androidx.media3.**

# --- App Specific Models ---
# Ensures your domain and entity models aren't obfuscated, which can break Room/JSON mapping
-keep class com.mindmatrix.togalugombe.domain.model.** { *; }
-keep class com.mindmatrix.togalugombe.data.local.entity.** { *; }