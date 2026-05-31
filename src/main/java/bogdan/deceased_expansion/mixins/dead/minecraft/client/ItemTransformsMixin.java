package bogdan.deceased_expansion.mixins.dead.minecraft.client;

import net.minecraft.client.renderer.block.model.ItemTransform;
import net.minecraft.client.renderer.block.model.ItemTransforms;
import net.minecraft.obfuscate.DontObfuscate;
import net.minecraft.world.item.ItemDisplayContext;
import org.spongepowered.asm.mixin.Intrinsic;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(ItemTransforms.class)
abstract class ItemTransformsMixin {
    @Intrinsic
    @DontObfuscate
    public ItemTransform soft$getTransform(ItemDisplayContext pDisplayContext){
        return shadow$getTransform(pDisplayContext);
    }

    @Shadow public abstract ItemTransform shadow$getTransform(ItemDisplayContext pDisplayContext);
}
