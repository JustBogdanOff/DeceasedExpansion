package bogdan.deceased_expansion.mixins.dead.tacz.client;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.platform.InputConstants;
import com.tacz.guns.api.TimelessAPI;
import com.tacz.guns.api.item.IAttachment;
import com.tacz.guns.api.item.IGun;
import com.tacz.guns.api.item.attachment.AttachmentType;
import com.tacz.guns.api.item.builder.AttachmentItemBuilder;
import com.tacz.guns.api.modifier.IAttachmentModifier;
import com.tacz.guns.api.modifier.JsonProperty;
import com.tacz.guns.client.tooltip.ClientAttachmentItemTooltip;
import com.tacz.guns.resource.modifier.AttachmentCacheProperty;
import com.tacz.guns.resource.modifier.AttachmentPropertyManager;
import com.tacz.guns.resource.pojo.data.attachment.AttachmentData;
import com.tacz.guns.util.AllowAttachmentTagMatcher;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.At;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Mixin(value = ClientAttachmentItemTooltip.class, remap = false)
public abstract class ClientAttachmentItemTooltipMixin {
    @WrapOperation(
            method = "lambda$addText$6",
            at = @At(
                    value = "INVOKE",
                    target = "Ljava/util/Map;forEach(Ljava/util/function/BiConsumer;)V"
            )
    )
    private void dead$wrapForEach(
            Map<String, JsonProperty<?>> instance,
            BiConsumer<? extends String, ? extends JsonProperty<?>> consumer,
            Operation<Void> original,
            AttachmentType type,
            @Local(name = "data") AttachmentData data
    ){
        LocalPlayer player = Minecraft.getInstance().player;
        if (player == null){
            original.call(instance, consumer);
            return;
        }

        ItemStack gunItem = player.getMainHandItem().copy();
        var iGun = IGun.getIGunOrNull(gunItem);
        if (iGun == null) {
            original.call(instance, consumer);
            return;
        }
        ResourceLocation gunId = iGun.getGunId(gunItem);

        boolean allowAttachment = AllowAttachmentTagMatcher.match(gunId, this.attachmentId);
        if (!allowAttachment) {
            original.call(instance, consumer);
            return;
        }

        ItemStack attachmentItem = AttachmentItemBuilder.create().setId(this.attachmentId).build();
        var iAttachment = IAttachment.getIAttachmentOrNull(attachmentItem);
        if (iAttachment == null) {
            original.call(instance, consumer);
            return;
        }

        if(type == AttachmentType.EXTENDED_MAG){
            int attachmentMagLevel = data.getExtendedMagLevel();
            TimelessAPI.getCommonGunIndex(gunId).ifPresent(gunIndex -> {
                var gunData = gunIndex.getGunData();

                int[] extendedMagData = gunData.getExtendedMagAmmoAmount();
                if(extendedMagData != null && attachmentMagLevel > 0){
                    int extendedAmmo = extendedMagData[attachmentMagLevel - 1];
                    if(extendedAmmo > 0){
                        var optionalIndex = TimelessAPI.getCommonAttachmentIndex(iGun.getAttachmentId(gunItem, type));
                        boolean compare = InputConstants.isKeyDown(Minecraft.getInstance().getWindow().getWindow(), GLFW.GLFW_KEY_LEFT_ALT) && optionalIndex.isPresent();

                        int ammo = gunData.getAmmoAmount();

                        if(compare){
                            int currAttachmentMagLevel = optionalIndex.get().getData().getExtendedMagLevel();
                            if(attachmentMagLevel == currAttachmentMagLevel)
                                return;

                            ammo = extendedMagData[currAttachmentMagLevel - 1];
                        }
                        double offset = extendedAmmo - ammo;
                        var sign = (offset > 0 ? "+" : "");

                        var string = "Ammo " + sign + ((int) offset) + " (" + sign + ((int) Math.ceil((offset / ammo) * 100)) + "%)";
                        components.add(Component.literal(string).withStyle(offset > 0 ? ChatFormatting.GREEN : ChatFormatting.RED));


                        if(gunData.getScript() != null && gunData.getScript().toString().equals("tacz:xmag_reload_logic")){
                            double gunReload = gunData.getReloadData().getCooldown().getTacticalTime();
                            Double attachReload = (Double) gunData.getScriptParam().get("reload_xmag_" + attachmentMagLevel + "_cooldown");

                            if(compare){
                                // Already ensured the extended mag levels differ between the equipped and hovered-over attachment
                                int currAttachmentMagLevel = optionalIndex.get().getData().getExtendedMagLevel();

                                gunReload = (double) gunData.getScriptParam().get("reload_xmag_" + currAttachmentMagLevel + "_cooldown");
                            }

                            offset = attachReload - gunReload;
                            sign = (offset > 0 ? "+" : "");

                            string = "Reload " + sign + (Math.round(offset * 100) / 100d) + "s (" + sign +  Math.ceil((offset / gunReload) * 100) + "%)";
                            components.add(Component.literal(string).withStyle(Style.EMPTY.withColor(offset > 0 ? ChatFormatting.RED : ChatFormatting.GREEN)));
                        }

                        // todo figure out draw/holster speeds, weight maybe?
                    }
                }
            });
        }

        HashMap<String, String> attr = new HashMap<>();
        HashMap<String, Double> originAttr = new HashMap<>(),
                newAttr = new HashMap<>(),
                defaultAttr = new HashMap<>();

        TimelessAPI.getCommonGunIndex(gunId).ifPresent(i -> {
            // Get gun data
            var gunData = i.getGunData();

            // get attachment of type from gun
            ItemStack currentAttachmentItem = iGun.getAttachment(gunItem, type);
            // if any exists, remove
            if (!currentAttachmentItem.isEmpty()) iGun.unloadAttachment(gunItem, type);

            AttachmentCacheProperty cacheProperty = new AttachmentCacheProperty();
            // create cache and evaluate gun modifier values with the removed attachment
            cacheProperty.eval(gunItem, gunData);

            // create base about attachment-modified modifiers of the gun
            AttachmentPropertyManager.getModifiers().forEach((key, Modifier) ->
                    Modifier.getPropertyDiagramsData(gunItem, gunData, cacheProperty).forEach(diagramsData ->
                            originAttr.putAll(dead$handleData(diagramsData))
                    )
            );

            // install the hovered attachment
            iGun.installAttachment(gunItem, attachmentItem);
            // and evaluate again
            cacheProperty.eval(gunItem, gunData);

            // again retrieve diagram data, putting modified with-attachment data into newAttr
            // and putting the gun defaults into the default
            AttachmentPropertyManager.getModifiers().forEach((key, Modifier) ->
                    Modifier.getPropertyDiagramsData(gunItem, gunData, cacheProperty).forEach(diagramsData -> {
                        defaultAttr.put(diagramsData.titleKey().split("\\.")[4], dead$extractValue(diagramsData.defaultString()));
                        newAttr.putAll(dead$handleData(diagramsData));
                    })
            );
        });


        newAttr.forEach((titleKey, newVal) -> {
            if (originAttr.containsKey(titleKey)) {
                if(newVal == 0){
                    attr.put(titleKey, "");
                    return;
                }
                double defaultValue = defaultAttr.get(titleKey);
                /*if(InputConstants.isKeyDown(Minecraft.getInstance().getWindow().getWindow(), GLFW.GLFW_KEY_LEFT_ALT)){
                    newVal = data.getModifier().
                }*/
                double offset = newVal - originAttr.get(titleKey);
                if(offset == 0){
                    attr.put(titleKey, "");
                    return;
                }
                String remark = "";
                if (offset > 0) remark += "+";
                var rounded = Math.round(offset * 100) / 100d;
                remark += (rounded == Math.floor(rounded) ? String.valueOf((int) rounded) : rounded);

                switch (titleKey){
                    case("weight"):{
                        remark += "kg";
                        break;
                    }
                    case("ads"):{
                        remark += "s";
                        break;
                    }
                    case("aim_inaccuracy"):
                    case("armor_ignore"):{
                        remark += "%";
                        break;
                    }
                    case("rpm"):{
                        remark += "rpm";
                        break;
                    }
                    case("effective_range"):{
                        remark += "m";
                        break;
                    }
                }

                if(titleKey.contains("ammo_speed"))
                    remark += "m/s";

                if(titleKey.contains("time"))
                    remark += "s";

                var perc = Math.ceil((offset / defaultValue) * 100);
                remark += " (" + (defaultValue == 0 ? "0" : ((offset > 0 ? "+" : "") + (perc == Math.floor(perc) ? String.valueOf((int) perc) : perc))) + "%)";
                attr.put(titleKey, remark);
            }
        });

        instance.forEach((name, property) -> property.getComponents().forEach(component -> {
                String translationKey = dead$getTranslationKey(component);
                if (translationKey == null) return;

                String titleKey = translationKey.split("\\.")[3];
                if (titleKey.equals("inaccuracy")) titleKey = "hipfire_inaccuracy";
                String title = titleKey.equals("hipfire_inaccuracy") ? Component.translatable("gui.tacz.gun_refit.property_diagrams.hipfire_inaccuracy").getString() : component.getString().replace("+ ", "").replace("- ", "");
                String remark = component.getString().split(" ")[0];
                if (attr.containsKey(titleKey))
                    remark = attr.get(titleKey);

                if(remark.isEmpty()) return;

                components.add(Component.literal(title + " " + remark).withStyle(Style.EMPTY.withColor(component.getStyle().getColor())));
        }));
    }

    @Shadow @Final private List<Component> components;
    @Shadow @Final private ResourceLocation attachmentId;

    @Unique
    private HashMap<String, Double> dead$handleData(IAttachmentModifier.DiagramsData diagramsData) {
        String titleKey = diagramsData.titleKey();

        String text = diagramsData.negativeString();
        String positivelyString = diagramsData.positivelyString();
        if (!positivelyString.split(" ")[1].contains("+-"))
            text = positivelyString;

        HashMap<String, Double> result = new HashMap<>();
        result.put(titleKey.split("\\.")[4], dead$extractValue(text));
        return result;
    }

    @Unique
    private double dead$extractValue(String text) {
        String pattern = "[-+]?\\d+(?:\\.\\d+)?";
        Matcher matcher = Pattern.compile(pattern).matcher(text);
        double val = 0;
        while (matcher.find()) {
            val = Double.parseDouble(matcher.group());
        }

        return val;
    }

    @Unique
    private static String dead$getTranslationKey(Component component) {
        if (component.getContents() instanceof TranslatableContents translatable)
            return translatable.getKey();

        return null;
    }
}
