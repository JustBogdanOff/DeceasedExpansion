package bogdan.deceased_expansion.content;

import bogdan.deceased_expansion.mixins.lootr.minecraft.ContainerOpenersCounterAccess;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.ContainerOpenersCounter;
import net.minecraft.world.level.block.state.BlockState;

public abstract class MixinOpenersCounter extends ContainerOpenersCounter {
    @Override
    protected void onOpen(Level level, BlockPos pos, BlockState state) {
        counter.dead$onOpen(level, pos, state);
    }

    @Override
    protected void onClose(Level level, BlockPos pos, BlockState state) {
        counter.dead$onClose(level, pos, state);
    }

    @Override
    protected void openerCountChanged(Level level, BlockPos pos, BlockState state, int count, int openCount) {
        counter.dead$openerCountChanged(level, pos, state, count, openCount);
    }

    public MixinOpenersCounter(ContainerOpenersCounter counter){
        this.counter = (ContainerOpenersCounterAccess) counter;
    }

    private final ContainerOpenersCounterAccess counter;
}
