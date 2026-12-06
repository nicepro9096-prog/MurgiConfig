package org.polyfrost.oneconfig.internal.murgi.hud

import org.polyfrost.oneconfig.api.hud.v1.TextHud
import org.polyfrost.oneconfig.internal.murgi.MurgiWorld

class PingXyzHud : TextHud("murgi-ping-xyz", "Ping + XYZ", Category.INFO, "") {
    init {
        applyMurgiGlass()
    }

    override fun getText(): String {
        val ping = MurgiWorld.ping()
        val xyz = MurgiWorld.xyz()
        val facing = MurgiWorld.facing()
        val pingText = if (ping < 0) "Ping --" else "${ping}ms"
        val pos = xyz ?: "-- -- --"
        val dir = facing ?: "--"
        return "$pingText\n$pos\n$dir"
    }

    override fun showByDefault(): Boolean = true

    override fun defaultPosition(): Pair<Float, Float> = 8f to 48f

    override fun updateFrequency(): Long = 100_000_000L
}
