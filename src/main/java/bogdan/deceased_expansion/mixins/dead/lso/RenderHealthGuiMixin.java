package bogdan.deceased_expansion.mixins.dead.lso;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import sfiomn.legendarysurvivaloverhaul.client.render.RenderHealthGui;

@Mixin(value = RenderHealthGui.class, remap = false)
public abstract class RenderHealthGuiMixin {
    @ModifyExpressionValue(
            method = "drawHealthBar",
            at = @At(
                    value = "INVOKE",
                    target = "Lsfiomn/legendarysurvivaloverhaul/common/integration/overflowingbars/OverflowingBarsUtil;isHealthBarOverflowing()Z"
            )
    )
    private static boolean dead$healthBarCompact(boolean original){
        return true;
    }
}
