package bogdan.deceased_expansion.mixins.dead.lootr;

import bogdan.deceased_expansion.access.IInteractable;
import noobanidus.mods.lootr.block.*;
import org.spongepowered.asm.mixin.Mixin;

@Mixin({
        LootrChestBlock.class, LootrTrappedChestBlock.class, LootrBarrelBlock.class, LootrShulkerBlock.class
})
public abstract class BlocksMixin implements IInteractable {
}
