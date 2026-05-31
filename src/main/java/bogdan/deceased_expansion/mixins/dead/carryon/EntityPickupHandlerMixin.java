package bogdan.deceased_expansion.mixins.dead.carryon;

import com.sighs.handheldmoon.block.FullMoonBlockEntity;
import com.sighs.handheldmoon.block.MoonlightLampBlockEntity;
import mcjty.lostcities.api.ILostCityInformation;
import mcjty.lostsouls.data.LostChunkData;
import mcjty.lostsouls.data.LostSoulData;
import mcjty.lostsouls.setup.Config;
import mcjty.lostsouls.setup.ModSetup;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import tschipp.carryon.common.carry.PickupHandler;

import java.util.function.BiFunction;

@Mixin(value = PickupHandler.class, remap = false)
public class EntityPickupHandlerMixin {
    @Inject(
            method = "canCarryGeneral",
            at = @At("RETURN"),
            cancellable = true
    )
    private static void dead$checkHauntedBuilding(ServerPlayer player, Vec3 pos, CallbackInfoReturnable<Boolean> cir){
        ServerLevel level = player.serverLevel();

        ILostCityInformation info;
        if ((info = ModSetup.lostCities.getLostInfo(level)) != null) {
            int chunkZ;
            int chunkX;
            BlockPos blockPos = new BlockPos((int) pos.x, (int) pos.y, (int) pos.z);
            LostChunkData data = LostSoulData.getSoulData(level, chunkX = blockPos.getX() >> 4, chunkZ = blockPos.getZ() >> 4, info);
            String buildingType = info.getChunkInfo(chunkX, chunkZ).getBuildingType();

            if (buildingType != null && !Config.getExcludedBuildings().contains(buildingType) && data.isHaunted() && data.getNumberKilled() < data.getTotalMobs()) {
                cir.setReturnValue(false);
            }
        }
    }

    @Inject(
            method = "tryPickUpBlock",
            at = @At("HEAD"),
            cancellable = true
    )
    private static void dead$disableForMoonlight(ServerPlayer player, BlockPos pos, Level level, BiFunction<BlockState, BlockPos, Boolean> pickupCallback, CallbackInfoReturnable<Boolean> cir){
        var be = level.getBlockEntity(pos);
        if(be instanceof MoonlightLampBlockEntity || be instanceof FullMoonBlockEntity) cir.setReturnValue(false);
    }
}
