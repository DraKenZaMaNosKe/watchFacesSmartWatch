# ProGuard rules for BlackHoleGlow Watch Face

# Keep Watch Face Format classes
-keep class androidx.wear.watchface.** { *; }
-keep class com.google.android.wearable.** { *; }

# Keep Kotlin metadata
-keepattributes *Annotation*
-keepattributes Signature
-keepattributes InnerClasses

# Keep our watch face service
-keep class com.orbix.blackholeglow.** { *; }
