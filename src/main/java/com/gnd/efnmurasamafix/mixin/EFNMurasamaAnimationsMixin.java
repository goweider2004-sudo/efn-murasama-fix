package com.gnd.compatfix.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.neoforged.neoforge.common.ModConfigSpec;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(targets = "com.hm.efn.gameasset.animations.EFNMurasamaAnimations", remap = false)
public class EFNMurasamaAnimationsMixin {

    @WrapOperation(
        method = {
            "lambda$static$4",
            "lambda$build$46",
            "lambda$build$63",
            "lambda$build$66",
            "lambda$build$74",
            "lambda$build$89",
            "lambda$build$97",
            "lambda$build$104",
            "lambda$createMurasamaChargeParticleAtJoint$21"
        },
        at = @At(
            value = "INVOKE",
            target = "Lnet/neoforged/neoforge/common/ModConfigSpec$BooleanValue;get()Ljava/lang/Object;"
        ),
        remap = false
    )
    private static Object gnd$safeConfigGet(ModConfigSpec.BooleanValue instance, Operation<Object> original) {
        try {
            return original.call(instance);
        } catch (Exception | LinkageError e) {
            return Boolean.FALSE;
        }
    }
}

