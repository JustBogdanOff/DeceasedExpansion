package bogdan.deceased_expansion.mixins.lootr.bakery;

import bogdan.deceased_expansion.access.ILootrBE;
import bogdan.deceased_expansion.access.IMCreatorMenu;
import bogdan.deceased_expansion.content.MixinOpenersCounter;
import bogdan.deceased_expansion.mixins.lootr.minecraft.BlockEntityMixin;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import de.cristelknight.doapi.common.block.entity.CabinetBlockEntity;
import de.cristelknight.doapi.common.block.entity.SideBoardBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.Container;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.entity.ContainerOpenersCounter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.common.util.LazyOptional;
import noobanidus.mods.lootr.api.LootrAPI;
import noobanidus.mods.lootr.data.SpecialChestInventory;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Mixin({
        CabinetBlockEntity.class, SideBoardBlockEntity.class
})
public abstract class BlockEntitiesMixin extends BlockEntityMixin.BaseContainerBEMixin.RandomizableCBEMixin implements ILootrBE {
    @Unique Set<UUID> dead$openers = new HashSet<>();
    @Unique ResourceLocation dead$lootTable;
    @Unique long dead$seed = -1L;
    @Unique boolean dead$savingToItem;
    @Unique UUID dead$tileId;

    public UUID getTileId() {
        if (dead$tileId == null)
            dead$tileId = UUID.randomUUID();

        return dead$tileId;
    }

    protected void dead$saveToItem(ItemStack stack, Operation<Void> original) {
        dead$savingToItem = true;
        original.call(stack);
        dead$savingToItem = false;
    }

    public void dead$unpackLootTable(Player player, Operation<Void> original) {
    }

    protected void dead$saveAdditional(CompoundTag tag, Operation<Void> original) {
        original.call(tag);
        ContainerHelper.loadAllItems(tag, getItems());
        if (dead$lootTable != null) {
            tag.putString("LootTable", dead$lootTable.toString());

            if (dead$seed != -1L) {
                tag.putLong("LootTableSeed", dead$seed);
            }
        }

        if (!LootrAPI.shouldDiscard() && !dead$savingToItem) {
            tag.putUUID("tileId", getTileId());
            ListTag list = new ListTag();

            for (UUID opener : dead$openers) {
                list.add(NbtUtils.createUUID(opener));
            }

            tag.put("LootrOpeners", list);
        }
    }

    protected void dead$load(CompoundTag tag, Operation<Void> original) {
        if (tag.contains("specialLootChest_table", 8)) {
            dead$lootTable = ResourceLocation.parse(tag.getString("specialLootChest_table"));
        }

        if (tag.contains("specialLootChest_seed", 4)) {
            dead$seed = tag.getLong("specialLootChest_seed");
        }

        if (dead$lootTable == null && tag.contains("LootTable", 8)) {
            dead$lootTable = ResourceLocation.parse(tag.getString("LootTable"));

            if (dead$seed == 0L && tag.contains("LootTableSeed", 4))
                dead$seed = tag.getLong("LootTableSeed");
        }

        if (dead$lootTable == null && tag.contains("deceased_lootr")) {
            var deadTag = tag.getCompound("deceased_lootr");

            dead$lootTable = ResourceLocation.parse(deadTag.getString("LootTable"));

            if (dead$seed == 0L && deadTag.contains("LootTableSeed"))
                dead$seed = deadTag.getLong("LootTableSeed");
        }

        if (tag.hasUUID("tileId")) {
            dead$tileId = tag.getUUID("tileId");
        }

        if (dead$tileId == null) {
            getTileId();
        }

        if (tag.contains("LootrOpeners")) {
            ListTag openers = tag.getList("LootrOpeners", 11);
            dead$openers.clear();

            for (Tag item : openers) {
                dead$openers.add(NbtUtils.loadUUID(item));
            }
        }

        setItems(NonNullList.withSize(this.getContainerSize(), ItemStack.EMPTY));
        ContainerHelper.loadAllItems(tag, getItems());

        requestModelDataUpdate();
        original.call(tag);
    }

    public void startOpen(Player player) {
        if (!this.remove && !player.isSpectator()) {
            dead$getCounter().incrementOpeners(player, level, worldPosition, this.getBlockState());
        }
    }

    public void stopOpen(Player player) {
        if (!this.remove && !player.isSpectator()) {
            dead$getCounter().decrementOpeners(player, level, worldPosition, this.getBlockState());
        }
    }

    public ResourceLocation getTable() {
        return dead$lootTable;
    }

    public BlockPos getPosition() {
        return worldPosition;
    }

    public long getSeed() {
        return dead$seed;
    }

    public Set<UUID> getOpeners() {
        return dead$openers;
    }

    protected void dead$setLootTable(ResourceLocation lootTable, long seed, Operation<Void> original) {
        dead$lootTable = lootTable;
        dead$seed = seed;
        original.call(lootTable, seed);
    }

    public <T> LazyOptional<T> dead$getCapability(Capability<T> cap, Direction side, Operation<LazyOptional<T>> original) {
        return cap == ForgeCapabilities.ITEM_HANDLER ? LazyOptional.empty() : original.call(cap, side);
    }

    public void updatePacketViaState() {
        if (level != null && !level.isClientSide) {
            BlockState state = level.getBlockState(worldPosition);
            level.sendBlockUpdated(worldPosition, state, state, 8);
        }
    }

    @Mixin(ChestBlockEntity.class)
    abstract static class ChestBEMixin extends RandomizableCBEMixin {
        @Shadow @Final private ContainerOpenersCounter openersCounter;

        @Unique
        protected ContainerOpenersCounter dead$getChestCounter(){
            return openersCounter;
        }


        @Mixin(SideBoardBlockEntity.class)
        abstract static class SideBoardBEMixin extends ChestBEMixin implements ILootrBE{
            @Unique ContainerOpenersCounter dead$openersCounter;

            @Override public ContainerOpenersCounter dead$getCounter(){
                return dead$openersCounter;
            }

            @Inject(
                    method = "<init>",
                    at = @At("RETURN")
            )
            void dead$initCounter(CallbackInfo ci) {
                dead$openersCounter = new MixinOpenersCounter(dead$getChestCounter()) {
                    protected boolean isOwnContainer(Player player) {
                        var menu = player.containerMenu;
                        Container inventory = null;
                        if (menu instanceof ChestMenu chestMenu)
                            inventory = chestMenu.getContainer();

                        if (menu instanceof IMCreatorMenu access)
                            inventory = access.dead$getContainer();

                        if (inventory instanceof SpecialChestInventory data) {
                            if (data.getTileId() == null) {
                                return data.getBlockEntity(SideBoardBEMixin.this.level) == (Object) SideBoardBEMixin.this;
                            }

                            return data.getTileId().equals(SideBoardBEMixin.this.getTileId());
                        }

                        return false;
                    }
                };
            }
        }
    }

    @Mixin(CabinetBlockEntity.class)
    abstract static class CabinetBEMixin extends RandomizableCBEMixin implements ILootrBE {
        @Shadow(remap = false) @Final private ContainerOpenersCounter stateManager;
        @Unique ContainerOpenersCounter dead$openersCounter;

        @Override public ContainerOpenersCounter dead$getCounter(){
            return dead$openersCounter;
        }

        @Inject(
                method = "<init>(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundEvent;)V",
                at = @At("RETURN"),
                remap = false
        )
        void dead$initCounter(CallbackInfo ci) {
            dead$openersCounter = new MixinOpenersCounter(stateManager) {
                protected boolean isOwnContainer(Player player) {
                    var menu = player.containerMenu;
                    Container inventory = null;
                    if (menu instanceof ChestMenu chestMenu)
                        inventory = chestMenu.getContainer();

                    if (menu instanceof IMCreatorMenu access)
                        inventory = access.dead$getContainer();

                    if (inventory instanceof SpecialChestInventory data) {
                        if (data.getTileId() == null) {
                            return data.getBlockEntity(CabinetBEMixin.this.level) == (Object) CabinetBEMixin.this;
                        }

                        return data.getTileId().equals(CabinetBEMixin.this.getTileId());
                    }

                    return false;
                }
            };
        }
    }
}
