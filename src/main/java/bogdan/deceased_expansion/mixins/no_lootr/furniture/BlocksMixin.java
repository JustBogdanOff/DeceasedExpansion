package bogdan.deceased_expansion.mixins.no_lootr.furniture;

import bogdan.deceased_expansion.access.IInteractable;
import com.mrcrayfish.furniture.block.*;
import org.spongepowered.asm.mixin.Mixin;

@Mixin({FridgeBlock.class, CoolerBlock.class, KitchenDrawerBlock.class, BedsideCabinetBlock.class,
        KitchenDrawerBlock.class, DeskCabinetBlock.class, CabinetBlock.class
})
public abstract class BlocksMixin implements IInteractable {
}
