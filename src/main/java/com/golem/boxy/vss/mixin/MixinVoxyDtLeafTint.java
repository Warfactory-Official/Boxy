package com.golem.boxy.vss.mixin;

import com.golem.boxy.lod.dt.DtLod;
import net.minecraft.client.color.block.BlockColor;
import net.minecraft.world.level.block.Block;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Voxy stores a block's tint once per model and turns the "no tint" value -1 into a black tint. Dynamic Trees
 * registers a provider for every dynamic leaves block, including untinted Biomes O' Plenty species whose provider
 * delegates to a primitive leaves block without a provider and returns -1, so their tinted model baked black.
 * Hide that provider from Voxy, exactly like the native untinted leaves block it already handles.
 */
@Mixin(targets = "me.cortex.voxy.client.core.model.ModelFactory", remap = false)
public class MixinVoxyDtLeafTint {

    @Inject(method = "getColourProvider", at = @At("RETURN"), cancellable = true, require = 0)
    private static void boxy$noTintForUntintedDtLeaves(Block block, CallbackInfoReturnable<BlockColor> cir) {
        BlockColor provider = cir.getReturnValue();
        if (provider != null) {
            cir.setReturnValue(DtLod.filterColourProvider(block.defaultBlockState(), provider));
        }
    }
}
