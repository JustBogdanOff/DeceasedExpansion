package bogdan.deceased_expansion.mixins.dead.refurbished;

import com.mrcrayfish.furniture.refurbished.blockentity.BasicLootBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.WorldlyContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.RandomizableContainerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(BasicLootBlockEntity.class)
public abstract class BasicLootBlockEntityMixin extends RandomizableContainerBlockEntity implements WorldlyContainer {
    protected BasicLootBlockEntityMixin(BlockEntityType<?> pType, BlockPos pPos, BlockState pBlockState) {
        super(pType, pPos, pBlockState);
    }

    public boolean canPlaceItem(int pIndex, ItemStack pStack) {
        return true;
    }
}
