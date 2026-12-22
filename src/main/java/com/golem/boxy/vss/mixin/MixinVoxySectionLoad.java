package com.golem.boxy.vss.mixin;

import com.golem.boxy.Hardware;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import me.cortex.voxy.common.world.ActiveSectionTracker;
import me.cortex.voxy.common.world.WorldSection;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/** Speed {@code voxy.sectionLoad}: disk read + decode, absent sections included. */
@Mixin(targets = "me.cortex.voxy.common.world.ActiveSectionTracker", remap = false)
public class MixinVoxySectionLoad {

    @WrapOperation(method = "acquire(JZ)Lme/cortex/voxy/common/world/WorldSection;",
            at = @At(value = "INVOKE", target = "Lme/cortex/voxy/common/world/ActiveSectionTracker$SectionLoader;load(Lme/cortex/voxy/common/world/WorldSection;)I"))
    private int boxy$timeLoad(ActiveSectionTracker.SectionLoader loader, WorldSection section, Operation<Integer> load) {
        long began = System.nanoTime();
        int status = load.call(loader, section);
        Hardware.HERE.record("voxy.sectionLoad", 1, System.nanoTime() - began);
        return status;
    }
}
