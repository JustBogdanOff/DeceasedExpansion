package bogdan.deceased_expansion.mixins.dead.hordes;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.smileycorp.hordes.hordeevent.data.HordeScriptLoader;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value = HordeScriptLoader.class, remap = false)
abstract class HordeScriptLoaderMixin {
    @WrapOperation(
            method = "lambda$applyScripts$3",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/smileycorp/hordes/common/HordesLogger;logInfo(Ljava/lang/Object;)V"
            )
    )
    private static void dead$reduceLogSpam(Object message, Operation<Void> original){
        if(!Boolean.getBoolean("dead.hordes.noLog"))
            original.call(message);
    }
}
