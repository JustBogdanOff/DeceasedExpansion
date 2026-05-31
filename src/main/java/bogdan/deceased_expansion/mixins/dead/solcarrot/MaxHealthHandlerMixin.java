package bogdan.deceased_expansion.mixins.dead.solcarrot;

import com.cazsius.solcarrot.SOLCarrotConfig;
import com.cazsius.solcarrot.tracking.MaxHealthHandler;
import net.minecraftforge.event.entity.player.PlayerEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = MaxHealthHandler.class, remap = false)
public abstract class MaxHealthHandlerMixin {
    @Inject(
            method = "onPlayerClone",
            at = @At("HEAD"),
            cancellable = true
    )
    private static void dead$reviveCaps(PlayerEvent.Clone event, CallbackInfo ci){
        if (event.isWasDeath() && SOLCarrotConfig.shouldResetOnDeath())
            ci.cancel();
        event.getOriginal().reviveCaps();
    }

    @Inject(
            method = "onPlayerClone",
            at = @At("TAIL")
    )
    private static void dead$invalidateCaps(PlayerEvent.Clone evt, CallbackInfo ci){
        evt.getOriginal().invalidateCaps();
    }
}
