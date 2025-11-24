package com.orbix.blackholeglow

/**
 * BlackHole Glow Watch Face
 *
 * This watch face uses the Watch Face Format (WFF) which is defined entirely in XML.
 * The actual watch face rendering is handled by the system based on:
 *   - res/raw/watchface.xml (main watch face definition)
 *
 * No Kotlin/Java code is needed for basic watch face rendering with WFF!
 *
 * This file serves as documentation and can contain:
 *   - Custom complication data sources (see complications/ package)
 *   - Configuration activities (if needed beyond WFF capabilities)
 *   - Analytics and logging
 *
 * Watch Face Format Benefits:
 *   - Better battery life (system-optimized rendering)
 *   - Faster development (XML-based, no Canvas code)
 *   - Required for Google Play from 2025
 *   - Automatic ambient mode handling
 *
 * Target Devices:
 *   - Samsung Galaxy Watch 4/5/6/7
 *   - Google Pixel Watch 1/2/3
 *   - OnePlus Watch 2/3
 *   - TicWatch Pro 5
 *   - Any Wear OS 4+ device
 *
 * @author Orbix
 * @version 1.0.0
 */
object BlackHoleGlowWatchFace {

    const val TAG = "BlackHoleGlow"

    // Configuration keys (match watchface.xml)
    object Config {
        const val THEME_COLOR = "theme_color"
        const val SHOW_SECONDS = "show_seconds"
        const val SHOW_COMPLICATIONS = "show_complications"
    }

    // Available theme colors
    object ThemeColors {
        const val ORANGE = "#FF6B35"
        const val CYAN = "#00D9FF"
        const val PURPLE = "#9D4EDD"
        const val GREEN = "#00FF87"
        const val RED = "#FF0055"
    }
}
