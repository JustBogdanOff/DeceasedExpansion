package bogdan.deceased_expansion.content.items;

import net.mcreator.apocalypsenow.init.ApocalypsenowModItems;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;

import javax.annotation.Nullable;
import java.util.List;

public class PitySlipItem extends Item {
    public PitySlipItem() {
        super(new Item.Properties().rarity(Rarity.UNCOMMON).stacksTo(64));
    }

    @Override public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand){
        var stack = player.getItemInHand(hand);
        if(!level.isClientSide){
            var rand = level.getRandom().nextIntBetweenInclusive(1, 10);

            ItemStack money;
            if (rand < 10)  money = ApocalypsenowModItems.MONEY.get().getDefaultInstance();
            else money = ApocalypsenowModItems.MONEY_BLOCK.get().getDefaultInstance();

            if (!player.getInventory().add(money)) {
                player.drop(money, false, false);
                player.displayClientMessage(Component.translatable("item.deceased_expansion.pity_slip.use.fail").withStyle(ChatFormatting.DARK_RED), true);
            }
            stack.shrink(1);
        }

        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
    }

    @Override public void appendHoverText (ItemStack stack, @Nullable Level worldIn, List<Component> tooltip, TooltipFlag flagIn){
        tooltip.add(Component.translatable("item.deceased_expansion.pity_slip.desc").withStyle(ChatFormatting.DARK_GRAY).withStyle(ChatFormatting.ITALIC));
        tooltip.add(Component.translatable("item.deceased_expansion.pity_slip.desc.use").withStyle(ChatFormatting.GOLD));
        super.appendHoverText(stack, worldIn, tooltip, flagIn);
    }
}
