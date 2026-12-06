package org.polyfrost.oneconfig.internal.murgi

import com.mojang.blaze3d.platform.InputConstants
//? if sdl {
//?} else {
import net.minecraft.client.Minecraft
//?}
//? if < 1.21.10 {
/*import org.polyfrost.oneconfig.api.platform.v1.Platform
*///?}
import org.polyfrost.oneconfig.api.event.v1.eventHandler
import org.polyfrost.oneconfig.api.event.v1.events.MouseInputEvent
import org.polyfrost.oneconfig.api.hud.v1.HudManager
import org.polyfrost.oneconfig.internal.murgi.hud.ArmorPotionHud
import org.polyfrost.oneconfig.internal.murgi.hud.CpsHud
import org.polyfrost.oneconfig.internal.murgi.hud.FpsHud
import org.polyfrost.oneconfig.internal.murgi.hud.KeystrokesHud
import org.polyfrost.oneconfig.internal.murgi.hud.PingXyzHud

object MurgiClientFeatures {
    const val PAGE_GLASS = 0xD9121216.toInt()
    const val SURFACE = 0xFF18181F.toInt()
    const val RED = 0xFFE61919.toInt()
    const val TEXT = 0xFFF2F4F8.toInt()

    private const val ZOOM_MIN = 1.15f
    private const val ZOOM_MAX = 10f
    private const val ZOOM_DEFAULT = 4f

    @JvmField
    var zoomFactor: Float = ZOOM_DEFAULT

    @JvmStatic
    fun init() {
        MurgiClicks.listen()
        HudManager.register(FpsHud(), MurgiClientConfig.ID, MurgiClientConfig.ICON)
        HudManager.register(CpsHud(), MurgiClientConfig.ID, MurgiClientConfig.ICON)
        HudManager.register(KeystrokesHud(), MurgiClientConfig.ID, MurgiClientConfig.ICON)
        HudManager.register(PingXyzHud(), MurgiClientConfig.ID, MurgiClientConfig.ICON)
        HudManager.register(ArmorPotionHud(), MurgiClientConfig.ID, MurgiClientConfig.ICON)
    }

    @JvmStatic
    fun isFullbright(): Boolean = MurgiClientConfig.fullbright

    @JvmStatic
    fun isNoHurtCam(): Boolean = MurgiClientConfig.noHurtCam

    @JvmStatic
    fun isLowFire(): Boolean = MurgiClientConfig.lowFire

    @JvmStatic
    fun isZooming(): Boolean = MurgiClientConfig.zoom && isZoomKeyDown()

    @JvmStatic
    fun applyZoomFov(fov: Float): Float {
        if (!isZooming()) return fov
        return fov / zoomFactor.coerceIn(ZOOM_MIN, ZOOM_MAX)
    }

    @JvmStatic
    fun onZoomScroll(yOffset: Double): Boolean {
        if (!isZooming()) return false
        if (yOffset == 0.0) return false
        val mul = if (yOffset > 0.0) 1.08f else 0.925f
        zoomFactor = (zoomFactor * mul).coerceIn(ZOOM_MIN, ZOOM_MAX)
        return true
    }

    @JvmStatic
    fun isZoomKeyDown(): Boolean {
        val bind = MurgiClientConfig.zoomKeybind ?: return false
        val keys = bind.keyCodes ?: return false
        for (key in keys) {
            if (key != 0 && isKeyDown(key)) return true
        }
        return false
    }

    @JvmStatic
    fun isKeyDown(key: Int): Boolean {
        //? if sdl {
        return InputConstants.isKeyDown(key)
        //?} else {
        /*return InputConstants.isKeyDown(
            //~ if < 1.21.10 'Minecraft.getInstance().getWindow()' -> 'Platform.compatibility().windowHandle()'
            Minecraft.getInstance().getWindow(),
            key,
        )
        *///?}
    }
}

object MurgiClicks {
    private val left = ArrayDeque<Long>()
    private val right = ArrayDeque<Long>()

    @Volatile var leftDown: Boolean = false
    @Volatile var rightDown: Boolean = false

    fun listen() {
        eventHandler { event: MouseInputEvent ->
            val pressed = event.state == MouseInputEvent.PRESSED
            when (event.button) {
                0 -> {
                    leftDown = pressed
                    if (pressed) left.addLast(System.currentTimeMillis())
                }
                1 -> {
                    rightDown = pressed
                    if (pressed) right.addLast(System.currentTimeMillis())
                }
            }
        }
    }

    fun leftCps(): Int = cps(left)

    fun rightCps(): Int = cps(right)

    private fun cps(clicks: ArrayDeque<Long>): Int {
        val now = System.currentTimeMillis()
        while (clicks.isNotEmpty() && now - clicks.first() > 1000L) clicks.removeFirst()
        return clicks.size
    }
}
