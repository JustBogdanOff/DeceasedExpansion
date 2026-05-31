package bogdan.deceased_expansion.mixins.no_lootr.zombie_extreme;

import bogdan.deceased_expansion.access.IInteractable;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.spongepowered.asm.mixin.Mixin;
import zombie_extreme.block.*;

@Mixin(value = {
        FridgeBlock.class, ToolBoxBlock.class, DeadBodyBlock.class, MedicineBoxBlock.class, VendingMachineBlock.class,
        MilitaryCargoBlock.class, BlackOpsCargoBlock.class, CupboardBlock.class, TrashBucketBlock.class,
        BirdsnestBlock.class, DecomposingBackpackBlock.class, NightStandBlock.class
})
abstract class BlocksMixin implements IInteractable {
    @WrapMethod(
            method = "use"
    )
    private InteractionResult dead$mcreatorIsWeird(BlockState blockstate, Level world, BlockPos pos, Player entity, InteractionHand hand, BlockHitResult hit, Operation<InteractionResult> original) {
        if (world.isClientSide()) {
            return InteractionResult.SUCCESS;
        } else {
            if (world.getBlockEntity(pos) instanceof MenuProvider menuProvider) {
                entity.openMenu(menuProvider);
            }

            return InteractionResult.CONSUME;
        }
    }
}
