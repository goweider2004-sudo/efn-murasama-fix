package com.gnd.efnmurasamafix.mixin;

import com.hm.efn.gameasset.animations.EFNMurasamaAnimations;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.neoforged.neoforge.common.ModConfigSpec;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.lang.reflect.Field;
import java.util.function.Supplier;

@Mixin(value = EFNMurasamaAnimations.class, remap = false)
public abstract class EFNMurasamaAnimationsMixin {

    @WrapOperation(
            method = "lambda$static*",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/neoforged/neoforge/common/ModConfigSpec$ConfigValue;get()Ljava/lang/Object;"
            )
    )
    private static <T> T gnd$safeConfigGet(ModConfigSpec.ConfigValue<T> instance, Operation<T> original) {
        try {
            return original.call(instance);
        } catch (IllegalStateException e) {
            return gnd$defaultOf(instance);
        }
    }

    private static <T> T gnd$defaultOf(ModConfigSpec.ConfigValue<T> value) {
        try {
            Field f = ModConfigSpec.ConfigValue.class.getDeclaredField("defaultSupplier");
            f.setAccessible(true);
            @SuppressWarnings("unchecked")
            Supplier<T> supplier = (Supplier<T>) f.get(value);
            return supplier.get();
        } catch (Throwable t) {
            return null;
        }
    }
}
