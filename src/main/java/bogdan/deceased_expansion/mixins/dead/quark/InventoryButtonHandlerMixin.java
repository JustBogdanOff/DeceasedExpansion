package bogdan.deceased_expansion.mixins.dead.quark;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.gui.screens.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.violetmoon.quark.api.IQuarkButtonAllowed;
import org.violetmoon.quark.base.client.handler.InventoryButtonHandler;

@Mixin(value = InventoryButtonHandler.class, remap = false)
public abstract class InventoryButtonHandlerMixin {
    @Definition(id = "allow", type = IQuarkButtonAllowed.class)
    @Expression("? instanceof allow")
    @ModifyExpressionValue(
            method = "initGui",
            at = @At("MIXINEXTRAS:EXPRESSION")
    )
    private static boolean dead$removeQuarkFromSophisticated(boolean original, @Local(name = "screen") Screen screen) {
        if(screen.getClass().getName().startsWith("net.p3pp3rf1y.sophisticatedbackpacks.client.gui."))
            return false;
        else
            return original;
    }
}
