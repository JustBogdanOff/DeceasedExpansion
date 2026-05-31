package bogdan.deceased_expansion.mixins.no_lootr.redeco;

import com.delta.redeco.block.entity.custom.CabinetBlockEntity;
import com.delta.redeco.block.entity.custom.DrawersBlockEntity;
import com.delta.redeco.block.entity.custom.SideTableBlockEntity;
import com.delta.redeco.block.entity.custom.TrashBinBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.RandomizableContainerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin({
        TrashBinBlockEntity.class, CabinetBlockEntity.class, DrawersBlockEntity.class, SideTableBlockEntity.class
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
