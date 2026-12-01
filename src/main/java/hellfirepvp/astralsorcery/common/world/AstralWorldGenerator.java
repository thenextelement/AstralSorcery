/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2017
 *
 * This project is licensed under GNU GENERAL PUBLIC LICENSE Version 3.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.world;

import java.util.LinkedList;
import java.util.List;
import java.util.Random;

import net.minecraft.world.ChunkCoordIntPair;
import net.minecraft.world.World;
import net.minecraft.world.WorldType;
import net.minecraft.world.chunk.IChunkProvider;

import cpw.mods.fml.common.IWorldGenerator;
import hellfirepvp.astralsorcery.common.data.config.Config;
import hellfirepvp.astralsorcery.common.world.attributes.GenAttributeAquamarine;
import hellfirepvp.astralsorcery.common.world.attributes.GenAttributeGlowstoneFlower;
import hellfirepvp.astralsorcery.common.world.attributes.GenAttributeMarble;
import hellfirepvp.astralsorcery.common.world.attributes.GenAttributeRockCrystals;
import hellfirepvp.astralsorcery.common.world.retrogen.ChunkVersionController;
import hellfirepvp.astralsorcery.common.world.structure.StructureAncientShrine;
import hellfirepvp.astralsorcery.common.world.structure.StructureDesertShrine;
import hellfirepvp.astralsorcery.common.world.structure.StructureSmallShrine;
import hellfirepvp.astralsorcery.common.world.structure.WorldGenAttributeStructure;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: AstralWorldGenerator
 * Created by HellFirePvP
 * Date: 07.05.2016 / 19:21
 */
public class AstralWorldGenerator implements IWorldGenerator {

    public static final int CURRENT_WORLD_GENERATOR_VERSION = 1;

    private List<WorldGenAttributeCommon> structures = new LinkedList<>();
    private List<WorldGenAttribute> decorators = new LinkedList<>();

    private List<WorldGenAttribute> worldGenAttributes = new LinkedList<>();

    public void pushConfigEntries() {
        structures.add(new StructureAncientShrine());
        structures.add(new StructureDesertShrine());
        structures.add(new StructureSmallShrine());

        decorators.add(new GenAttributeGlowstoneFlower());
    }

    public AstralWorldGenerator setupAttributes() {
        if (Config.spawnRockCrystalOres) {
            decorators.add(new GenAttributeRockCrystals());
        }
        if (Config.marbleAmount > 0) {
            decorators.add(new GenAttributeMarble());
        }
        // aquamarine is placed by LateAquamarine, after every other generator (see there)

        worldGenAttributes.addAll(decorators);
        worldGenAttributes.addAll(structures);
        return this;
    }

    public void handleRetroGen(World world, ChunkCoordIntPair pos, Integer lastKnownChunkVersion) {
        ChunkVersionController.instance.setGenerationVersion(pos, CURRENT_WORLD_GENERATOR_VERSION);

        generateWithLastKnownVersion(pos.chunkXPos, pos.chunkZPos, world, lastKnownChunkVersion);
    }

    @Override
    public void generate(Random random, int chunkX, int chunkZ, World world, IChunkProvider chunkGenerator,
        IChunkProvider chunkProvider) {
        if (world.getWorldInfo()
            .getTerrainType()
            .equals(WorldType.FLAT)) return;

        ChunkVersionController.instance
            .setGenerationVersion(new ChunkCoordIntPair(chunkX, chunkZ), CURRENT_WORLD_GENERATOR_VERSION);
        generateWithLastKnownVersion(chunkX, chunkZ, world, -1);

        /*
         * for (int xx = 0; xx < 16; xx++) {
         * for (int zz = 0; zz < 16; zz++) {
         * BlockPos pos = new BlockPos((chunkX * 16) + xx, 0, (chunkZ * 16) + zz);
         * float distr = SkyNoiseCalculator.getSkyNoiseDistribution(world, pos);
         * int y = (int) (35 + distr * 40);
         * world.setBlockState(new BlockPos(pos.getX(), y, pos.getZ()), Blocks.GLASS.getDefaultState(), 2);
         * }
         * }
         */
    }

    private void generateWithLastKnownVersion(int chunkX, int chunkZ, World world, int lastKnownChunkVersion) {
        long worldSeed = world.getSeed();
        Random rand = new Random(worldSeed);
        long xSeed = rand.nextLong() >> 2 + 1L;
        long zSeed = rand.nextLong() >> 2 + 1L;
        long chunkSeed = (xSeed * chunkX + zSeed * chunkZ) ^ worldSeed;

        // every attribute gets the same chunk seed, so structures that pass in one chunk all pick the same spot: once
        // one has been placed, the others are skipped (they used to be kept apart only by disjoint biome lists)
        boolean structurePlaced = false;
        for (WorldGenAttribute attribute : worldGenAttributes) {
            if (attribute.attributeVersion > lastKnownChunkVersion) {
                boolean structure = attribute instanceof WorldGenAttributeStructure;
                if (structure && structurePlaced) continue;
                int before = structure ? structureCount(world) : 0;
                rand.setSeed(chunkSeed);
                attribute.generate(rand, chunkX, chunkZ, world);
                if (structure && structureCount(world) > before) structurePlaced = true;
            }
        }
    }

    private static int structureCount(World world) {
        hellfirepvp.astralsorcery.common.data.world.data.StructureGenBuffer buf = hellfirepvp.astralsorcery.common.data.world.WorldCacheManager
            .getOrLoadData(world, hellfirepvp.astralsorcery.common.data.world.WorldCacheManager.SaveKey.STRUCTURE_GEN);
        return buf.getTotalCount();
    }

    /**
     * Aquamarine goes into sand that lies under water, and much of that sand (lake floors, river banks, the shallows
     * of swampy biomes) is only laid by biome decoration and by other mods' generators. Run with the other ores at
     * weight 50 it saw almost none of it: inland waters had no aquamarine at all. Registered on its own with the
     * highest weight, it runs after every other generator of the chunk.
     */
    public static final class LateAquamarine implements cpw.mods.fml.common.IWorldGenerator {

        private final GenAttributeAquamarine aquamarine = new GenAttributeAquamarine();

        @Override
        public void generate(Random random, int chunkX, int chunkZ, World world, IChunkProvider chunkGenerator,
            IChunkProvider chunkProvider) {
            if (Config.aquamarineAmount <= 0 || world.getWorldInfo()
                .getTerrainType()
                .equals(WorldType.FLAT)) return;
            long worldSeed = world.getSeed();
            Random rand = new Random(worldSeed);
            long xSeed = rand.nextLong() >> 2 + 1L;
            long zSeed = rand.nextLong() >> 2 + 1L;
            rand.setSeed((xSeed * chunkX + zSeed * chunkZ) ^ worldSeed ^ 0x41515541L);
            aquamarine.generate(rand, chunkX, chunkZ, world);
        }
    }
}
