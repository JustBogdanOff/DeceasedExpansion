package bogdan.deceased_expansion.mixins.dead.minecraft.client;

import net.minecraft.client.renderer.block.model.ItemTransforms;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.obfuscate.DontObfuscate;
import org.spongepowered.asm.mixin.Intrinsic;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(BakedModel.class)
interface BakedModelMixin {
    @Intrinsic
    @DontObfuscate
    default ItemTransforms soft$getTransforms(){
        return ItemTransforms.NO_TRANSFORMS;
    }
}
