package org.polyfrost.oneconfig.internal.mixin.murgi;

import org.polyfrost.oneconfig.internal.murgi.MurgiClientFeatures;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

//? if > 1.8.9 {
import net.minecraft.client.MouseHandler;
//?} else {
/*import net.minecraft.SharedConstants;
*///?}

@SuppressWarnings("unused")
//? if > 1.8.9 {
@Mixin(MouseHandler.class)
//?} else
//@Mixin(SharedConstants.class)
public class Mixin_MurgiZoomScroll {
    // Prefix of MouseHandler.onScroll — extra trailing args on SDL builds are omitted on purpose.
    //? if > 1.8.9 {
    @Inject(method = "onScroll", at = @At("HEAD"), cancellable = true, require = 0)
    private void murgi$zoomScroll(long window, double xOffset, double yOffset, CallbackInfo ci) {
        if (MurgiClientFeatures.onZoomScroll(yOffset)) ci.cancel();
    }
    //?}
}
