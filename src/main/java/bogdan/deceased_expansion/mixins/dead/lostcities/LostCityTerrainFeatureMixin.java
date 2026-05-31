package bogdan.deceased_expansion.mixins.dead.lostcities;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import mcjty.lostcities.worldgen.LostCityTerrainFeature;
import net.minecraft.nbt.CompoundTag;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(LostCityTerrainFeature.class)
public abstract class LostCityTerrainFeatureMixin {
    @WrapOperation(
            method = "handleBlockEntity",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/nbt/CompoundTag;putString(Ljava/lang/String;Ljava/lang/String;)V"
            )
    )
    private void dead$preventOverwrite(CompoundTag instance, String key, String value, Operation<Void> original){
        if(!instance.contains("id"))
            original.call(instance, key, value);
    }
}
