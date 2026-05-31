package bogdan.deceased_expansion.mixins.dead.biomebeats;

import io.github.maki99999.biomebeats.gui.DebugHud;
import net.minecraft.client.gui.GuiGraphics;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = DebugHud.class, remap = false)
abstract class DebugHudMixin {
    @Inject(
            method = "onRenderHUD",
            at = @At("HEAD"),
            cancellable = true
    )
    private static void dead$shutUp(GuiGraphics guiGraphics, CallbackInfo ci){
        if(!Boolean.getBoolean("dead.debug.biomebeats")){
            ci.cancel();
        }
    }
}
