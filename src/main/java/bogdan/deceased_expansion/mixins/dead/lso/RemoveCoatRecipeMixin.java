package bogdan.deceased_expansion.mixins.dead.lso;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.NonNullList;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import sfiomn.legendarysurvivaloverhaul.api.item.CoatEnum;
import sfiomn.legendarysurvivaloverhaul.api.temperature.TemperatureUtil;
import sfiomn.legendarysurvivaloverhaul.common.containers.SewingTableContainer;
import sfiomn.legendarysurvivaloverhaul.common.recipe.RemoveCoatRecipe;
import sfiomn.legendarysurvivaloverhaul.registry.ItemRegistry;

@Mixin(RemoveCoatRecipe.class)
abstract class RemoveCoatRecipeMixin {
    @Inject(
            method = "getRemainingItems(Lnet/minecraft/world/inventory/CraftingContainer;)Lnet/minecraft/core/NonNullList;",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/item/ItemStack;getItem()Lnet/minecraft/world/item/Item;"
            )
    )
    void dead$returnCoat(
            @NotNull CraftingContainer craftingContainer,
            CallbackInfoReturnable<NonNullList<ItemStack>> cir,
            @Local(name = "remaining") NonNullList<ItemStack> remaining,
            @Local(name = "i") int i,
            @Local(name = "stack") ItemStack stack)
    {
        if (!stack.isEmpty() && SewingTableContainer.isItemArmor(stack)) {
            String coatId = TemperatureUtil.getArmorCoatTag(stack);
            if(!coatId.isEmpty()){
                remaining.set(i, dead$getCoatItem(CoatEnum.getFromId(coatId)));
            }
        }
    }

    @Unique ItemStack dead$getCoatItem(CoatEnum coat){
        if(coat == null) return ItemStack.EMPTY;

        return switch (coat){
            case COOLING_1 -> ItemRegistry.COOLING_COAT_1.get().getDefaultInstance();
            case COOLING_2 -> ItemRegistry.COOLING_COAT_2.get().getDefaultInstance();
            case COOLING_3 -> ItemRegistry.COOLING_COAT_3.get().getDefaultInstance();
            case HEATING_1 -> ItemRegistry.HEATING_COAT_1.get().getDefaultInstance();
            case HEATING_2 -> ItemRegistry.HEATING_COAT_2.get().getDefaultInstance();
            case HEATING_3 -> ItemRegistry.HEATING_COAT_3.get().getDefaultInstance();
            case THERMAL_1 -> ItemRegistry.THERMAL_COAT_1.get().getDefaultInstance();
            case THERMAL_2 -> ItemRegistry.THERMAL_COAT_2.get().getDefaultInstance();
            case THERMAL_3 -> ItemRegistry.THERMAL_COAT_3.get().getDefaultInstance();
        };
    }
}
