package bogdan.deceased_expansion.mixins.dead.minecraft;

import bogdan.deceased_expansion.DeceasedMain;
import io.netty.channel.Channel;
import net.minecraft.network.Connection;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Connection.class)
public class ConnectionMixin {
    @Inject(
            method = "handleDisconnection",
            at = @At("HEAD")
    )
    private void dead$debugDoubleDisconnect(CallbackInfo ci){
        if(Boolean.getBoolean("dead.debug.doubleDisconnect") && this.channel != null && !this.channel.isOpen()){
            try{
                throw new Throwable("handleDisconnection() debug logging");
            } catch (Throwable t){
                DeceasedMain.LOGGER.atDebug().setMessage("handleDisconnection() called" + (disconnectionHandled ? " TWICE " : " ") + "for Connection@" + Integer.toHexString(this.hashCode())).setCause(t).log();
            }
        }
    }

    @Shadow private Channel channel;
    @Shadow private boolean disconnectionHandled;
}
