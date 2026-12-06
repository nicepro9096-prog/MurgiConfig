package org.polyfrost.oneconfig.internal.murgi.hud

import org.polyfrost.oneconfig.api.hud.v1.Hud
import org.polyfrost.oneconfig.internal.murgi.MurgiClientFeatures

internal fun Hud.applyMurgiGlass() {
    showBackground = true
    bgColor = MurgiClientFeatures.PAGE_GLASS
    bgRadius = 6f
    textColor = MurgiClientFeatures.TEXT
}
