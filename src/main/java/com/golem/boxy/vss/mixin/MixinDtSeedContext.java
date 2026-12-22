package com.golem.boxy.vss.mixin;

import com.dtteam.dynamictrees.api.worldgen.LevelContext;
import com.golem.boxy.seedlod.decor.CaptureLevel;
import net.minecraft.client.Minecraft;
import net.minecraft.world.level.LevelAccessor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** {@link CaptureLevel} has no Level: client level for the ground finder and season lookups. */
@Mixin(targets = "com.dtteam.dynamictrees.api.worldgen.LevelContext", remap = false)
public class MixinDtSeedContext {

    @Inject(method = "create", at = @At("HEAD"), cancellable = true)
    private static void boxy$captureContext(LevelAccessor accessor, CallbackInfoReturnable<LevelContext> cir) {
        if (accessor instanceof CaptureLevel capture) {
            cir.setReturnValue(new LevelContext(capture.dimension(), capture.getSeed(), accessor, Minecraft.getInstance().level));
        }
    }
}
