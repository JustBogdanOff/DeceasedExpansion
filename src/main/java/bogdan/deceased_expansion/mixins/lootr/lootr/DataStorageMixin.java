package bogdan.deceased_expansion.mixins.lootr.lootr;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.world.level.block.entity.RandomizableContainerBlockEntity;
import noobanidus.mods.lootr.api.MenuBuilder;
import noobanidus.mods.lootr.data.DataStorage;
import noobanidus.mods.lootr.data.SpecialChestInventory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = DataStorage.class, remap = false)
public abstract class DataStorageMixin {
    @Inject(
            method = "getInventory(Lnet/minecraft/world/level/Level;Ljava/util/UUID;Lnet/minecraft/core/BlockPos;Lnet/minecraft/server/level/ServerPlayer;Lnet/minecraft/world/level/block/entity/RandomizableContainerBlockEntity;Lnoobanidus/mods/lootr/api/LootFiller;)Lnoobanidus/mods/lootr/data/SpecialChestInventory;",
            at = @At(
                    value = "RETURN",
                    ordinal = 2
            )
    )
    private static void dead$injectMenuBuilder(CallbackInfoReturnable<SpecialChestInventory> cir, @Local(name = "inventory") SpecialChestInventory inventory, @Local(name = "tile") RandomizableContainerBlockEntity tile){
        if(inventory != null && tile instanceof MenuBuilder builder)
            inventory.setMenuBuilder(builder);
    }
}
