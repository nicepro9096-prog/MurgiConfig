package org.polyfrost.oneconfig.internal.murgi

import net.minecraft.client.Minecraft
import net.minecraft.world.item.ItemStack
import org.polyfrost.oneconfig.api.platform.v1.Platform

//? if > 1.8.9 {
import net.minecraft.network.chat.Component
import net.minecraft.world.effect.MobEffectInstance
import net.minecraft.world.entity.EquipmentSlot
//?}

internal data class MurgiArmorLine(val label: String, val durability: String, val stack: ItemStack)

internal data class MurgiPotionLine(val name: String, val time: String)

internal object MurgiWorld {
    fun fps(): Int = Platform.compatibility().fps()

    fun ping(): Int {
        val mc = Minecraft.getInstance()
        val player = mc.player ?: return -1
        return try {
            //? if > 1.8.9 {
            mc.connection?.getPlayerInfo(player.uuid)?.latency ?: 0
            //?} else {
            /*mc.networkHandler?.getOnlinePlayer(player.uuid)?.latency ?: 0
            *///?}
        } catch (_: Throwable) {
            0
        }
    }

    fun xyz(): String? {
        val player = Minecraft.getInstance().player ?: return null
        return "${player.x.toInt()} ${player.y.toInt()} ${player.z.toInt()}"
    }

    fun facing(): String? {
        val player = Minecraft.getInstance().player ?: return null
        val yaw = player.yRot
        val dirs = arrayOf("S", "SW", "W", "NW", "N", "NE", "E", "SE")
        val index = Math.floorMod((Math.round(yaw / 45f) ), 8)
        return "${dirs[index]} (${Math.round(yaw)}°)"
    }

    fun keyUp(): Boolean = keyDown { it.options.keyUp.isDown }
    fun keyDown(): Boolean = keyDown { it.options.keyDown.isDown }
    fun keyLeft(): Boolean = keyDown { it.options.keyLeft.isDown }
    fun keyRight(): Boolean = keyDown { it.options.keyRight.isDown }
    fun keyJump(): Boolean = keyDown { it.options.keyJump.isDown }

    private inline fun keyDown(read: (Minecraft) -> Boolean): Boolean {
        val mc = Minecraft.getInstance()
        return try {
            read(mc)
        } catch (_: Throwable) {
            false
        }
    }

    fun armor(): List<MurgiArmorLine> {
        val player = Minecraft.getInstance().player ?: return emptyList()
        //? if > 1.8.9 {
        val slots = listOf(
            EquipmentSlot.HEAD to "Helmet",
            EquipmentSlot.CHEST to "Chest",
            EquipmentSlot.LEGS to "Legs",
            EquipmentSlot.FEET to "Boots",
        )
        return slots.mapNotNull { (slot, label) ->
            val stack = player.getItemBySlot(slot)
            if (stack.isEmpty) null else MurgiArmorLine(label, durability(stack), stack.copy())
        }
        //?} else {
        /*val slots = listOf(3 to "Helmet", 2 to "Chest", 1 to "Legs", 0 to "Boots")
        return slots.mapNotNull { (slot, label) ->
            val stack = player.inventory.getArmor(slot)
            if (stack == null || stack.isEmpty) null else MurgiArmorLine(label, durability(stack), stack.copy())
        }
        *///?}
    }

    fun potions(): List<MurgiPotionLine> {
        val player = Minecraft.getInstance().player ?: return emptyList()
        //? if > 1.8.9 {
        return player.activeEffects.map { effect ->
            MurgiPotionLine(potionName(effect), potionTime(effect))
        }
        //?} else {
        /*return emptyList()
        *///?}
    }

    private fun durability(stack: ItemStack): String {
        val max = stack.maxDamage
        if (max <= 0) return ""
        val left = (max - stack.damageValue).coerceAtLeast(0)
        return "$left/$max"
    }

    //? if > 1.8.9 {
    private fun potionName(effect: MobEffectInstance): String {
        val base = try {
            effect.effect.value().displayName.string
        } catch (_: Throwable) {
            Component.translatable(effect.effect.value().descriptionId).string
        }
        return if (effect.amplifier > 0) "$base ${effect.amplifier + 1}" else base
    }

    private fun potionTime(effect: MobEffectInstance): String {
        val ticks = effect.duration
        if (ticks < 0) return "∞"
        val sec = ticks / 20
        return "%d:%02d".format(sec / 60, sec % 60)
    }
    //?}
}
