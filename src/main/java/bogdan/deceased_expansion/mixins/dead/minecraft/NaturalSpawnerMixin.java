package bogdan.deceased_expansion.mixins.dead.minecraft;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BiomeTags;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.util.random.WeightedRandomList;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.NaturalSpawner;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.MobSpawnSettings;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraftforge.event.ForgeEventFactory;
import org.spongepowered.asm.mixin.*;

import java.util.Optional;

@Mixin(value = NaturalSpawner.class, priority = 500)
abstract class NaturalSpawnerMixin {
    /**
     * @author Bogdan_Off
     * @reason Natural mob spawning optimizations
     */
    @Overwrite
    public static void spawnCategoryForPosition(MobCategory pCategory, ServerLevel pLevel, ChunkAccess pChunk, BlockPos pPos, NaturalSpawner.SpawnPredicate pFilter, NaturalSpawner.AfterSpawnCallback pCallback) {
        StructureManager structuremanager = pLevel.structureManager();
        ChunkGenerator chunkgenerator = pLevel.getChunkSource().getGenerator();
        int spawnX = pPos.getX();
        int spawnY = pPos.getY();
        int spawnZ = pPos.getZ();

        BlockPos.MutableBlockPos blockpos$mutableblockpos = new BlockPos.MutableBlockPos();
        blockpos$mutableblockpos.set(spawnX, spawnY, spawnZ);

        int currentMobCount = 0;

        Holder<Biome> holder = pLevel.getBiome(pPos);
        Optional<MobSpawnSettings.SpawnerData> optional = dead$getRandomSpawnMobAt(pLevel, structuremanager, chunkgenerator, pCategory, pLevel.random, blockpos$mutableblockpos, holder);
        if (optional.isEmpty()) {
            return;
        }

        MobSpawnSettings.SpawnerData mobspawnsettings$spawnerdata = optional.get();

        for(int i = 0; i < 3; ++i) {
            SpawnGroupData spawngroupdata = null;
            int randomMaxAttempt = Mth.ceil(pLevel.random.nextFloat() * 4.0F);
            int groupSize = 0;

            for(int j = 0; j < randomMaxAttempt; ++j) {
                spawnX += pLevel.random.nextInt(6) - pLevel.random.nextInt(6);
                spawnZ += pLevel.random.nextInt(6) - pLevel.random.nextInt(6);
                blockpos$mutableblockpos.set(spawnX, spawnY, spawnZ);
                double spawnXCenter = spawnX + 0.5;
                double spawnZCenter = spawnZ + 0.5;
                Player player = pLevel.getNearestPlayer(spawnXCenter, spawnY, spawnZCenter, -1.0D, false);
                if (player == null) continue;

                double distance = player.distanceToSqr(spawnX, spawnY, spawnZ);
                if(!isRightDistanceToPlayerAndSpawnPoint(pLevel, pChunk, blockpos$mutableblockpos, distance)) {
                    continue;
                }
                if (dead$isValidSpawnPostitionForType(pLevel, pCategory, structuremanager, chunkgenerator, mobspawnsettings$spawnerdata, blockpos$mutableblockpos, distance, holder) && pFilter.test(mobspawnsettings$spawnerdata.type, blockpos$mutableblockpos, pChunk)) {
                    Mob mob = getMobForSpawn(pLevel, mobspawnsettings$spawnerdata.type);
                    if (mob == null) {
                        return;
                    }

                    // Position for type is valid, however check for whether the size/airpocket is allowed so they don't stuck in wall or smth.
                    mob.moveTo(spawnXCenter, spawnY, spawnZCenter, pLevel.random.nextFloat() * 360.0F, 0.0F);
                    if (isValidPositionForMob(pLevel, mob, distance)) {
                        spawngroupdata = ForgeEventFactory.onFinalizeSpawn(mob, pLevel, pLevel.getCurrentDifficultyAt(mob.blockPosition()), MobSpawnType.NATURAL, spawngroupdata, null);
                        ++currentMobCount;
                        ++groupSize;
                        pLevel.addFreshEntityWithPassengers(mob);
                        pCallback.run(mob, pChunk);
                        if (currentMobCount >= net.minecraftforge.event.ForgeEventFactory.getMaxSpawnPackSize(mob)) {
                            return;
                        }

                        if (mob.isMaxGroupSizeReached(groupSize)) {
                            break;
                        }
                    }
                }
            }
        }
    }

    @Unique
    private static boolean dead$isValidSpawnPostitionForType(ServerLevel pLevel, MobCategory pCategory, StructureManager pStructureManager, ChunkGenerator pGenerator, MobSpawnSettings.SpawnerData pData, BlockPos.MutableBlockPos pPos, double pDistance, Holder<Biome> holder) {
        EntityType<?> entitytype = pData.type;
        if (entitytype.getCategory() == MobCategory.MISC) {
            return false;
        } else if (!entitytype.canSpawnFarFromPlayer() && pDistance > (double)(entitytype.getCategory().getDespawnDistance() * entitytype.getCategory().getDespawnDistance())) {
            return false;
        } else if (entitytype.canSummon() && dead$mobsAt(pLevel, pStructureManager, pGenerator, pCategory, pPos, holder).unwrap().contains(pData)) {
            SpawnPlacements.Type spawnplacements$type = SpawnPlacements.getPlacementType(entitytype);
            if (!isSpawnPositionOk(spawnplacements$type, pLevel, pPos, entitytype)) {
                return false;
            } else if (!SpawnPlacements.checkSpawnRules(entitytype, pLevel, MobSpawnType.NATURAL, pPos, pLevel.random)) {
                return false;
            } else {
                return pLevel.noCollision(entitytype.getAABB((double)pPos.getX() + 0.5D, pPos.getY(), (double)pPos.getZ() + 0.5D));
            }
        } else {
            return false;
        }
    }

    @Shadow
    private static boolean isRightDistanceToPlayerAndSpawnPoint(ServerLevel pLevel, ChunkAccess pChunk, BlockPos.MutableBlockPos pPos, double pDistance) {
        return false;
    }

    @Shadow
    private static Mob getMobForSpawn(ServerLevel pLevel, EntityType<?> pEntityType){
        return null;
    }

    @Shadow
    private static boolean isValidPositionForMob(ServerLevel pLevel, Mob pMob, double pDistance){
        return false;
    }

    @Shadow
    public static boolean isSpawnPositionOk(SpawnPlacements.Type pPlaceType, LevelReader pLevel, BlockPos pPos, EntityType<?> pEntityType) {
        return false;
    }

    @Unique
    private static WeightedRandomList<MobSpawnSettings.SpawnerData> dead$mobsAt(ServerLevel pLevel, StructureManager pStructureManager, ChunkGenerator pGenerator, MobCategory pCategory, BlockPos pPos, Holder<Biome> holder) {
        // Forge: Add in potential spawns, and replace hardcoded nether fortress mob list
        return net.minecraftforge.event.ForgeEventFactory.getPotentialSpawns(pLevel, pCategory, pPos, pGenerator.getMobsAt(holder, pStructureManager, pCategory, pPos));
    }

    @Unique
    private static Optional<MobSpawnSettings.SpawnerData> dead$getRandomSpawnMobAt(ServerLevel pLevel, StructureManager pStructureManager, ChunkGenerator pGenerator, MobCategory pCategory, RandomSource pRandom, BlockPos pPos, Holder<Biome> holder){
        return pCategory == MobCategory.WATER_AMBIENT && holder.is(BiomeTags.REDUCED_WATER_AMBIENT_SPAWNS) && pRandom.nextFloat() < 0.98F ? Optional.empty() : dead$mobsAt(pLevel, pStructureManager, pGenerator, pCategory, pPos, holder).getRandom(pRandom);
    }
}
