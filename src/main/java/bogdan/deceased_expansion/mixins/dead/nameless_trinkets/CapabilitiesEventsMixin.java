package bogdan.deceased_expansion.mixins.dead.nameless_trinkets;

import com.cozary.nameless_trinkets.capability.NewCapabilities;
import net.minecraftforge.event.entity.player.PlayerEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = NewCapabilities.CapabilityEvents.class, remap = false)
public abstract class CapabilitiesEventsMixin {
    @Inject(
            method = "onPlayerDeath",
            at = @At("HEAD"),
            cancellable = true
    )
    private void dead$invalidateCaps(PlayerEvent.Clone evt, CallbackInfo ci){
        var original = evt.getOriginal();
        original.reviveCaps();
        NewCapabilities.getCapability(evt.getEntity()).ifPresent((sleepdata) -> {
            NewCapabilities.getCapability(original).ifPresent(sleepdata::copyFrom);
        });
        original.invalidateCaps();

        ci.cancel();
    }
}
