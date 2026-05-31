package bogdan.deceased_expansion.mixins.no_lootr.furniture.refurbished;

import com.mrcrayfish.furniture.refurbished.blockentity.BasicLootBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.RandomizableContainerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(BasicLootBlockEntity.class)
public abstract class BasicLootBlockEntityMixin extends RandomizableContainerBlockEntity {
    protected BasicLootBlockEntityMixin(BlockEntityType<?> pType, BlockPos pPos, BlockState pBlockState) {
        super(pType, pPos, pBlockState);
    }

    @Unique
    private ResourceLocation dead$savedLootTable;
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
