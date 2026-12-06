package org.polyfrost.oneconfig.internal.ui.themes

import androidx.compose.ui.graphics.Color
import org.polyfrost.design.ui.internal.themes.PaletteAccentOption
import org.polyfrost.design.ui.internal.themes.PaletteInfo
import org.polyfrost.design.ui.internal.themes.PolyfrostedDark
import org.polyfrost.design.ui.internal.themes.UITheme
import org.polyfrost.design.ui.internal.themes.withPalette

/** Dark background used for the main config page. */
private val MurgiPage = Color(0xFF121216)

/** Dark surface used for the sidebar, cards, chips, and popups. */
private val MurgiSurface = Color(0xFF18181F)

/** Primary accent for active toggles, sliders, buttons, and selected tabs. */
private val MurgiRed = Color(0xFFE61919)

/** Crisp body text on Murgi dark surfaces. */
private val MurgiText = Color(0xFFF2F4F8)

private val MurgiTextSecondary = MurgiText.copy(alpha = 0.70f)

/**
 * Default Murgi Client theme: Polyfrosted Dark structure with Murgi surfaces, red accent, and crisp text.
 */
val MurgiDark: UITheme = PolyfrostedDark.copy(
    name = "Murgi Dark",
    pageBackground = MurgiPage,
    sidebarBackground = MurgiSurface,
    chipBackground = MurgiSurface,
    modCardBackground = MurgiSurface,
    componentBackground = MurgiSurface,
    popupBackground = MurgiSurface,
    textColor = MurgiText,
    textColorSecondary = MurgiTextSecondary,
    accentTextColor = MurgiText,
    controlThumbColor = MurgiText,
).withControlTrackColor(MurgiSurface).withPalette(
    PaletteInfo(
        "Murgi",
        "Murgi Dark",
        listOf(PaletteAccentOption("Murgi Red", MurgiRed)),
        0,
    ),
)
