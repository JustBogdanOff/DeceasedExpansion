package bogdan.deceased_expansion.mixins.dead.apocalypsenow;

import net.mcreator.apocalypsenow.procedures.MoneyPropertyValueProviderProcedure;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = MoneyPropertyValueProviderProcedure.class, remap = false)
abstract class MoneyValueProcedureMixin {
    @Inject(
            method = "execute",
            at = @At("HEAD"),
            cancellable = true
    )
    private static void dead$removeColor(ItemStack itemstack, CallbackInfoReturnable<Double> cir){
        if(itemstack.getCount() > 15) cir.setReturnValue(1d);
        else cir.setReturnValue(0d);
    }
}
