package bogdan.deceased_expansion.mixins.dead.quark;

import blusunrize.immersiveengineering.common.gui.SorterMenu;
import com.simibubi.create.content.equipment.blueprint.BlueprintMenu;
import com.simibubi.create.content.logistics.filter.FilterMenu;
import com.simibubi.create.content.logistics.redstoneRequester.RedstoneRequesterMenu;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.violetmoon.quark.base.handler.InventoryTransferHandler;

@Mixin(value = InventoryTransferHandler.class, remap = false)
abstract class InventoryTransferHandlerMixin {
    @Inject(
            method = "accepts",
            at = @At("HEAD"),
            cancellable = true
    )
    private static void dead$excludeFilter(AbstractContainerMenu container, Player player, CallbackInfoReturnable<Boolean> cir){
        if(
                container instanceof FilterMenu ||
                container instanceof RedstoneRequesterMenu ||
                container instanceof SorterMenu ||
                container instanceof BlueprintMenu
        )
            cir.setReturnValue(false);
    }
}
