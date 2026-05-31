package bogdan.deceased_expansion.mixins.dead.createcentralkitchen;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.simibubi.create.foundation.blockEntity.SyncedBlockEntity;
import net.minecraftforge.items.ItemStackHandler;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import plus.dragons.createcentralkitchen.content.contraptions.blazeStove.BlazeStoveBlockEntity;
import vectorwing.farmersdelight.common.utility.ItemUtils;

@Mixin(BlazeStoveBlockEntity.class)
abstract class BlazeStoveBlockEntityMixin {
    @WrapMethod(
            method = "dropAll",
            remap = false
    )
    void dead$howTheHell(Operation<Void> original){
        if(ItemUtils.doesInventoryHaveItems(inventory)){
            ItemUtils.dropItems(thiz().getLevel(), thiz().getBlockPos(), this.inventory);
            thiz().notifyUpdate();
        }
    }

    @Unique SyncedBlockEntity thiz(){
        return (SyncedBlockEntity) (Object) this;
    }

    @Shadow(remap = false) @Final private ItemStackHandler inventory;
}
