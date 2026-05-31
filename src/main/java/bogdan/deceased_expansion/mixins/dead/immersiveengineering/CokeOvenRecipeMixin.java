package bogdan.deceased_expansion.mixins.dead.immersiveengineering;

import blusunrize.immersiveengineering.api.crafting.CokeOvenRecipe;
import blusunrize.immersiveengineering.api.crafting.IngredientWithSize;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

// 1.21 backport of BluSunrize's commit: (8a2daff)
// - Change the Coke Oven to process recipes in batches

@Mixin(value = CokeOvenRecipe.class, remap = false)
public class CokeOvenRecipeMixin {
    @Redirect(
            method = "matches",
            at = @At(
                    value = "INVOKE",
                    target = "Lblusunrize/immersiveengineering/api/crafting/IngredientWithSize;test(Lnet/minecraft/world/item/ItemStack;)Z"
            )
    )
    private boolean dead$testWithoutSize(IngredientWithSize instance, ItemStack itemStack){
        return instance.testIgnoringSize(itemStack);
    }
}
