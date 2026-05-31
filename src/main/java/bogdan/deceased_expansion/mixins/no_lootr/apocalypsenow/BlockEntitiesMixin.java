package bogdan.deceased_expansion.mixins.no_lootr.apocalypsenow;

import net.mcreator.apocalypsenow.block.entity.*;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.RandomizableContainerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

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
public abstract class BlockEntitiesMixin extends RandomizableContainerBlockEntity {
    protected BlockEntitiesMixin(BlockEntityType<?> pType, BlockPos pPos, BlockState pBlockState) {
        super(pType, pPos, pBlockState);
    }

    @Unique private ResourceLocation dead$savedLootTable;
    @Unique private long dead$savedSeed;

    protected boolean tryLoadLootTable(CompoundTag tag) {
        if (tag.contains("LootTable", 8)) {
            this.dead$savedLootTable = this.lootTable = ResourceLocation.parse(tag.getString("LootTable"));

            if(tag.contains("LootTableSeed"))
                this.dead$savedSeed = this.lootTableSeed = tag.getLong("LootTableSeed");

            return true;
        }

        return false;
    }

    protected boolean trySaveLootTable(CompoundTag tag) {
        if (this.lootTable == null) {
            if(this.dead$savedLootTable != null) {
                var deadTag = new CompoundTag();

                deadTag.putString("LootTable", this.dead$savedLootTable.toString());

                if(this.dead$savedSeed != 0L)
                    deadTag.putLong("LootTableSeed", this.dead$savedSeed);

                tag.put("deceased_lootr", deadTag);
            }

            return false;
        } else {
            tag.putString("LootTable", this.lootTable.toString());

            if (this.lootTableSeed != 0L)
                tag.putLong("LootTableSeed", this.lootTableSeed);

            return true;
        }
    }
}
