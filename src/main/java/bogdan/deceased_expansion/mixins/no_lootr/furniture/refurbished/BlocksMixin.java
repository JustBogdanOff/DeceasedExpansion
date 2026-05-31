package bogdan.deceased_expansion.mixins.no_lootr.furniture.refurbished;

import bogdan.deceased_expansion.access.IInteractable;
import com.mrcrayfish.furniture.refurbished.block.*;
import org.spongepowered.asm.mixin.Mixin;

@Mixin({DrawerBlock.class, CrateBlock.class, FridgeBlock.class, StorageCabinetBlock.class, StorageJarBlock.class,
        CoolerBlock.class, KitchenDrawerBlock.class, MailboxBlock.class
})
public abstract class BlocksMixin implements IInteractable {
}
