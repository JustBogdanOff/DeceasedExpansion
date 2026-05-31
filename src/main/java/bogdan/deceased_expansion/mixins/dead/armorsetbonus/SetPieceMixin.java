package bogdan.deceased_expansion.mixins.dead.armorsetbonus;

import bogdan.deceased_expansion.DeceasedMain;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.tacz.guns.api.TimelessAPI;
import com.tacz.guns.client.resource.index.ClientGunIndex;
import net.minecraft.nbt.TagParser;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import uk.co.dotcode.asb.ComponentManager;
import uk.co.dotcode.asb.config.SetPiece;
import uk.co.dotcode.asb.config.TagData;

import java.util.ArrayList;

@Mixin(value = SetPiece.class, remap = false)
abstract class SetPieceMixin {
    @Shadow public TagData tagData;

    @WrapOperation(
            method = "toolTipText",
            at = @At(
                    value = "INVOKE",
                    target = "Ljava/util/ArrayList;add(Ljava/lang/Object;)Z"
            )
    )
    <E> boolean dead$nameGuns(ArrayList<String> instance, E unsureKey, Operation<Boolean> original, Player player, int armorSlot, boolean nextStage){
        if((armorSlot == -1 || armorSlot == -2) && unsureKey instanceof String itemKey){
            if("tacz:modern_kinetic_gun".equals(itemKey)){
                var anyAdded = false;
                for(String snbt : tagData.tags){
                    try{
                        var tag = TagParser.parseTag(snbt);
                        if(tag.contains("GunId")){
                            var gunId = tag.getString("GunId");

                            if(gunId.indexOf(':') == -1){
                                DeceasedMain.LOGGER.warn("Armor set gun ID '{}' bonus missing ':'", gunId);
                                continue;
                            }

                            original.call(instance, "tacz:modern_kinetic_gun:%s".formatted(tag.getString("GunId")));
                            anyAdded = true;
                        }
                    } catch (CommandSyntaxException e){
                        DeceasedMain.LOGGER.warn("Error parsing SNBT for an armor set gun bonus: {}", e.getMessage());
                        e.fillInStackTrace();
                    }
                }

                if(!instance.isEmpty()){
                    return anyAdded;
                } else{
                    DeceasedMain.LOGGER.warn("Armor set piece for slot {} is missing gun IDs!", armorSlot);
                }
            }
        }

        return original.call(instance, unsureKey);
    }

    @Inject(
            method = "toolTipText",
            at = @At(
                    value = "NEW",
                    target = "(Lnet/minecraft/world/level/ItemLike;)Lnet/minecraft/world/item/ItemStack;",
                    remap = true,
                    ordinal = 4
            ),
            cancellable = true
    )
    void dead$accountForGuns(Player player, int armorSlot, boolean nextStage, CallbackInfoReturnable<MutableComponent> cir, @Local(name = "currentString") String currentString, @Local(name = "extraText") MutableComponent extraText){
        if(currentString.startsWith("tacz:modern_kinetic_gun:")){
            var split = currentString.split(":", 4);

            var nameId = TimelessAPI.getClientGunIndex(ResourceLocation.fromNamespaceAndPath(split[2], split[3])).map(ClientGunIndex::getName).orElse("deceased_expansion.gun.error");
            cir.setReturnValue(extraText != null ? ComponentManager.setGray(ComponentManager.mergeComponents(ComponentManager.dash, ComponentManager.createComponent(nameId, true), extraText)) : ComponentManager.setGray(ComponentManager.mergeComponents(ComponentManager.dash, ComponentManager.createComponent(nameId, true))));
        }
    }

    @Inject(
            method = "toolTipText",
            at = @At(
                    value = "INVOKE",
                    target = "Luk/co/dotcode/asb/ModUtils;getRegistryNameItem(Lnet/minecraft/world/item/Item;)Lnet/minecraft/resources/ResourceLocation;",
                    ordinal = 0
            ),
            cancellable = true
    )
    void dead$mainHandGunCheck(Player player, int armorSlot, boolean nextStage, CallbackInfoReturnable<MutableComponent> cir, @Local(name = "s") String s, @Local(name = "extraText") MutableComponent extraText){
        if(s.startsWith("tacz:modern_kinetic_gun:")) {
            var split = s.split(":", 4);

            var itemTag = player.getMainHandItem().getOrCreateTag();
            if(itemTag.contains("GunId") && itemTag.getString("GunId").equals("%s:%s".formatted(split[2], split[3]))){
                cir.setReturnValue(ComponentManager.setGreen(ComponentManager.mergeComponents(ComponentManager.dash, ComponentManager.createComponent(TimelessAPI.getClientGunIndex(ResourceLocation.fromNamespaceAndPath(split[2], split[3])).map(ClientGunIndex::getName).orElse("deceased_expansion.gun.error"), true), extraText)));
            }
        }
    }

    @Inject(
            method = "toolTipText",
            at = @At(
                    value = "INVOKE",
                    target = "Luk/co/dotcode/asb/ModUtils;getRegistryNameItem(Lnet/minecraft/world/item/Item;)Lnet/minecraft/resources/ResourceLocation;",
                    ordinal = 1
            ),
            cancellable = true
    )
    void dead$offHandGunCheck(Player player, int armorSlot, boolean nextStage, CallbackInfoReturnable<MutableComponent> cir, @Local(name = "s") String s, @Local(name = "extraText") MutableComponent extraText){
        if(s.startsWith("tacz:modern_kinetic_gun:")) {
            var split = s.split(":", 4);

            var itemTag = player.getOffhandItem().getOrCreateTag();
            if(itemTag.contains("GunId") && itemTag.getString("GunId").equals("%s:%s".formatted(split[2], split[3]))){
                cir.setReturnValue(ComponentManager.setGreen(ComponentManager.mergeComponents(ComponentManager.dash, ComponentManager.createComponent(TimelessAPI.getClientGunIndex(ResourceLocation.fromNamespaceAndPath(split[2], split[3])).map(ClientGunIndex::getName).orElse("deceased_expansion.gun.error"), true), extraText)));
            }
        }
    }
}
