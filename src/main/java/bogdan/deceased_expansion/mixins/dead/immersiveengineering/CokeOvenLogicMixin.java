package bogdan.deceased_expansion.mixins.dead.immersiveengineering;

import blusunrize.immersiveengineering.api.crafting.CokeOvenRecipe;
import blusunrize.immersiveengineering.api.multiblocks.blocks.env.IMultiblockContext;
import blusunrize.immersiveengineering.common.blocks.multiblocks.logic.CokeOvenLogic;
import bogdan.deceased_expansion.DeceasedMain;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// 1.21 backport of BluSunrize's commit: (8a2daff)
// - Change the Coke Oven to process recipes in batches

@Mixin(value = CokeOvenLogic.class, remap = false)
public abstract class CokeOvenLogicMixin {

    @Redirect(
            method = "tickServer",
            at = @At(
                    value = "INVOKE",
                    target = "Lblusunrize/immersiveengineering/common/blocks/multiblocks/logic/CokeOvenLogic;getRecipe(Lblusunrize/immersiveengineering/api/multiblocks/blocks/env/IMultiblockContext;)Lblusunrize/immersiveengineering/api/crafting/CokeOvenRecipe;",
                    ordinal = 1
            )
    )
    private CokeOvenRecipe dead$cacheRecipe(CokeOvenLogic instance, IMultiblockContext<CokeOvenLogic.State> context){
        return (this.dead$cachedRecipe = getRecipe(context));
    }

    @Unique private CokeOvenRecipe dead$cachedRecipe;


    @Inject(
            method = "tickServer",
            at = @At(
                    value = "INVOKE",
                    target = "Lblusunrize/immersiveengineering/common/util/inventory/SlotwiseItemHandler;getStackInSlot(I)Lnet/minecraft/world/item/ItemStack;",
                    ordinal = 1,
                    shift = At.Shift.AFTER
            )
    )
    private void dead$backportBulkProcessing(IMultiblockContext<CokeOvenLogic.State> context, CallbackInfo ci){
        // get available space
        CokeOvenLogic.State state = context.getState();
        final ItemStack currentOutputStack = state.getInventory().getStackInSlot(OUTPUT_SLOT);
        int itemSpace = 64 - currentOutputStack.getCount();
        int fluidSpace = state.getTank().getSpace();
        int spaceLimit = Math.min(
                itemSpace / dead$cachedRecipe.output.get().getCount(),
                fluidSpace / dead$cachedRecipe.creosoteOutput
        );

        // determined amount processed in batch
        final ItemStack inputStack = state.getInventory().getStackInSlot(INPUT_SLOT);
        dead$cachedProcessedCount = Math.min(
                spaceLimit,
                Math.min(inputStack.getCount(), dead$cachedRecipe.input.getCount())
        );
        state.getInventory().getStackInSlot(INPUT_SLOT).grow(-dead$cachedProcessedCount);
    }

    @Unique private int dead$cachedProcessedCount;

    @ModifyArg(
            method = "tickServer",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/item/ItemStack;grow(I)V",
                    remap = true,
                    ordinal = 1
            ),
            index = 0
    )
    private int dead$modifyRecipeOutput(int original){
        return original * dead$cachedProcessedCount;
    }

    @ModifyArg(
            method = "tickServer",
            at = @At(
                    value = "INVOKE",
                    target = "Lblusunrize/immersiveengineering/common/util/inventory/SlotwiseItemHandler;setStackInSlot(ILnet/minecraft/world/item/ItemStack;)V"
            ),
            index = 1
    )
    private @NotNull ItemStack dead$modifyRecipeOutput(@NotNull ItemStack stack){
        stack = stack.copyWithCount(stack.getCount() * dead$cachedProcessedCount);
        return stack;
    }

    @Shadow public abstract CokeOvenRecipe getRecipe(IMultiblockContext<CokeOvenLogic.State> context);
    @Final @Shadow public static int INPUT_SLOT, OUTPUT_SLOT;

    @Redirect(
            method = "tickServer",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/item/ItemStack;grow(I)V",
                    remap = true,
                    ordinal = 0
            )
    )
    private void dead$removeShrink(ItemStack instance, int pIncrement){
        if(!dead$removedShrink){
            DeceasedMain.LOGGER.debug("Removed the first instance of item stack shrinking in CokeOvenLogic tickServer method");
            dead$removedShrink = true;
        }
    }

    @Unique private static boolean dead$removedShrink = false;

    @ModifyArg(
            method = "tickServer",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraftforge/fluids/FluidStack;<init>(Lnet/minecraft/world/level/material/Fluid;I)V"
            ),
            index = 1

    )
    private int dead$modifyCreosoteOutput(int original){
        return original * dead$cachedProcessedCount;
    }
}
