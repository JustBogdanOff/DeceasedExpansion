package bogdan.deceased_expansion.mixins.dead.minecraft;

import bogdan.deceased_expansion.DeceasedRegistry;
import bogdan.deceased_expansion.mixins.DeceasedEarlyConfig;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.Util;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootTable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LootTable.class)
abstract class LootTableMixin {
    @Inject(
            method = "shuffleAndSplitItems",
            at = @At("HEAD"),
            cancellable = true
    )
    private void dead$cancelSplit(ObjectArrayList<ItemStack> pStacks, int pEmptySlotsCount, RandomSource pRandom, CallbackInfo ci){
        if(DeceasedEarlyConfig.NO_SPLIT){
            Util.shuffle(pStacks, pRandom);
            if(DeceasedEarlyConfig.MERGE){
                dead$merge(pStacks);
            }

            dead$pity(pStacks);
            ci.cancel();
        }
    }

    @Inject(
            method = "shuffleAndSplitItems",
            at = @At("TAIL")
    )
    private void dead$merge(ObjectArrayList<ItemStack> pStacks, int pEmptySlotsCount, RandomSource pRandom, CallbackInfo ci){
        if(DeceasedEarlyConfig.MERGE){
            dead$merge(pStacks);
        }

        dead$pity(pStacks);
    }

    @Unique void dead$pity(ObjectArrayList<ItemStack> stacks){
        if(stacks.isEmpty()){
            stacks.add(DeceasedRegistry.PITY_SLIP.get().getDefaultInstance());
        }
        else {
            var found = false;

            for(var item : stacks){
                if(!item.isEmpty()){
                    found = true;
                    break;
                }
            }

            if(!found) stacks.add(DeceasedRegistry.PITY_SLIP.get().getDefaultInstance());
        }
    }

    @Unique void dead$merge(ObjectArrayList<ItemStack> stacks){
        for(int index = 0; index < stacks.size(); ++index) {
            ItemStack merged = stacks.get(index);
            if (!merged.isEmpty()){
                for (int i = 0; i < stacks.size(); ++i) {
                    if (i != index) {
                        ItemStack stackAt = stacks.get(i);
                        if (!stackAt.isEmpty() && stackAt.getCount() < stackAt.getMaxStackSize() && ItemStack.isSameItem(merged, stackAt) && ItemStack.isSameItemSameTags(merged, stackAt)) {
                            int setSize = stackAt.getCount() + merged.getCount();
                            int carryover = Math.max(0, setSize - stackAt.getMaxStackSize());
                            stackAt.setCount(carryover);
                            merged.setCount(setSize - carryover);
                        }
                    }
                }
            }

            stacks.set(index, merged);
        }

        stacks.removeIf((stack) -> stack.isEmpty() || stack.getCount() == 0);
    }
}
