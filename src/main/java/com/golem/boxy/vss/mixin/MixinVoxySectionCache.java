package com.golem.boxy.vss.mixin;

import com.golem.boxy.Hardware;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

/** 256 KiB per section. 60 s flight, 8 GiB heap: 2048 -> 1024 = -260 MB live, section loads 0.33M -> 0.51M at 0.06 ms. */
@Mixin(targets = "me.cortex.voxy.common.world.WorldEngine", remap = false)
public class MixinVoxySectionCache {

    @ModifyArg(method = "<init>(Lme/cortex/voxy/common/config/section/SectionStorage;Lme/cortex/voxy/commonImpl/VoxyInstance;)V",
            at = @At(value = "INVOKE", target = "Lme/cortex/voxy/common/world/ActiveSectionTracker;<init>(ILme/cortex/voxy/common/world/ActiveSectionTracker$SectionLoader;ILme/cortex/voxy/common/world/WorldEngine;)V"),
            index = 2)
    private int boxy$sectionCache(int voxyDefault) {
        return Hardware.HERE.pick("boxy.voxyCachedSections", Hardware.HERE.heap(), 512, 1024, 1024);
    }
}
