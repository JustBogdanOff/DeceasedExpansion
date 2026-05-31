package bogdan.deceased_expansion.mixins.dead.minecraft;

import bogdan.deceased_expansion.DeceasedMain;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ChunkPos;
import net.minecraftforge.server.ServerLifecycleHooks;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import static bogdan.deceased_expansion.content.minecraft.AllowedTicketTypesConfig.allowedTypeSubstrings;

@Mixin(DistanceManager.class)
abstract class DistanceManagerMixin {
    @Unique
    private static final double dead$nearest_player_radius = 256.0;

    @Inject(
            method = "addTicket(JLnet/minecraft/server/level/Ticket;)V",
            at = @At("HEAD"),
            cancellable = true
    )
    private void dead$blockTicketIfNoPlayerNearby(long chunkLong, Ticket<?> ticket, CallbackInfo ci) {
        var ticketType = ticket.getType();

        if (dead$isTicketTypeAllowed(ticketType)) {
            return;
        }

        MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
        if (server == null) {
            return;
        }

        for (ServerLevel level : server.getAllLevels()) {
            ServerChunkCache chunkSource = level.getChunkSource();
            DistanceManager distanceManager = ((ServerChunkCacheAccess) chunkSource).dead$getDistanceManager();

            if (distanceManager != (Object) this) {
                continue;
            }

            ChunkPos chunkPos = new ChunkPos(chunkLong);
            Player nearest = level.getNearestPlayer(
                    chunkPos.getMiddleBlockX(), 0.0, chunkPos.getMiddleBlockZ(),
                    dead$nearest_player_radius, false
            );

            if (nearest == null) {
                DeceasedMain.LOGGER.debug("[ChunkTickets] Blocked ticket: {} at {}", ticketType, chunkPos);
                ci.cancel();
            }
            return;
        }
    }

    @Unique
    private static boolean dead$isTicketTypeAllowed(TicketType<?> type) {
        if(
                type == TicketType.PLAYER ||
                type == TicketType.PORTAL ||
                type == TicketType.POST_TELEPORT ||
                type == TicketType.START ||
                type == TicketType.UNKNOWN ||
                type == TicketType.DRAGON
        ) {
            return true;
        }
        String name = type.toString().toLowerCase();
        for (String allowed : allowedTypeSubstrings) {
            if (name.contains(allowed)) {
                return true;
            }
        }
        return false;
    }
}
