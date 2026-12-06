package org.polyfrost.oneconfig.internal.mixin.murgi;

import org.polyfrost.oneconfig.internal.murgi.MurgiClientFeatures;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

//? if > 1.8.9 {
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.world.entity.LivingEntity;
//?} else {
/*import net.minecraft.client.render.GameRenderer;
*///?}

@SuppressWarnings("unused")
@Mixin(GameRenderer.class)
public class Mixin_MurgiGameRenderer {
    //? if = 1.8.9 {
    /*@Inject(method = {"getFov", "getFOVModifier"}, at = @At("RETURN"), cancellable = true, require = 0)
    private void murgi$zoomFov(CallbackInfoReturnable<Float> cir) {
        cir.setReturnValue(MurgiClientFeatures.applyZoomFov(cir.getReturnValueF()));
    }

    @Inject(method = "hurtCameraEffect", at = @At("HEAD"), cancellable = true, require = 0)
    private void murgi$noHurtCam(CallbackInfo ci) {
        if (MurgiClientFeatures.isNoHurtCam()) ci.cancel();
    }
    *///?} elif >= 1.21.8 {
    @Inject(method = "getFov(Lnet/minecraft/client/Camera;FZ)F", at = @At("RETURN"), cancellable = true, require = 0)
    private void murgi$zoomFov(Camera camera, float partialTick, boolean useFovSetting, CallbackInfoReturnable<Float> cir) {
        cir.setReturnValue(MurgiClientFeatures.applyZoomFov(cir.getReturnValueF()));
    }

    @Inject(method = "bobHurt", at = @At("HEAD"), cancellable = true, require = 0)
    private void murgi$noHurtCam(CallbackInfo ci) {
        if (MurgiClientFeatures.isNoHurtCam()) ci.cancel();
    }

    @Inject(method = "getNightVisionScale", at = @At("HEAD"), cancellable = true, require = 0)
    private static void murgi$fullbrightVision(LivingEntity entity, float partialTick, CallbackInfoReturnable<Float> cir) {
        if (MurgiClientFeatures.isFullbright()) cir.setReturnValue(1.0F);
    }
    //?} else {
    /*@Inject(method = "getFov(Lnet/minecraft/client/Camera;FZ)D", at = @At("RETURN"), cancellable = true, require = 0)
    private void murgi$zoomFov(Camera camera, float partialTick, boolean useFovSetting, CallbackInfoReturnable<Double> cir) {
        cir.setReturnValue((double) MurgiClientFeatures.applyZoomFov((float) cir.getReturnValueD()));
    }

    @Inject(method = "bobHurt", at = @At("HEAD"), cancellable = true, require = 0)
    private void murgi$noHurtCam(CallbackInfo ci) {
        if (MurgiClientFeatures.isNoHurtCam()) ci.cancel();
    }

    @Inject(method = "getNightVisionScale", at = @At("HEAD"), cancellable = true, require = 0)
    private static void murgi$fullbrightVision(LivingEntity entity, float partialTick, CallbackInfoReturnable<Float> cir) {
        if (MurgiClientFeatures.isFullbright()) cir.setReturnValue(1.0F);
    }
    *///?}
}
