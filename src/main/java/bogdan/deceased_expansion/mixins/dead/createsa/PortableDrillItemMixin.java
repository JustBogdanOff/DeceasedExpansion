package bogdan.deceased_expansion.mixins.dead.createsa;

import bogdan.deceased_expansion.access.IPortableDrillProxy;
import net.mcreator.createstuffadditions.item.PortableDrillItem;
import net.mcreator.createstuffadditions.network.CreateSaModVariables;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.SlotAccess;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ClickAction;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraftforge.common.ForgeHooks;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraftforge.registries.ForgeRegistries;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(PortableDrillItem.class)
abstract class PortableDrillItemMixin implements IPortableDrillProxy{
    /**
     * @author Bogdan_Off
     * @reason Client-side classes being loaded server-side
     */
    @Overwrite
    public boolean overrideOtherStackedOnMe(ItemStack localTool, ItemStack potentialFuel, Slot slot, ClickAction action, Player player, SlotAccess access) {
        if (localTool.getCount() > 1) {
            return false;
        } else if (action == ClickAction.SECONDARY && slot.allowModification(player)) {
            if (ForgeHooks.getBurnTime(potentialFuel, null) > 0) {
                if (localTool.getOrCreateTag().getDouble("tagFuel") >= CreateSaModVariables.MapVariables.get(player.level()).gadgetCapacity) {
                    return false;
                } else {
                    double fuelBonus = Math.round(ForgeHooks.getBurnTime(potentialFuel, null) * 0.005);
                    if(player.level().isClientSide && dead$isClientCtrlDown()){
                        int insertedAmount = potentialFuel.getCount();
                        double totalFuelBonus = fuelBonus * (double)potentialFuel.getCount();
                        if (localTool.getOrCreateTag().getDouble("tagFuel") + fuelBonus > CreateSaModVariables.MapVariables.get(player.level()).gadgetCapacity) {
                            insertedAmount += (int)Math.round(CreateSaModVariables.MapVariables.get(player.level()).gadgetCapacity - localTool.getOrCreateTag().getDouble("tagFuel") / fuelBonus);
                        }

                        localTool.getOrCreateTag().putDouble("tagFuel", Math.min(localTool.getOrCreateTag().getDouble("tagFuel") + totalFuelBonus, CreateSaModVariables.MapVariables.get(player.level()).gadgetCapacity));
                        if (potentialFuel.getItem() == Items.LAVA_BUCKET) {
                            if (potentialFuel.getCount() == 1) {
                                access.set(new ItemStack(Items.BUCKET));
                            }

                            if (potentialFuel.getCount() > 1) {
                                ItemHandlerHelper.giveItemToPlayer(player, new ItemStack(Items.BUCKET));
                            }
                        }

                        potentialFuel.shrink(insertedAmount);
                    } else {
                        localTool.getOrCreateTag().putDouble("tagFuel", Math.min(localTool.getOrCreateTag().getDouble("tagFuel") + fuelBonus, CreateSaModVariables.MapVariables.get(player.level()).gadgetCapacity));
                        if (potentialFuel.getItem() == Items.LAVA_BUCKET) {
                            if (potentialFuel.getCount() == 1) {
                                access.set(new ItemStack(Items.BUCKET));
                            }

                            if (potentialFuel.getCount() > 1) {
                                ItemHandlerHelper.giveItemToPlayer(player, new ItemStack(Items.BUCKET));
                            }
                        }

                        potentialFuel.shrink(1);
                    }

                    this.playSound(player, ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("block.fire.extinguish")));
                    return true;
                }
            } else if (potentialFuel.getItem() != Items.WATER_BUCKET && potentialFuel.getItem() != Items.POTION && potentialFuel.getItem() != Items.WET_SPONGE) {
                return false;
            } else if (localTool.getOrCreateTag().getDouble("tagWater") >= CreateSaModVariables.MapVariables.get(player.level()).gadgetCapacity) {
                return false;
            } else {
                double fuelBonus = 0;
                if(player.level().isClientSide && dead$isClientCtrlDown()){
                    int insertedAmount = potentialFuel.getCount();
                    new ItemStack(Items.AIR);
                    ItemStack totalFuelBonus;
                    if (potentialFuel.getItem() == Items.WATER_BUCKET) {
                        totalFuelBonus = new ItemStack(Items.BUCKET);
                        fuelBonus = localTool.getOrCreateTag().getDouble("tagWater") + (double)(100 * potentialFuel.getCount());
                    } else if (potentialFuel.getItem() == Items.POTION) {
                        totalFuelBonus = new ItemStack(Items.GLASS_BOTTLE);
                        fuelBonus = localTool.getOrCreateTag().getDouble("tagWater") + (double)(25 * potentialFuel.getCount());
                    } else {
                        totalFuelBonus = new ItemStack(Items.SPONGE);
                        fuelBonus = localTool.getOrCreateTag().getDouble("tagWater") + (double)(50 * potentialFuel.getCount());
                    }

                    totalFuelBonus.setCount(potentialFuel.getCount());
                    access.set(totalFuelBonus);
                    potentialFuel.shrink(insertedAmount);
                } else {
                    if (potentialFuel.getItem() == Items.WATER_BUCKET) {
                        if (potentialFuel.getCount() == 1) {
                            access.set(new ItemStack(Items.BUCKET));
                        }

                        if (potentialFuel.getCount() > 1) {
                            ItemHandlerHelper.giveItemToPlayer(player, new ItemStack(Items.BUCKET));
                        }

                        fuelBonus = localTool.getOrCreateTag().getDouble("tagWater") + (double)100.0F;
                    } else if (potentialFuel.getItem() == Items.POTION) {
                        if (potentialFuel.getCount() == 1) {
                            access.set(new ItemStack(Items.GLASS_BOTTLE));
                        }

                        if (potentialFuel.getCount() > 1) {
                            ItemHandlerHelper.giveItemToPlayer(player, new ItemStack(Items.GLASS_BOTTLE));
                        }

                        fuelBonus = localTool.getOrCreateTag().getDouble("tagWater") + (double)25.0F;
                    } else {
                        if (potentialFuel.getCount() == 1) {
                            access.set(new ItemStack(Items.SPONGE));
                        }

                        if (potentialFuel.getCount() > 1) {
                            ItemHandlerHelper.giveItemToPlayer(player, new ItemStack(Items.SPONGE));
                        }

                        fuelBonus = localTool.getOrCreateTag().getDouble("tagWater") + (double)50.0F;
                    }

                    potentialFuel.shrink(1);
                }

                localTool.getOrCreateTag().putDouble("tagWater", Math.min(fuelBonus, CreateSaModVariables.MapVariables.get(player.level()).gadgetCapacity));
                this.playSound(player, ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("item.bucket.empty")));
                return true;
            }
        } else {
            return false;
        }
    }

    /**
     * @author Bogdan_Off
     * @reason Client-side class unsafely referenced common-side
     */
    @Overwrite
    public boolean isEnchantable(ItemStack stack) {
        return dead$isEnchantable();
    }

    @Shadow(remap = false)
    protected abstract void playSound(Player player, SoundEvent soundEvent);


    @Mixin(PortableDrillItem.class)
    private static class ClientSideMixin implements IPortableDrillProxy{
        public boolean dead$isEnchantable(){
            return Minecraft.getInstance().player != null && CreateSaModVariables.MapVariables.get(Minecraft.getInstance().player.level()).enableDiggingEnchant;
        }

        public boolean dead$isClientCtrlDown(){
            return Screen.hasControlDown();
        }
    }

}
