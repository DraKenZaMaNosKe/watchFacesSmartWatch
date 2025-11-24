# BlackHole Glow Watch Face

A stunning analog watch face with cosmic glow effects for Wear OS smartwatches.

## Features

- Analog clock with smooth animations
- 5 customizable accent colors (Orange, Cyan, Purple, Green, Red)
- Black hole glow effect in the center
- Optional seconds hand
- 3 complication slots (steps, battery, weather)
- Ambient mode for battery saving
- Multi-language support (English, Spanish)

## Supported Devices

- Samsung Galaxy Watch 4/5/6/7
- Google Pixel Watch 1/2/3
- OnePlus Watch 2/3
- TicWatch Pro 5
- Any Wear OS 4+ device

## Tech Stack

- **Format:** Watch Face Format (WFF) v2
- **Min SDK:** API 33 (Wear OS 4)
- **Language:** Kotlin
- **Build:** Gradle 8.2 + Kotlin DSL

## Project Structure

```
watchface/
├── src/main/
│   ├── AndroidManifest.xml
│   ├── java/com/orbix/blackholeglow/
│   │   ├── BlackHoleGlowWatchFace.kt
│   │   └── complications/
│   │       └── StepsComplicationService.kt
│   └── res/
│       ├── raw/watchface.xml          # Main watch face definition
│       ├── drawable/                   # Icons and previews
│       ├── values/colors.xml
│       ├── values/strings.xml
│       └── values-es/strings.xml       # Spanish translations
```

## Building

1. Open project in Android Studio
2. Sync Gradle
3. Build > Generate Signed Bundle / APK
4. Select `watchface` module

## Testing

### Emulator
```
Tools > Device Manager > Create Device > Wear OS > Large Round
```

### Physical Device
1. Enable Developer Options on watch
2. Enable ADB debugging
3. Connect via `adb connect <watch-ip>:5555`

## Publishing

This watch face is designed for publication on:
- Google Play Store (Wear OS category)
- Facer Creator Platform

## License

MIT License - See LICENSE file

## Author

**DraKenZaMaNosKe** - [GitHub](https://github.com/DraKenZaMaNosKe)

---

Made with cosmic energy for Wear OS
