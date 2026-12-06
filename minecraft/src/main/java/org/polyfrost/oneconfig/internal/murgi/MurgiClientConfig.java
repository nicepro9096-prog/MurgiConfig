package org.polyfrost.oneconfig.internal.murgi;

import org.polyfrost.oneconfig.api.config.v1.Config;
import org.polyfrost.oneconfig.api.config.v1.annotations.Keybind;
import org.polyfrost.oneconfig.api.config.v1.annotations.Switch;
import org.polyfrost.oneconfig.api.platform.v1.Keys;
import org.polyfrost.oneconfig.api.platform.v1.Platform;
import org.polyfrost.oneconfig.api.ui.v1.keybind.KeyModifiers;
import org.polyfrost.oneconfig.api.ui.v1.keybind.OneConfigKeybind;

/**
 * Built-in Murgi Client PvP profile: HUD manager card plus Fullbright / Zoom / No Hurt Cam / Low Fire.
 */
public final class MurgiClientConfig extends Config {
    public static final String ID = "murgi-client.json";
    public static final String TITLE = "Murgi Client";
    public static final String ICON = "assets/oneconfig/brand/oneconfig-icon.svg";

    private static final Keys KEYS = Platform.compatibility().keys();

    public static MurgiClientConfig INSTANCE;

    @Switch(
        title = "Fullbright",
        description = "Brightens caves and night so PvP fights stay readable",
        category = "Visuals",
        subcategory = "Lighting"
    )
    public static boolean fullbright = false;

    @Switch(
        title = "Zoom",
        description = "Hold the zoom key and scroll to change FOV",
        category = "Visuals",
        subcategory = "Camera"
    )
    public static boolean zoom = true;

    @Keybind(
        title = "Zoom Key",
        description = "Hold to zoom. Scroll while held to adjust strength. Default: C",
        category = "Visuals",
        subcategory = "Camera"
    )
    public static OneConfigKeybind zoomKeybind =
        new OneConfigKeybind(new int[] {KEYS.getKeyC()}, null, KeyModifiers.NONE, 0L, pressed -> true);

    @Switch(
        title = "No Hurt Cam",
        description = "Removes the camera shake when you take damage",
        category = "Visuals",
        subcategory = "Camera"
    )
    public static boolean noHurtCam = true;

    @Switch(
        title = "Low Fire",
        description = "Lowers the first-person fire overlay so it does not cover the crosshair",
        category = "Visuals",
        subcategory = "Camera"
    )
    public static boolean lowFire = true;

    public MurgiClientConfig() {
        super(ID, ICON, TITLE, Category.COMBAT);
        INSTANCE = this;
    }

    @Override
    protected void initialize(boolean byConfigManager) {
        super.initialize(byConfigManager);
        hideIf("zoomKeybind", () -> !zoom);
    }
}
