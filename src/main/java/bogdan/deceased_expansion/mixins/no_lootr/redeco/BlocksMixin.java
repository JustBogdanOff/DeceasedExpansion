package bogdan.deceased_expansion.mixins.no_lootr.redeco;

import bogdan.deceased_expansion.access.IInteractable;
import com.delta.redeco.block.custom.CabinetBlock;
import com.delta.redeco.block.custom.DrawersBlock;
import com.delta.redeco.block.custom.SideTableBlock;
import com.delta.redeco.block.custom.TrashBinBlock;
import org.spongepowered.asm.mixin.Mixin;

@Mixin({
        SideTableBlock.class, DrawersBlock.class, CabinetBlock.class, TrashBinBlock.class
})
public abstract class BlocksMixin implements IInteractable {
}
