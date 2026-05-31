package bogdan.deceased_expansion.access;

import net.minecraft.core.NonNullList;
import net.minecraft.world.item.ItemStack;
import noobanidus.mods.lootr.api.MenuBuilder;

public interface IMCreatorBE extends MenuBuilder, ILootrBE {
    NonNullList<ItemStack> dead$getItems();
}
