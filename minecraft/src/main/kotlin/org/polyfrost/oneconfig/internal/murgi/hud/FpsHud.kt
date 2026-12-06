package org.polyfrost.oneconfig.internal.murgi.hud

import org.polyfrost.compose.render.PolyColor
import org.polyfrost.oneconfig.api.hud.v1.TextHud
import org.polyfrost.oneconfig.api.hud.v1.TextRun
import org.polyfrost.oneconfig.api.ui.v1.ExperimentalOneConfigUiApi
import org.polyfrost.oneconfig.internal.murgi.MurgiClientFeatures
import org.polyfrost.oneconfig.internal.murgi.MurgiWorld

class FpsHud : TextHud("murgi-fps", "FPS", Category.INFO, "") {
    init {
        applyMurgiGlass()
    }

    override fun getText(): String = "${MurgiWorld.fps()} FPS"

    @OptIn(ExperimentalOneConfigUiApi::class)
    override fun getTextRuns(): List<TextRun> {
        val fps = MurgiWorld.fps()
        return listOf(
            TextRun("$fps", PolyColor(MurgiClientFeatures.RED), bold = true),
            TextRun(" FPS", PolyColor(MurgiClientFeatures.TEXT)),
        )
    }

    override fun showByDefault(): Boolean = true

    override fun defaultPosition(): Pair<Float, Float> = 8f to 8f

    override fun updateFrequency(): Long = 50_000_000L
}
