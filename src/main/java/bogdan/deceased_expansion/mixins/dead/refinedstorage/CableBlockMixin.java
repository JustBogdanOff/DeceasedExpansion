package bogdan.deceased_expansion.mixins.dead.refinedstorage;

import com.refinedmods.refinedstorage.block.CableBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.WorldGenRegion;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(CableBlock.class)
public abstract class CableBlockMixin {
    @Inject(
            method = "hasNodeConnection",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/level/LevelAccessor;getBlockEntity(Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/entity/BlockEntity;"
            ),
            cancellable = true)
    private void dead$preventEarlyAccess(LevelAccessor world, BlockPos pos, BlockState state, Direction direction, CallbackInfoReturnable<Boolean> cir){
        if(world instanceof WorldGenRegion) cir.setReturnValue(false);
    }
}
