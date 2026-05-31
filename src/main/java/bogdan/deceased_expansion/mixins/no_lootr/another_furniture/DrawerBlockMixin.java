package bogdan.deceased_expansion.mixins.no_lootr.another_furniture;

import bogdan.deceased_expansion.access.IInteractable;
import com.starfish_studios.another_furniture.block.DrawerBlock;
import net.minecraft.world.level.block.Block;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(DrawerBlock.class)
public abstract class DrawerBlockMixin extends Block implements IInteractable {
    public DrawerBlockMixin(Properties pProperties) {
        super(pProperties);
    }
}
