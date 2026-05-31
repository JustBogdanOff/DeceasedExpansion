package bogdan.deceased_expansion.mixins.dead.tacz;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.tacz.guns.event.SyncedEntityDataEvent;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.entity.player.PlayerEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = SyncedEntityDataEvent.class, remap = false)
public abstract class SyncedEntityDataEventMixin {
    @WrapOperation(
            method = "onPlayerClone",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/player/Player;invalidateCaps()V"
            )
    )
    private static void dead$removeConditionalInvalidation(Player instance, Operation<Void> original){
    }

    @Inject(
            method = "onPlayerClone",
            at = @At("TAIL")
    )
    private static void dead$invalidateCaps(PlayerEvent.Clone evt, CallbackInfo ci){
        evt.getOriginal().invalidateCaps();
    }
}
