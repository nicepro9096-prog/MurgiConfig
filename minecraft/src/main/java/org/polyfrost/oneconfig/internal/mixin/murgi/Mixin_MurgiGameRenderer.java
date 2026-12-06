package org.polyfrost.oneconfig.internal.mixin.murgi;

import org.polyfrost.oneconfig.internal.murgi.MurgiClientFeatures;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

//? if > 1.8.9 {
import net.minecraft.client.renderer.GameRenderer;
//?} else {
/*import net.minecraft.client.render.GameRenderer;
*///?}

@Mixin(GameRenderer.class)
public class Mixin_MurgiGameRenderer {
    //? if = 1.8.9 {
    /*@Inject(method = {"getFov", "getFOVModifier"}, at = @At("RETURN"), cancellable = true, require = 0)
    private void murgi$zoomFov(CallbackInfoReturnable<Float> cir) {
        cir.setReturnValue(MurgiClientFeatures.applyZoomFov(cir.getReturnValueF()));
    }
    *///?} elif >= 1.21.8 {
    @Inject(method = "getFov", at = @At("RETURN"), cancellable = true, require = 0)
    private void murgi$zoomFov(CallbackInfoReturnable<Float> cir) {
        cir.setReturnValue(MurgiClientFeatures.applyZoomFov(cir.getReturnValueF()));
    }
    //?} else {
    /*@Inject(method = "getFov", at = @At("RETURN"), cancellable = true, require = 0)
    private void murgi$zoomFov(CallbackInfoReturnable<Double> cir) {
        cir.setReturnValue((double) MurgiClientFeatures.applyZoomFov((float) cir.getReturnValueD()));
    }
    *///?}

    @Inject(method = {"bobHurt", "hurtCameraEffect"}, at = @At("HEAD"), cancellable = true, require = 0)
    private void murgi$noHurtCam(CallbackInfo ci) {
        if (MurgiClientFeatures.isNoHurtCam()) ci.cancel();
    }

    @Inject(method = "getNightVisionScale", at = @At("HEAD"), cancellable = true, require = 0)
    private void murgi$fullbrightVision(CallbackInfoReturnable<Float> cir) {
        if (MurgiClientFeatures.isFullbright()) cir.setReturnValue(1.0F);
    }
}
