package bogdan.deceased_expansion.mixins.dead.tacz;

import bogdan.deceased_expansion.access.IInteractable;
import com.tacz.guns.config.util.InteractKeyConfigRead;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = InteractKeyConfigRead.class, remap = false)
public abstract class InteractKeyConfigReadMixin {
    @Inject(
            method = "canInteractBlock",
            at = @At("HEAD"),
            cancellable = true
    )
    private static void dead$addMoreInteractables(BlockState block, CallbackInfoReturnable<Boolean> cir){
        if(block.getBlock() instanceof IInteractable){
            cir.setReturnValue(true);
            return;
        }

        if(block.is(BlockTags.DOORS))
            cir.setReturnValue(true);
    }
}
