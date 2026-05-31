package bogdan.deceased_expansion.mixins.lootr.minecraft;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BaseContainerBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.RandomizableContainerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.extensions.IForgeBlockEntity;
import net.minecraftforge.common.util.LazyOptional;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;


@Mixin(BlockEntity.class)
public abstract class BlockEntityMixin implements IForgeBlockEntity {
    @Shadow protected Level level;
    @Shadow protected boolean remove;
    @Shadow @Final protected BlockPos worldPosition;

    @Shadow public abstract BlockState getBlockState();

    @WrapMethod(
            method = "saveToItem"
    )
    protected void dead$saveToItem(ItemStack stack, Operation<Void> original){
        original.call(stack);
    }

    @Mixin(BaseContainerBlockEntity.class)
    public static abstract class BaseContainerBEMixin extends BlockEntityMixin implements Container {
        @Shadow public abstract void load(CompoundTag tag);

        @WrapMethod(
                method = "saveAdditional"
        )
        protected void dead$saveAdditional(CompoundTag tag, Operation<Void> original){
            original.call(tag);
        }

        @WrapMethod(
                method = "load"
        )
        protected void dead$load(CompoundTag tag, Operation<Void> original){
            original.call(tag);
        }

        @WrapMethod(
                method = "getCapability",
                remap = false
        )
        public <T> LazyOptional<T> dead$getCapability(Capability<T> cap, Direction side, Operation<LazyOptional<T>> original){
            return original.call(cap, side);
        }

        @Mixin(RandomizableContainerBlockEntity.class)
        public static abstract class RandomizableCBEMixin extends BaseContainerBEMixin {
            @Shadow protected ResourceLocation lootTable;
            @Shadow public abstract AbstractContainerMenu createMenu(int id, Inventory inventory, Player player);
            @Shadow protected abstract NonNullList<ItemStack> getItems();
            @Shadow protected abstract void setItems(NonNullList<ItemStack> stacks);
            @Shadow protected abstract boolean tryLoadLootTable(CompoundTag tag);
            @Shadow protected abstract boolean trySaveLootTable(CompoundTag tag);

            @WrapMethod(
                    method = "unpackLootTable"
            )
            protected void dead$unpackLootTable(Player player, Operation<Void> original){
                original.call(player);
            }

            @WrapMethod(
                    method = "setLootTable(Lnet/minecraft/resources/ResourceLocation;J)V"
            )
            protected void dead$setLootTable(ResourceLocation lootTable, long seed, Operation<Void> original){
                original.call(lootTable, seed);
            }
        }
    }
}
