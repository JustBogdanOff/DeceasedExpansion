package bogdan.deceased_expansion.access;

import net.minecraft.world.level.block.Block;
import net.minecraftforge.event.level.BlockEvent;

public interface IModifiedBlock extends IInteractable {
    default Block self(){
        return (Block) this;
    }

    default boolean notifyBreak(BlockEvent.BreakEvent event){
        if(event.getLevel().getBlockEntity(event.getPos()) instanceof ILootrBE lootrBE){
            return lootrBE.getTable() != null;
        }
        return false;
    }
}
