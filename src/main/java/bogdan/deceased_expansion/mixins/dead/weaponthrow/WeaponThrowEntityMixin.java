package bogdan.deceased_expansion.mixins.dead.weaponthrow;

import com.dainxt.weaponthrow.config.WeaponThrowConfig;
import com.dainxt.weaponthrow.projectile.WeaponThrowEntity;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(Entity.class)
abstract class WeaponThrowEntityMixin {
    @WrapMethod(
            method = "stopSeenByPlayer"
    )
    protected void dead$stopSeenByPlayer(ServerPlayer pServerPlayer, Operation<Void> original) {
        original.call(pServerPlayer);
    }

    @WrapMethod(
            method = "onRemovedFromWorld"
    )
    protected void dead$onRemovedFromWorld(Operation<Void> original){
        original.call();
    }

    @Shadow @Final public abstract void setPosRaw(double pX, double pY, double pZ);
    @Shadow public abstract Vec3 getDeltaMovement();
    @Shadow public abstract Vec3 position();
    @Shadow public abstract void setDeltaMovement(Vec3 pDeltaMovement);
    @Shadow @Final protected SynchedEntityData entityData;

    @Mixin(AbstractArrow.class)
    abstract static class AbstractArrowMixin extends WeaponThrowEntityMixin {
        @Shadow public abstract void setNoPhysics(boolean pNoPhysics);

        @Mixin(WeaponThrowEntity.class)
        abstract static class ActualMixin extends AbstractArrowMixin {
            @Shadow(remap = false) @Final private static EntityDataAccessor<Byte> LOYALTY_LEVEL;

            @Override
            public void dead$stopSeenByPlayer(ServerPlayer pServerPlayer, Operation<Void> original) {
                if(WeaponThrowConfig.SERVER.returnEnchant.get() && entityData.get(LOYALTY_LEVEL) > 0){
                    setNoPhysics(true);
                    var newPos = position().subtract(getDeltaMovement());
                    setPosRaw(newPos.x, newPos.y, newPos.z);
                    setDeltaMovement(Vec3.ZERO);
                }
            }
        }
    }
}
