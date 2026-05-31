package bogdan.deceased_expansion.access;

import bogdan.deceased_expansion.DeceasedMain;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.ContainerOpenersCounter;
import net.minecraft.world.level.block.entity.RandomizableContainerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import noobanidus.mods.lootr.api.LootrAPI;
import noobanidus.mods.lootr.api.blockentity.ILootBlockEntity;
import noobanidus.mods.lootr.config.ConfigManager;
import noobanidus.mods.lootr.util.ChestUtil;

public interface ILootrBE extends ILootBlockEntity {
    default RandomizableContainerBlockEntity self(){
        return (RandomizableContainerBlockEntity) this;
    }
    ContainerOpenersCounter dead$getCounter();

    default void unpackLootTable(Player player, Container inventory, ResourceLocation overrideTable, long seed) {
        var level = self().getLevel();
        var lootrLootTable = getTable();
        if (level != null && lootrLootTable != null && level.getServer() != null) {
            overrideTable = overrideTable != null ? overrideTable : lootrLootTable;

            var lootTable = level.getServer().getLootData().getLootTable(overrideTable);
            if (lootTable == LootTable.EMPTY) {
                DeceasedMain.LOGGER.error(
                        "Unable to fill loot chest in {} at {} as the loot table '{}' couldn't be resolved! Please search the loot table in `latest.log` to see if there are errors in loading.",
                        level.dimension().location(), self().getBlockPos(), (overrideTable)
                );
                if (ConfigManager.REPORT_UNRESOLVED_TABLES.get()) {
                    player.displayClientMessage(ChestUtil.getInvalidTable(overrideTable), false);
                }
            }

            if (player instanceof ServerPlayer serverPlayer) {
                CriteriaTriggers.GENERATE_LOOT.trigger(serverPlayer, overrideTable);
            }

            LootParams.Builder builder = (new LootParams.Builder((ServerLevel) level)).withParameter(LootContextParams.ORIGIN, Vec3.atCenterOf(self().getBlockPos()));
            if (player != null) {
                builder.withLuck(player.getLuck()).withParameter(LootContextParams.THIS_ENTITY, player);
            }

            lootTable.fill(inventory, builder.create(LootContextParamSets.CHEST), LootrAPI.getLootSeed(seed == Long.MIN_VALUE ? getSeed() : seed));
        }
    }

    static InteractionResult handleConverted(Block block, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult){
        if(level.getBlockEntity(pos) instanceof ILootrBE be){
            if(be.getTable() == null){
                player.openMenu(be.self());
            } else {
                if (player.isShiftKeyDown()) {
                    ChestUtil.handleLootSneak(block, level, pos, player);
                } else {
                    ChestUtil.handleLootChest(block, level, pos, player);
                }
            }
        }

        return InteractionResult.sidedSuccess(level.isClientSide);
    }
}
