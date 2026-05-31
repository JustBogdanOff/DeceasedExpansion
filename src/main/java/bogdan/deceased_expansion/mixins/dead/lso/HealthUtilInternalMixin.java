package bogdan.deceased_expansion.mixins.dead.lso;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.util.Mth;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import sfiomn.legendarysurvivaloverhaul.util.internal.HealthUtilInternal;

@Mixin(value = HealthUtilInternal.class, remap = false)
public abstract class HealthUtilInternalMixin {
    @ModifyExpressionValue(
            method = "getEffectiveBrokenHearts",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/player/Player;getAttributeValue(Lnet/minecraft/world/entity/ai/attributes/Attribute;)D",
                    remap = true,
                    ordinal = 1
            )
    )
    private double dead$fixResilience(double original, @Local(name = "maxHealth") double maxHealth){
        return Mth.ceil(maxHealth / 2) < (int) original ? 0 : original;
    }
}
