package bogdan.deceased_expansion.mixins.dead.binoculars;

import bogdan.deceased_expansion.access.IBinocularsProxy;
import com.keerdm.binocularsmod.client.BinocularsOverlay;
import com.keerdm.binocularsmod.item.BinocularsItem;
import com.keerdm.binocularsmod.network.ModNetworking;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.slf4j.Logger;
import org.spongepowered.asm.mixin.*;

@Mixin(BinocularsItem.class)
public abstract class BinocularsItemMixin implements IBinocularsProxy {
    /**
     * @author Bogdan_Off
     * @reason Prevent calling one-sided class (BinocularsOverlay) method
     */
    @Overwrite
    public void releaseUsing(ItemStack stack, Level level, LivingEntity entity, int timeLeft) {
        LOGGER.debug("releaseUsing called. TimeLeft: {}", timeLeft);
        if (level.isClientSide) {
            dead$stopUsingBinoculars();
        }

        if (entity instanceof Player player) {
            if (!level.isClientSide) {
                ModNetworking.sendToAll(new ModNetworking.BinocularsAnimationMessage(player.getId(), false, 1));
            }

            player.playSound(SoundEvents.SPYGLASS_STOP_USING, 0.5F, 1.0F + (level.random.nextFloat() - level.random.nextFloat()) * 0.4F);
        }

    }

    /**
     * @author Bogdan_Off
     * @reason Prevent calling one-sided class (BinocularsOverlay) method
     */
    @Overwrite
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack itemstack = player.getItemInHand(hand);
        LOGGER.debug("BinocularsItem use() called. Hand: {}, Player: {}", hand, player.getName().getString());
        LOGGER.debug("Current item usage state: {}", player.isUsingItem());
        player.playSound(SoundEvents.SPYGLASS_USE, 0.5F, 1.0F + (level.random.nextFloat() - level.random.nextFloat()) * 0.4F);
        if (level.isClientSide) {
            LOGGER.debug("Starting binoculars use on client");
            dead$startUsingBinoculars();
        } else {
            LOGGER.debug("Sending network message from server");
            ModNetworking.sendToAll(new ModNetworking.BinocularsAnimationMessage(player.getId(), true, 1));
        }

        player.startUsingItem(hand);
        return InteractionResultHolder.consume(itemstack);
    }

    @Shadow(remap = false) @Final private static Logger LOGGER;

    @Mixin(BinocularsItem.class)
    private static class ClientSideMixin implements IBinocularsProxy{
        public void dead$stopUsingBinoculars(){
            BinocularsOverlay.stopUsingBinoculars();
        }

        public void dead$startUsingBinoculars(){
            BinocularsOverlay.startUsingBinoculars();
        }
    }
}
