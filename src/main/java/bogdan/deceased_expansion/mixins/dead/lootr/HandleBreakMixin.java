package bogdan.deceased_expansion.mixins.dead.lootr;

import bogdan.deceased_expansion.access.IModifiedBlock;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraftforge.event.level.BlockEvent;
import noobanidus.mods.lootr.event.HandleBreak;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value = HandleBreak.class, remap = false)
public abstract class HandleBreakMixin {
    @ModifyExpressionValue(
            method = "onBlockBreak",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/level/block/state/BlockState;is(Lnet/minecraft/tags/TagKey;)Z",
                    remap = true
            )
    )
    private static boolean dead$removeConvertedFromChecks(boolean original, BlockEvent.BreakEvent event){
        if(event.getState().getBlock() instanceof IModifiedBlock modified){
            return modified.notifyBreak(event);
        }

        return original;
    }
}
