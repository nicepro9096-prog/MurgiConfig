package org.polyfrost.oneconfig.internal.mixin.murgi;

//? if > 1.8.9 {
import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.texture.DynamicTexture;
import org.polyfrost.oneconfig.internal.murgi.MurgiClientFeatures;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LightTexture.class)
public abstract class Mixin_MurgiLightTexture {
    @Shadow @Final private NativeImage lightPixels;
    @Shadow @Final private DynamicTexture lightTexture;

    @Inject(method = "updateLightTexture", at = @At("HEAD"), cancellable = true, require = 0)
    private void murgi$fullbright(CallbackInfo ci) {
        if (!MurgiClientFeatures.isFullbright()) return;
        if (this.lightPixels == null || this.lightTexture == null) return;
        for (int y = 0; y < 16; y++) {
            for (int x = 0; x < 16; x++) {
                //? if >= 1.21.4 {
                this.lightPixels.setPixel(x, y, 0xFFFFFFFF);
                //?} else {
                /*this.lightPixels.setPixelRGBA(x, y, 0xFFFFFFFF);
                *///?}
            }
        }
        this.lightTexture.upload();
        ci.cancel();
    }
}
//?} else {
/*import net.minecraft.SharedConstants;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(SharedConstants.class)
public abstract class Mixin_MurgiLightTexture {}
*///?}
