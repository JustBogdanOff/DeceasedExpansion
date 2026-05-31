package bogdan.deceased_expansion.mixins.dead.vslabcompat;

import net.mehvahdjukaar.vsc.forge.CutBlockTypeRegistryImpl;
import net.minecraft.world.level.block.Block;
import net.satisfy.vinery.core.registry.ObjectRegistry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = CutBlockTypeRegistryImpl.class, remap = false)
abstract class CutBlockTypeRegistryImplMixin {
    @Inject(
            method = "hasRightShapeHack",
            at = @At("HEAD"),
            cancellable = true
    )
    private static void dead$whoKnowsWhy(Block block, CallbackInfoReturnable<Boolean> cir){
        if(block == ObjectRegistry.DIRT_PATH_SLAB.get()){
            cir.setReturnValue(true);
        }
    }
}
