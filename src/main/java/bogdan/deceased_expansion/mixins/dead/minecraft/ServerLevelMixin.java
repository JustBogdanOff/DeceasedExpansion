package bogdan.deceased_expansion.mixins.dead.minecraft;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.core.Holder;
import net.minecraft.core.RegistryAccess;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.storage.WritableLevelData;
import net.minecraftforge.server.ServerLifecycleHooks;
import net.smileycorp.hordes.config.HordeEventConfig;
import org.spongepowered.asm.mixin.Mixin;

import java.util.function.BooleanSupplier;
import java.util.function.Supplier;

@Mixin(value = ServerLevel.class, priority = 500)
public abstract class ServerLevelMixin extends Level {
    protected ServerLevelMixin(WritableLevelData pLevelData, ResourceKey<Level> pDimension, RegistryAccess pRegistryAccess, Holder<DimensionType> pDimensionTypeRegistration, Supplier<ProfilerFiller> pProfiler, boolean pIsClientSide, boolean pIsDebug, long pBiomeZoomSeed, int pMaxChainedNeighborUpdates) {
        super(pLevelData, pDimension, pRegistryAccess, pDimensionTypeRegistration, pProfiler, pIsClientSide, pIsDebug, pBiomeZoomSeed, pMaxChainedNeighborUpdates);
    }

    @WrapMethod(
            method = "tick"
    )
    private void dead$tickChunkMap(BooleanSupplier pHasTimeLeft, Operation<Void> original){
        if(HordeEventConfig.pauseEventServer.get() && ServerLifecycleHooks.getCurrentServer().getPlayerCount() <= 0){
            var profiler = this.getProfiler();
            profiler.push("chunkSource");
            this.getChunkSource().tick(pHasTimeLeft, false);
            profiler.pop();
            this.tickBlockEntities();
        }
        else original.call(pHasTimeLeft);
    }
}
