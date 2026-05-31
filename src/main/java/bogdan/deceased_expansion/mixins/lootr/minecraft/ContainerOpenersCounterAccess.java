package bogdan.deceased_expansion.mixins.lootr.minecraft;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.ContainerOpenersCounter;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(ContainerOpenersCounter.class)
public interface ContainerOpenersCounterAccess {
    @Invoker("onOpen")
    void dead$onOpen(Level level, BlockPos pos, BlockState state);

    @Invoker("onClose")
    void dead$onClose(Level level, BlockPos pos, BlockState state);

    @Invoker("openerCountChanged")
    void dead$openerCountChanged(Level level, BlockPos pos, BlockState state, int count, int openCount);
}
