package bogdan.deceased_expansion.mixins.dead.weaponthrow;

import com.dainxt.weaponthrow.enchantment.ReturnEnchantment;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.world.item.DiggerItem;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ReturnEnchantment.class)
public abstract class ReturnEnchantmentMixin {
    @ModifyReturnValue(
            method = "canEnchant",
            at = @At("RETURN")
    )
    private boolean dead$includeAllTools(boolean original, ItemStack stack){
        return original || stack.getItem() instanceof DiggerItem;
    }
}
