package macinputfixes.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// All versions refresh held keys on grab. Only GLFW versions need the cursor workaround.
@Mixin(targets = "net.minecraft.class_312", remap = false)
abstract class MouseMixin {
    //? if <26.3 {
    @Shadow private boolean field_1783; // Mouse grabbed
    @Shadow private boolean field_1784; // Ignore first move
    @Unique private double macinputfixes$capture;
    //?}

    //? if >=26.1 {
    /*@ModifyExpressionValue(method = "grabMouse()V", at = @At(value = "FIELD",
            target = "Lnet/minecraft/client/input/InputQuirks;RESTORE_KEY_STATE_AFTER_MOUSE_GRAB:Z"))
    *///?} else if >=1.21.9 {
    /*@ModifyExpressionValue(method = "method_1612()V", at = @At(value = "FIELD",
            target = "Lnet/minecraft/class_11906;field_62591:Z"))
    *///?} else {
    @ModifyExpressionValue(method = "method_1612()V", at = @At(value = "FIELD",
            target = "Lnet/minecraft/class_310;field_1703:Z"))
    //?}
    private boolean macinputfixes$refreshKeys(boolean original) {
        //? if >=1.21.9 {
        /*return true; // Restore key state
        *///?} else {
        return false; // Skip the OS X exception
        //?}
    }

    //? if <26.3 {
    // GLFW has created its Cocoa view by the time the mouse callbacks are set up.
    @Inject(method = "method_1607", at = @At("TAIL"))
    private void macinputfixes$installControlKeys(CallbackInfo ci) {
        macinputfixes.ControlKeys.install();
    }

    // Early returns (unfocused or already grabbed) never reach this point.
    @Inject(method = "method_1612()V", at = @At("TAIL"))
    private void macinputfixes$afterGrab(CallbackInfo ci) {
        field_1784 = true; // Vanilla only sets this on grab starting in 1.14.4.
        macinputfixes$capture = macinputfixes.Cocoa.uptime();
    }

    // A GUI event queued before the grab must not consume vanilla's first-move reset.
    @Inject(method = "method_1600(JDD)V", at = @At(value = "FIELD",
            target = "Lnet/minecraft/class_312;field_1784:Z", opcode = Opcodes.PUTFIELD, shift = At.Shift.AFTER))
    private void macinputfixes$afterReset(CallbackInfo ci) {
        if (macinputfixes$capture == 0) return;
        if (field_1783 && macinputfixes.Cocoa.eventPredates(macinputfixes$capture)) {
            field_1784 = true;
        } else {
            macinputfixes$capture = 0;
        }
    }
    //?}
}
