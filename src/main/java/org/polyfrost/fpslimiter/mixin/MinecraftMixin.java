package org.polyfrost.fpslimiter.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.client.Minecraft;
import org.lwjgl.opengl.Display;
import org.polyfrost.fpslimiter.FPSLimiter;
import org.polyfrost.fpslimiter.MinecraftHook;
import org.spongepowered.asm.mixin.Debug;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Debug(export = true)
@Mixin(Minecraft.class)
public class MinecraftMixin implements MinecraftHook {

    @Unique
    boolean isFpsLimiterLoaded = false;

    @ModifyConstant(method = "getLimitFramerate", constant = @Constant(intValue = 30))
    private int fpslimiter$setMainMenuLimit(int constant) {
        if (!isFpsLimiterLoaded) return constant;

        return FPSLimiter.config.useMaxMainMenuFpsLimit ? FPSLimiter.config.maxMainMenuFpsLimit : constant;
    }

    @WrapMethod(method = "getLimitFramerate")
    private int fpslimiter$setIngameLimit(Operation<Integer> original) {
        if (!isFpsLimiterLoaded) return original.call();

        if (Display.isActive()) {
            if (FPSLimiter.config.useFpsLimit) {
                return FPSLimiter.config.customFpsLimit;
            }
        } else if (FPSLimiter.config.useUnfocusedFpsLimit) {
            return FPSLimiter.config.unfocusedFpsLimit;
        }

        return original.call();
    }

    @Inject(method = "isFramerateLimitBelowMax", at = @At("HEAD"), cancellable = true)
    private void fpslimiter$removeMax(CallbackInfoReturnable<Boolean> cir) {
        if (!isFpsLimiterLoaded) return;

        cir.setReturnValue(FPSLimiter.config.useFpsLimit);
    }

    @Override
    public void fpsLimiter$loaded() {
        isFpsLimiterLoaded = true;
    }
}
