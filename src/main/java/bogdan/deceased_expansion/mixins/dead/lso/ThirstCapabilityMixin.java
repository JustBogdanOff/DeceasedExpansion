package bogdan.deceased_expansion.mixins.dead.lso;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import sfiomn.legendarysurvivaloverhaul.common.capabilities.thirst.ThirstCapability;

@Mixin(value = ThirstCapability.class, remap = false)
public abstract class ThirstCapabilityMixin {
    @ModifyReturnValue(
            method = "isHydrationLevelAtMax",
            at = @At("RETURN")
    )
    private boolean dead$allowExcessiveDrinking(boolean original){
        return false;
    }
}
