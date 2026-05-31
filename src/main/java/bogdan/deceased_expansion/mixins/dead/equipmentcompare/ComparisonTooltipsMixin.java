package bogdan.deceased_expansion.mixins.dead.equipmentcompare;

import com.anthonyhilyard.equipmentcompare.gui.ComparisonTooltips;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipPositioner;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

@Mixin(value = ComparisonTooltips.class, remap = false)
abstract class ComparisonTooltipsMixin {
    @Inject(
            method = "render",
            at = @At(
                    value = "INVOKE",
                    target = "Lcom/anthonyhilyard/equipmentcompare/gui/ComparisonTooltips;drawTooltip(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/client/gui/screens/inventory/tooltip/ClientTooltipPositioner;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/client/renderer/Rect2i;Ljava/util/List;Lnet/minecraft/client/gui/Font;Lnet/minecraft/client/gui/screens/Screen;IZZI)V",
                    ordinal = 0
            ),
            cancellable = true
    )
    private static void dead$disableDrawForEmpty(GuiGraphics graphics, ClientTooltipPositioner positioner, int x, int y, ItemStack itemStack, Minecraft minecraft, Font font, Screen screen, CallbackInfoReturnable<Boolean> cir, @Local(name = "equippedItems") List<ItemStack> equippedItems){
        for(var item : equippedItems){
            if(!item.isEmpty()) return;
        }

        cir.setReturnValue(false);
    }
}
