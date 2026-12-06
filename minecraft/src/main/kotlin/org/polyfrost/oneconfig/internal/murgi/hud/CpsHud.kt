package org.polyfrost.oneconfig.internal.murgi.hud

import org.polyfrost.oneconfig.api.hud.v1.TextHud
import org.polyfrost.oneconfig.internal.murgi.MurgiClicks

class CpsHud : TextHud("murgi-cps", "CPS", Category.INFO, "CPS ") {
    init {
        applyMurgiGlass()
    }

    override fun getText(): String = "${MurgiClicks.leftCps()} | ${MurgiClicks.rightCps()}"

    override fun showByDefault(): Boolean = true

    override fun defaultPosition(): Pair<Float, Float> = 8f to 28f

    override fun updateFrequency(): Long = 50_000_000L
}
