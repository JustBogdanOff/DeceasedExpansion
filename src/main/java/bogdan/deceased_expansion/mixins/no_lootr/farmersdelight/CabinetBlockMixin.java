package bogdan.deceased_expansion.mixins.no_lootr.farmersdelight;

import bogdan.deceased_expansion.access.IInteractable;
import org.spongepowered.asm.mixin.Mixin;
import vectorwing.farmersdelight.common.block.CabinetBlock;

@Mixin(CabinetBlock.class)
public class CabinetBlockMixin implements IInteractable {
}
