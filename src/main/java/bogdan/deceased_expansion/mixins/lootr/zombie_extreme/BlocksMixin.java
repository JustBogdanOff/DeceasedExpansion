package bogdan.deceased_expansion.mixins.lootr.zombie_extreme;

import bogdan.deceased_expansion.access.ILootrBE;
import bogdan.deceased_expansion.access.IModifiedBlock;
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
import zombie_extreme.block.*;

@Mixin(value = {
        FridgeBlock.class, ToolBoxBlock.class, DeadBodyBlock.class, MedicineBoxBlock.class, VendingMachineBlock.class,
        MilitaryCargoBlock.class, BlackOpsCargoBlock.class, CupboardBlock.class, TrashBucketBlock.class,
        BirdsnestBlock.class, DecomposingBackpackBlock.class, NightStandBlock.class
})
abstract class BlocksMixin implements IModifiedBlock {
    @WrapMethod(
            method = "use"
    )
    protected InteractionResult dead$use(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult, Operation<InteractionResult> original) {
        return ILootrBE.handleConverted((Block) (Object) this, state, level, pos, player, hand, hitResult);
    }
}
