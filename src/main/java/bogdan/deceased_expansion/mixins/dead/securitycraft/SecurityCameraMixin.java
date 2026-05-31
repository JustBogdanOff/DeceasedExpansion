package bogdan.deceased_expansion.mixins.dead.securitycraft;

import net.geforcemods.securitycraft.entity.camera.SecurityCamera;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(SecurityCamera.class)
abstract class SecurityCameraMixin {
    @ModifyVariable(
            method = "discardCamera",
            name = "chunkLoadingDistance",
            at = @At(value = "STORE", ordinal = 0),
            remap = false
    )
    private int dead$reduceRadius(int original){
        return 0;
    }
}
