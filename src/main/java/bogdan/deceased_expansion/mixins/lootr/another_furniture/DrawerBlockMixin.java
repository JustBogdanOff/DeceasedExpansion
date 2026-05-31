package bogdan.deceased_expansion.mixins.lootr.another_furniture;

import bogdan.deceased_expansion.access.ILootrBE;
import bogdan.deceased_expansion.access.IModifiedBlock;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.starfish_studios.another_furniture.block.DrawerBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(DrawerBlock.class)
abstract class DrawerBlockMixin implements IModifiedBlock {
    @WrapMethod(
            method = "use"
    )
    protected InteractionResult dead$use(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult, Operation<InteractionResult> original) {
        return ILootrBE.handleConverted((Block) (Object) this, state, level, pos, player, hand, hitResult);
    }
}
