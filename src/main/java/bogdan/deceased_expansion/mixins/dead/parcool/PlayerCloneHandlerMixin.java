package bogdan.deceased_expansion.mixins.dead.parcool;

import com.alrex.parcool.common.capability.Parkourability;
import com.alrex.parcool.common.handlers.PlayerCloneHandler;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.entity.player.PlayerEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = PlayerCloneHandler.class, remap = false)
public abstract class PlayerCloneHandlerMixin {
    @Inject(
            method = "onClone",
            at = @At("HEAD"),
            cancellable = true
    )
    private static void dead$invalidateCaps(PlayerEvent.Clone event, CallbackInfo ci){
        Player from = event.getOriginal();
        from.reviveCaps();
        Parkourability pFrom = Parkourability.get(from),
                        pTo = Parkourability.get(event.getEntity());
        if (pFrom != null && pTo != null)
            pTo.CopyFrom(pFrom);
        from.invalidateCaps();

        ci.cancel();
    }
}
