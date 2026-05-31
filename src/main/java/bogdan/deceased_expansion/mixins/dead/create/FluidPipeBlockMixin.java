package bogdan.deceased_expansion.mixins.dead.create;

import com.simibubi.create.content.fluids.pipes.FluidPipeBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.WorldGenRegion;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(FluidPipeBlock.class)
public abstract class FluidPipeBlockMixin {
    @Inject(
            method = "updateBlockState",
            at = @At("HEAD"),
            cancellable = true,
            remap = false
    )
    private void dead$preventWarning(BlockState state, Direction preferredDirection, Direction ignore, BlockAndTintGetter world, BlockPos pos, CallbackInfoReturnable<BlockState> cir){
        if(world instanceof WorldGenRegion) cir.setReturnValue(state);
    }
}
