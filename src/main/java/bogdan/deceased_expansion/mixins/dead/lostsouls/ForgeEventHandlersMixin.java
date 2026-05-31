package bogdan.deceased_expansion.mixins.dead.lostsouls;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import mcjty.lostcities.api.ILostCityInformation;
import mcjty.lostsouls.ForgeEventHandlers;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Difficulty;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = ForgeEventHandlers.class, remap = false)
abstract class ForgeEventHandlersMixin {
    @WrapOperation(
            method = "onTickEvent",
            at = @At(
                    value = "INVOKE",
                    target = "Lmcjty/lostsouls/ForgeEventHandlers;handleSpawn(Lnet/minecraft/server/level/ServerPlayer;Lmcjty/lostcities/api/ILostCityInformation;Z)V"
            )
    )
    void dead$dontCountSpectators(ForgeEventHandlers instance, ServerPlayer distance, ILostCityInformation realHeight, boolean miny, Operation<Void> original, @Local(name = "player") ServerPlayer player){
        if(!player.isSpectator()) original.call(instance, distance, realHeight, miny);
    }

    @Inject(
            method = "onPlayerInteract",
            at = @At("HEAD"),
            cancellable = true
    )
    void dead$ignoreSpectatorsAndPeaceful(PlayerInteractEvent event, CallbackInfo ci){
        if(event.getEntity().isSpectator() || event.getLevel().getDifficulty() == Difficulty.PEACEFUL) ci.cancel();
    }
}
