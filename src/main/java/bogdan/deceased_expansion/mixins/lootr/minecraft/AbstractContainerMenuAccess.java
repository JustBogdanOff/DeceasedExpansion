package bogdan.deceased_expansion.mixins.lootr.minecraft;

import net.minecraft.core.NonNullList;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(AbstractContainerMenu.class)
public interface AbstractContainerMenuAccess {
    @Accessor("remoteSlots")
    NonNullList<ItemStack> dead$getRemoteSlots();
    @Accessor("lastSlots")
    NonNullList<ItemStack> dead$getLastSlots();
}
