package bogdan.deceased_expansion.mixins.dead.immersiveengineering;

import blusunrize.immersiveengineering.api.multiblocks.blocks.registry.MultiblockPartBlock;
import blusunrize.immersiveengineering.api.multiblocks.blocks.util.ShapeType;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.WorldGenRegion;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MultiblockPartBlock.class)
public abstract class MultiblockPartBlockMixin {
    @Inject(
            method = "getShape(Lnet/minecraft/world/level/BlockGetter;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/phys/shapes/CollisionContext;Lblusunrize/immersiveengineering/api/multiblocks/blocks/util/ShapeType;)Lnet/minecraft/world/phys/shapes/VoxelShape;",
            at = @At("HEAD"),
            cancellable = true,
            remap = false
    )
    private void dead$preventEarlyAccess(BlockGetter level, BlockPos pos, CollisionContext context, ShapeType type, CallbackInfoReturnable<VoxelShape> cir){
        if(level instanceof WorldGenRegion) cir.setReturnValue(Shapes.empty());
    }
}
