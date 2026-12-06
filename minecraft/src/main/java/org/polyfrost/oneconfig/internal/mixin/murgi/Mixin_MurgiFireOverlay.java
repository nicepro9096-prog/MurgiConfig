package org.polyfrost.oneconfig.internal.mixin.murgi;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

//? if > 1.8.9 {
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.ScreenEffectRenderer;
import org.polyfrost.oneconfig.internal.murgi.MurgiClientFeatures;
//?} else {
/*import net.minecraft.SharedConstants;
*///?}

//? if >= 1.21.8 {
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
//?} elif > 1.8.9 {
/*import net.minecraft.client.Minecraft;
*///?}

@SuppressWarnings("unused")
//? if > 1.8.9 {
@Mixin(ScreenEffectRenderer.class)
//?} else
//@Mixin(SharedConstants.class)
public class Mixin_MurgiFireOverlay {
    //? if >= 1.21.8 {
    @Inject(method = "renderFire", at = @At("HEAD"), require = 0)
    private static void murgi$lowFire(PoseStack pose, MultiBufferSource buffers, TextureAtlasSprite sprite, CallbackInfo ci) {
        if (pose != null && MurgiClientFeatures.isLowFire()) pose.translate(0.0F, -0.35F, 0.0F);
    }
    //?} elif > 1.8.9 {
    /*@Inject(method = "renderFire", at = @At("HEAD"), require = 0)
    private static void murgi$lowFire(Minecraft minecraft, PoseStack pose, CallbackInfo ci) {
        if (pose != null && MurgiClientFeatures.isLowFire()) pose.translate(0.0F, -0.35F, 0.0F);
    }
    *///?}
}
