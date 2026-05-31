package bogdan.deceased_expansion.mixins.dead.undeadrevamp;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.mcreator.undeadrevamp.network.UndeadRevamp2ModVariables;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.entity.player.PlayerEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = UndeadRevamp2ModVariables.EventBusVariableHandlers.class, remap = false)
public abstract class EventBusVariableHandlersMixin {
    @WrapOperation(
            method = "clonePlayer",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/player/Player;revive()V"
            )
    )
    private static void dead$reviveCapsNotPlayer(Player instance, Operation<Void> original){
        instance.reviveCaps();
    }

    @Inject(
            method = "clonePlayer",
            at = @At("TAIL")
    )
    private static void dead$invalidateCaps(PlayerEvent.Clone evt, CallbackInfo ci){
        evt.getOriginal().invalidateCaps();
    }
}
