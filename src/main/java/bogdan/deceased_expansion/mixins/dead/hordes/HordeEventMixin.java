package bogdan.deceased_expansion.mixins.dead.hordes;

import net.minecraft.commands.CommandSourceStack;
import net.minecraft.server.level.ServerPlayer;
import net.smileycorp.hordes.hordeevent.capability.HordeEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = HordeEvent.class, remap = false)
abstract class HordeEventMixin {
    @Inject(
            method = "tryStartEvent",
            at = @At("HEAD")
    )
    private void dead$sparkLogHorde(ServerPlayer player, int duration, boolean isCommand, CallbackInfo ci){
        if(player != null && Boolean.getBoolean("dead.sparkLogHordes")){
            var server = player.getServer();
            if(server == null) return;

            server.getCommands().performPrefixedCommand(new CommandSourceStack(
                    player.createCommandSourceStack().source,
                    player.position(),
                    player.getRotationVector(),
                    player.serverLevel(),
                    4,
                    player.getDisplayName().getString(),
                    player.getDisplayName(),
                    server,
                    null
            ), "spark profiler --timeout 300");
        }
    }
}
