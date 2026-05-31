package bogdan.deceased_expansion.mixins.lootr.apocalypsenow;

import bogdan.deceased_expansion.access.IMCreatorBE;
import bogdan.deceased_expansion.access.IMCreatorMenu;
import bogdan.deceased_expansion.mixins.lootr.minecraft.BlockEntityMixin;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.mcreator.apocalypsenow.block.entity.*;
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
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.ContainerOpenersCounter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.common.util.LazyOptional;
import noobanidus.mods.lootr.api.LootrAPI;
import noobanidus.mods.lootr.data.SpecialChestInventory;
import org.spongepowered.asm.mixin.*;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;

@Mixin(value = {
        AcaciacrateBlockEntity.class, AcaciaPlanksStashBlockEntity.class, BirchcrateBlockEntity.class,
        BirchPlanksStashBlockEntity.class, BlackpetrolbarrelBlockEntity.class, BluepetrolbarrelBlockEntity.class,
        BrownpetrolbarrelBlockEntity.class, CarboardboxBlockEntity.class, CherrycrateBlockEntity.class,
        CherryPlanksStashBlockEntity.class, CokevendingmachineBlockEntity.class, CorpseclothBlockEntity.class,
        CorpsesackBlockEntity.class, CyanpetrolbarrelBlockEntity.class, DarkcrateBlockEntity.class,
        DarkPlanksStashBlockEntity.class, DesertmilitarystorageBlockEntity.class, EmptymarketshelvesBlockEntity.class,
        GraypetrolbarrelBlockEntity.class, GreenpetrolbarrelBlockEntity.class, IceBlockEntity.class,
        IroncrateBlockEntity.class, IronlockerBlockEntity.class, IronsafeBlockEntity.class,
        JunglecrateBlockEntity.class, JunglePlanksStashBlockEntity.class, LargeshelvesBlockEntity.class,
        LargeshelvesfillBlockEntity.class, LightbluepetrolbarrelBlockEntity.class, LigthgraypetrolbarrelBlockEntity.class,
        LimepetrolbarrelBlockEntity.class, MagazineBoxesBlockEntity.class, MagentapetrolbarrelBlockEntity.class,
        MangrovecrateBlockEntity.class, MangrovePlanksStashBlockEntity.class, MarketfridgeBlockEntity.class,
        MarketshelvesBlockEntity.class, MechanicsToolChestBlockEntity.class, MedicalBoxBlockEntity.class,
        MedicalStorageBlockEntity.class, MedicineboxesBlockEntity.class, MetalShelvesBlockEntity.class,
        MetalshelvesfiveBlockEntity.class, MetalshelvesoneBlockEntity.class, MetalshelvesthreeBlockEntity.class,
        MetalShevelstwoBlockEntity.class, MetelshelvesfourBlockEntity.class, MilitaryboxBlockEntity.class,
        MilitarystorageBlockEntity.class, OakPlanksStashBlockEntity.class, OrangepetrolbarrelBlockEntity.class,
        PalletStorageBlockEntity.class, PetrolbarrelBlockEntity.class, PinkpetrolbarrelBlockEntity.class,
        PorpsivendingmachineBlockEntity.class, PurplepetrolbarrelBlockEntity.class, RainCollectorBlockEntity.class,
        RedpetrolbarrelBlockEntity.class, SedexboxBlockEntity.class, SprucecrateBlockEntity.class,
        SprucePlanksStashBlockEntity.class, Trashcan1BlockEntity.class, TrashcanBlockEntity.class,
        TrashcannBlockEntity.class, WashingmachineBlockEntity.class, WhitepetrolbarrelBlockEntity.class,
        WoodencrateBlockEntity.class, YellowpetrolbarrelBlockEntity.class
})
public abstract class BlockEntitiesMixin extends BlockEntityMixin.BaseContainerBEMixin.RandomizableCBEMixin implements IMCreatorBE {
    @Unique ContainerOpenersCounter dead$openersCounter = new ContainerOpenersCounter() {
        protected void onOpen(Level leve, BlockPos pos, BlockState state) {}

        protected void onClose(Level level, BlockPos pos, BlockState state) {}

        protected void openerCountChanged(Level level, BlockPos pos, BlockState state, int p_155069_, int p_155070_) {}

        protected boolean isOwnContainer(Player player) {
            var menu = player.containerMenu;
            Container inventory = null;
            if (menu instanceof ChestMenu chestMenu)
                inventory = chestMenu.getContainer();

            if(menu instanceof IMCreatorMenu access)
                inventory = access.dead$getContainer();

            if(inventory instanceof SpecialChestInventory data) {
                if (data.getTileId() == null) {
                    return data.getBlockEntity(BlockEntitiesMixin.this.level) == (Object) BlockEntitiesMixin.this;
                }

                return data.getTileId().equals(BlockEntitiesMixin.this.getTileId());
            }

            return false;
        }
    };

    @Override public ContainerOpenersCounter dead$getCounter(){
        return dead$openersCounter;
    }

    public NonNullList<ItemStack> dead$getItems(){
        return getItems();
    }

    public AbstractContainerMenu build(int id, Inventory playerInventory, Container lootrInventory, int rows){
        AbstractContainerMenu menu = Objects.requireNonNull(createMenu(id, playerInventory, playerInventory.player));
        ((IMCreatorMenu) menu).redoMenu(lootrInventory, playerInventory);
        return menu;
    }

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
}
