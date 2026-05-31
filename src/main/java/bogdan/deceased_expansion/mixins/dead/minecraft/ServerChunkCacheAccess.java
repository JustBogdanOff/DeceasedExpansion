package bogdan.deceased_expansion.mixins.dead.minecraft;

import net.minecraft.server.level.DistanceManager;
import net.minecraft.server.level.ServerChunkCache;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ServerChunkCache.class)
public interface ServerChunkCacheAccess {
    @Accessor("distanceManager")
    DistanceManager dead$getDistanceManager();
}
