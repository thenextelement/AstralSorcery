package hellfirepvp.astralsorcery.common.world;

import java.util.Random;

import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;
import net.minecraftforge.common.config.Configuration;

import cpw.mods.fml.common.registry.GameRegistry;
import hellfirepvp.astralsorcery.common.block.BlockCustomOre;
import hellfirepvp.astralsorcery.common.data.config.Config;
import hellfirepvp.astralsorcery.common.data.config.entry.ConfigEntry;
import hellfirepvp.astralsorcery.common.data.world.WorldCacheManager;
import hellfirepvp.astralsorcery.common.data.world.data.RockCrystalBuffer;
import hellfirepvp.astralsorcery.common.lib.BlocksAS;
import hellfirepvp.astralsorcery.common.util.BlockPos;

/**
 * MQ: rock crystal ore as veins of {@code minVein}-{@code maxVein} blocks instead of single blocks, in stone or Et
 * Futurum's deepslate, and in cubic worlds also through the depths below Y 0 (per cube, through Et Futurum's cube
 * populators). Every placed block goes into the rock crystal buffer, so the Resonating Wand shows it.
 */
public final class RockCrystalVeins {

    private RockCrystalVeins() {}

    private static final int[][] SIDES = { { 1, 0, 0 }, { -1, 0, 0 }, { 0, 1, 0 }, { 0, -1, 0 }, { 0, 0, 1 },
        { 0, 0, -1 } };
    private static Block deepslate;
    private static boolean deepslateLooked;

    /**
     * Places a vein starting at (x, y, z), growing through neighbours; only into stone or deepslate, and only inside
     * the given box. Returns the number of ore blocks placed.
     */
    public static int vein(World world, Random rand, int x, int y, int z, int minX, int minY, int minZ, int maxX,
        int maxY, int maxZ) {
        int size = Settings.minVein + rand.nextInt(Math.max(1, Settings.maxVein - Settings.minVein + 1));
        int placed = 0;
        int cx = x, cy = y, cz = z;
        for (int tries = 0; placed < size && tries < size * 4; tries++) {
            if (cx >= minX && cx <= maxX
                && cy >= minY
                && cy <= maxY
                && cz >= minZ
                && cz <= maxZ
                && host(world.getBlock(cx, cy, cz))) {
                world.setBlock(cx, cy, cz, BlocksAS.customOre, BlockCustomOre.OreType.ROCK_CRYSTAL.getMeta(), 2);
                RockCrystalBuffer buf = WorldCacheManager.getOrLoadData(world, WorldCacheManager.SaveKey.ROCK_CRYSTAL);
                buf.addOre(new BlockPos(cx, cy, cz));
                placed++;
            } else if (placed == 0) {
                return 0; // the start isn't rock: no vein here
            }
            // continue from a random neighbour of the start or the last block
            int[] d = SIDES[rand.nextInt(6)];
            if (rand.nextBoolean()) {
                cx = x;
                cy = y;
                cz = z;
            }
            cx += d[0];
            cy += d[1];
            cz += d[2];
        }
        return placed;
    }

    private static boolean host(Block b) {
        if (b == Blocks.stone) return true;
        if (!deepslateLooked) {
            deepslateLooked = true;
            deepslate = GameRegistry.findBlock("etfuturum", "deepslate");
        }
        return deepslate != null && b == deepslate;
    }

    /** Registers the deep cube populator with Et Futurum, when it has one. Call in post-init. */
    public static void register() {
        try {
            Class<?> api = Class.forName("ganymedes01.etfuturum.api.cubic.EtFuturumCubicGen");
            api.getMethod("addPopulator", java.util.function.BiConsumer.class)
                .invoke(null, (java.util.function.BiConsumer<World, int[]>) RockCrystalVeins::populateCube);
        } catch (ReflectiveOperationException | LinkageError ignored) {
            // no cube populators: only the Y 2-5 generator
        }
    }

    /** Below Y 0 in a cubic world: 1 in (crystalDensity x deepChance) population windows gets a vein. */
    private static void populateCube(World world, int[] c) {
        if (!Config.spawnRockCrystalOres || world.provider.dimensionId != 0) return;
        int x0 = (c[0] << 4) + 8, y0 = (c[1] << 4) + 8, z0 = (c[2] << 4) + 8, floorY = c[3];
        int lo = Math.max(y0, floorY + 1), hi = Math.min(y0 + 15, -1);
        if (lo > hi) return;
        Random rand = new Random(
            world.getSeed() ^ c[0] * 341873128712L ^ c[2] * 132897987541L ^ c[1] * 42317861L ^ 0xC7157A1L);
        int chance = Math.max(1, Config.crystalDensity) * Math.max(1, Settings.deepChance);
        if (rand.nextInt(chance) != 0) return;
        int x = x0 + rand.nextInt(16), y = lo + rand.nextInt(hi - lo + 1), z = z0 + rand.nextInt(16);
        vein(world, rand, x, y, z, x0, y0, z0, x0 + 15, y0 + 15, z0 + 15);
    }

    public static final class Settings extends ConfigEntry {

        public static final Settings INSTANCE = new Settings();

        static int minVein = 2, maxVein = 3, deepChance = 4;

        private Settings() {
            super(Section.WORLDGEN, "rockCrystalVeins");
        }

        @Override
        public void loadFromConfig(Configuration cfg) {
            String s = getConfigurationSection();
            minVein = cfg.getInt("minVein", s, minVein, 1, 16, "Smallest rock crystal vein (blocks).");
            maxVein = cfg.getInt("maxVein", s, maxVein, 1, 16, "Largest rock crystal vein (blocks).");
            deepChance = cfg.getInt(
                "deepChance",
                s,
                deepChance,
                1,
                1000,
                "Cubic worlds below Y 0: 1 in (crystalDensity x this) 16-block cube windows gets a vein. With crystalDensity 5 and 4 windows per column between Y -64 and 0 that is about one deep vein per 5 chunks.");
        }
    }
}
