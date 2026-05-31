package bogdan.deceased_expansion.mixins.dead.lostradar;

import mcjty.lostradar.EventHandlers;
import mcjty.lostradar.setup.ModSetup;
import net.minecraftforge.event.entity.player.PlayerEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = EventHandlers.class, remap = false)
public abstract class EventHandlersMixin {
    @Inject(
            method = "onPlayerCloned",
            at = @At("HEAD"),
            cancellable = true
    )
    private void dead$invalidateCaps(PlayerEvent.Clone event, CallbackInfo ci){
        var original = event.getOriginal();

        original.reviveCaps();
        original.getCapability(ModSetup.PLAYER_KNOWLEDGE).ifPresent((oldStore) ->
                event.getEntity().getCapability(ModSetup.PLAYER_KNOWLEDGE).ifPresent((newStore) ->
                        newStore.copyFrom(oldStore)
                )
        );
        original.invalidateCaps();

        ci.cancel();
    }
}
