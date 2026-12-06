package org.polyfrost.oneconfig.internal.murgi.hud

import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import net.minecraft.world.item.ItemStack
import org.polyfrost.compose.composables.NodeBox
import org.polyfrost.compose.composables.NodeColumn
import org.polyfrost.compose.composables.NodeMcText
import org.polyfrost.compose.composables.NodeRow
import org.polyfrost.compose.composables.padding
import org.polyfrost.compose.layout.PolyInsets
import org.polyfrost.compose.minecraft.mc.NodeMcItemIcon
import org.polyfrost.compose.render.PolyColor
import org.polyfrost.oneconfig.api.hud.v1.Hud
import org.polyfrost.oneconfig.internal.murgi.MurgiArmorLine
import org.polyfrost.oneconfig.internal.murgi.MurgiClientFeatures
import org.polyfrost.oneconfig.internal.murgi.MurgiPotionLine
import org.polyfrost.oneconfig.internal.murgi.MurgiWorld

class ArmorPotionHud : Hud("murgi-armor-potion", "Armor + Potions", Category.PLAYER) {
    private val armor = mutableStateOf<List<MurgiArmorLine>>(emptyList())
    private val potions = mutableStateOf<List<MurgiPotionLine>>(emptyList())

    init {
        applyMurgiGlass()
        padLeft = 4f
        padRight = 4f
        padTop = 4f
        padBottom = 4f
    }

    @Composable
    override fun Content() {
        val scale = textScale
        val pad = PolyInsets(padLeft * scale, padTop * scale, padRight * scale, padBottom * scale)
        val fg = PolyColor(MurgiClientFeatures.TEXT)
        val accent = PolyColor(MurgiClientFeatures.RED)
        val gear = armor.value
        val effects = potions.value
        NodeBox(modifier = hudBackground().padding(pad)) {
            NodeColumn(gap = 2f * scale) {
                if (gear.isEmpty() && effects.isEmpty()) {
                    NodeMcText(text = "Armor + Pots", color = fg, scale = scale)
                } else {
                    gear.forEach { line ->
                        NodeRow(gap = 3f * scale) {
                            ItemIcon(line.stack, 12f * scale)
                            NodeMcText(text = line.label, color = fg, scale = scale)
                            if (line.durability.isNotEmpty()) {
                                NodeMcText(text = line.durability, color = accent, scale = scale)
                            }
                        }
                    }
                    effects.forEach { line ->
                        NodeRow(gap = 3f * scale) {
                            NodeMcText(text = line.name, color = fg, scale = scale)
                            NodeMcText(text = line.time, color = accent, scale = scale)
                        }
                    }
                }
            }
        }
    }

    @Composable
    private fun ItemIcon(stack: ItemStack, size: Float) {
        NodeMcItemIcon(stack, size)
    }

    override fun update(): Boolean {
        val nextArmor = MurgiWorld.armor()
        val nextPots = MurgiWorld.potions()
        val sameArmor = nextArmor.size == armor.value.size &&
            nextArmor.zip(armor.value).all { (a, b) -> a.label == b.label && a.durability == b.durability }
        val samePots = nextPots == potions.value
        if (sameArmor && samePots) return false
        armor.value = nextArmor
        potions.value = nextPots
        return true
    }

    override fun showByDefault(): Boolean = true

    override fun defaultPosition(): Pair<Float, Float> = 8f to 220f

    override fun canMergeBackground(): Boolean = true

    override fun updateFrequency(): Long = 100_000_000L
}
