package org.polyfrost.oneconfig.internal.murgi.hud

import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import org.polyfrost.compose.composables.NodeBox
import org.polyfrost.compose.composables.NodeColumn
import org.polyfrost.compose.composables.NodeMcText
import org.polyfrost.compose.composables.NodeRow
import org.polyfrost.compose.composables.PolyModifier
import org.polyfrost.compose.composables.align
import org.polyfrost.compose.composables.background
import org.polyfrost.compose.composables.padding
import org.polyfrost.compose.composables.size
import org.polyfrost.compose.layout.PolyAlign
import org.polyfrost.compose.layout.PolyInsets
import org.polyfrost.compose.render.PolyColor
import org.polyfrost.oneconfig.api.hud.v1.Hud
import org.polyfrost.oneconfig.internal.murgi.MurgiClicks
import org.polyfrost.oneconfig.internal.murgi.MurgiClientFeatures
import org.polyfrost.oneconfig.internal.murgi.MurgiWorld

class KeystrokesHud : Hud("murgi-keystrokes", "Keystrokes", Category.COMBAT) {
    private val keys = mutableStateOf(BooleanArray(7))

    init {
        applyMurgiGlass()
        padLeft = 3f
        padRight = 3f
        padTop = 3f
        padBottom = 3f
    }

    @Composable
    override fun Content() {
        val pressed = keys.value
        val scale = textScale
        val gap = 2f * scale
        val pad = PolyInsets(padLeft * scale, padTop * scale, padRight * scale, padBottom * scale)
        NodeBox(modifier = hudBackground().padding(pad)) {
            NodeColumn(gap = gap) {
                NodeRow(gap = gap, modifier = PolyModifier.align(PolyAlign.Center)) {
                    KeyCap("W", pressed[0], 18f * scale, 18f * scale)
                }
                NodeRow(gap = gap) {
                    KeyCap("A", pressed[1], 18f * scale, 18f * scale)
                    KeyCap("S", pressed[2], 18f * scale, 18f * scale)
                    KeyCap("D", pressed[3], 18f * scale, 18f * scale)
                }
                KeyCap("SPACE", pressed[4], 58f * scale, 16f * scale)
                NodeRow(gap = gap) {
                    KeyCap("LMB", pressed[5], 28f * scale, 16f * scale)
                    KeyCap("RMB", pressed[6], 28f * scale, 16f * scale)
                }
            }
        }
    }

    @Composable
    private fun KeyCap(label: String, pressed: Boolean, w: Float, h: Float) {
        val bg = PolyColor(if (pressed) MurgiClientFeatures.RED else MurgiClientFeatures.SURFACE)
        val fg = PolyColor(MurgiClientFeatures.TEXT)
        NodeBox(
            modifier = PolyModifier
                .size(w, h)
                .background(bg, 3f),
        ) {
            NodeMcText(
                text = label,
                color = fg,
                scale = textScale * 0.9f,
                modifier = PolyModifier.align(PolyAlign.Center),
            )
        }
    }

    override fun update(): Boolean {
        val next = booleanArrayOf(
            MurgiWorld.keyUp(),
            MurgiWorld.keyLeft(),
            MurgiWorld.keyDown(),
            MurgiWorld.keyRight(),
            MurgiWorld.keyJump(),
            MurgiClicks.leftDown,
            MurgiClicks.rightDown,
        )
        if (next.contentEquals(keys.value)) return false
        keys.value = next
        return true
    }

    override fun showByDefault(): Boolean = true

    override fun defaultPosition(): Pair<Float, Float> = 8f to 96f

    override fun canMergeBackground(): Boolean = true

    override fun updateFrequency(): Long = 16_000_000L
}
