package bogdan.deceased_expansion.mixins.lootr.redeco;

import bogdan.deceased_expansion.access.ILootrBE;
import bogdan.deceased_expansion.access.IModifiedBlock;
import com.delta.redeco.block.custom.CabinetBlock;
import com.delta.redeco.block.custom.DrawersBlock;
import com.delta.redeco.block.custom.SideTableBlock;
import com.delta.redeco.block.custom.TrashBinBlock;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.spongepowered.asm.mixin.Mixin;

@Mixin({
        SideTableBlock.class, DrawersBlock.class, CabinetBlock.class, TrashBinBlock.class
})
public abstract class BlocksMixin implements IModifiedBlock {
    @WrapMethod(
            method = "use"
    )
    protected InteractionResult dead$use(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult, Operation<InteractionResult> original) {
        return ILootrBE.handleConverted((Block) (Object) this, state, level, pos, player, hand, hitResult);
    }
}
