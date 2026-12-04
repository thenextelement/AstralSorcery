package hellfirepvp.astralsorcery.common.world;

import java.util.Random;

import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraftforge.common.config.Configuration;

import cpw.mods.fml.common.IWorldGenerator;
import cpw.mods.fml.common.registry.GameRegistry;
import hellfirepvp.astralsorcery.AstralSorcery;
import hellfirepvp.astralsorcery.common.block.BlockMarble;
import hellfirepvp.astralsorcery.common.data.config.entry.ConfigEntry;
import hellfirepvp.astralsorcery.common.lib.BlocksAS;
import hellfirepvp.astralsorcery.common.util.BlockPos;
import hellfirepvp.astralsorcery.common.util.struct.BlockMeta;
import hellfirepvp.astralsorcery.common.util.struct.StructureBlockArray;

/**
 * The treasure shrine of Astral Sorcery 1.12 (upstream e9147e615), ported: a marble chamber sealed in solid rock next
 * to a cave, a short marble tunnel leading in, and in its middle a stone block that turns into stone or a random ore
 * every time a player mines it ({@link OreGenerators}).
 * <p>
 * Cubic worlds (Et Futurum's claimed shape) place it per cube through Et Futurum's cube populators, anywhere from just
 * above the world floor up to {@code maxY}, so it reaches the depths below Y 0. Other worlds use a normal world
 * generator between {@code minY} and {@code maxY} as upstream did.
 */
public final class TreasureShrines {

    private TreasureShrines() {}

    private static StructureBlockArray template;

    public static StructureBlockArray template() {
        if (template == null) template = new Template();
        return template;
    }

    /** Registers the generators. Call in post-init, after blocks exist. */
    public static void register() {
        if (!Config.enabled) return;
        boolean cubic = registerCubic();
        GameRegistry.registerWorldGenerator(new Legacy(), 50);
        AstralSorcery.log
            .info("Treasure shrines: " + (cubic ? "cube populator (all depths) + " : "") + "world generator");
    }

    // --- placement ---

    /** Places the shrine with its centre floor at pos if the spot is solid rock beside a cave. */
    static boolean tryPlace(World world, int x, int y, int z, Random rand) {
        int dir = caveSide(world, x, y, z);
        if (dir < 0) return false;
        int distance = dir >> 2;
        int[] d = DIRS[dir & 3];
        template().placeInWorld(world, new BlockPos(x, y, z));
        OreGenerators.add(world, x, y + 4, z);
        Block mrw = BlocksAS.blockMarble;
        int raw = BlockMarble.MarbleBlockType.RAW.getMeta(), runed = BlockMarble.MarbleBlockType.RUNED.getMeta();
        // doorway through the wall, then a marble-lined tunnel out to the cave
        int tx = x + d[0] * 4, ty = y + 3, tz = z + d[1] * 4;
        world.setBlockToAir(tx, ty, tz);
        world.setBlockToAir(tx, ty + 1, tz);
        for (int i = 0; i < distance; i++) {
            tx += d[0];
            tz += d[1];
            world.setBlockToAir(tx, ty, tz);
            world.setBlockToAir(tx, ty + 1, tz);
            world.setBlock(tx, ty - 1, tz, mrw, raw, 2);
            world.setBlock(tx, ty + 2, tz, mrw, raw, 2);
            // sides: runed at the bottom, raw above (rotateY / rotateYCCW of the direction)
            int sx = -d[1], sz = d[0];
            world.setBlock(tx + sx, ty, tz + sz, mrw, runed, 2);
            world.setBlock(tx + sx, ty + 1, tz + sz, mrw, raw, 2);
            world.setBlock(tx - sx, ty, tz - sz, mrw, runed, 2);
            world.setBlock(tx - sx, ty + 1, tz - sz, mrw, raw, 2);
        }
        return true;
    }

    private static final int[][] DIRS = { { 0, 1 }, { -1, 0 }, { 0, -1 }, { 1, 0 } };

    /**
     * The side a cave lies on (direction index | tunnel length << 2), or -1: the 9x9x9 shrine volume must be all solid
     * full blocks (no cave, no liquid, no tile entity), and a 2-high air gap must open 1-3 blocks past one of its
     * walls.
     */
    private static int caveSide(World world, int x, int y, int z) {
        for (int xx = -4; xx <= 4; xx++) for (int zz = -4; zz <= 4; zz++) for (int yy = 0; yy <= 8; yy++) {
            Block b = world.getBlock(x + xx, y + yy, z + zz);
            int meta = world.getBlockMetadata(x + xx, y + yy, z + zz);
            if (!b.isOpaqueCube() || b.getMaterial()
                .isLiquid() || b.hasTileEntity(meta)) return -1;
        }
        for (int f = 0; f < 4; f++) {
            int[] d = DIRS[f];
            int ox = x + d[0] * 4, oy = y + 3, oz = z + d[1] * 4;
            for (int n = 1; n < 4; n++) {
                int px = ox + d[0] * n, pz = oz + d[1] * n;
                if (world.isAirBlock(px, oy, pz) && world.isAirBlock(px, oy + 1, pz)) return f | n << 2;
            }
        }
        return -1;
    }

    // --- cubic: Et Futurum cube populators ---

    private static boolean registerCubic() {
        try {
            Class<?> api = Class.forName("ganymedes01.etfuturum.api.cubic.EtFuturumCubicGen");
            java.lang.reflect.Method add = api.getMethod("addPopulator", java.util.function.BiConsumer.class);
            add.invoke(null, (java.util.function.BiConsumer<World, int[]>) TreasureShrines::populateCube);
            return true;
        } catch (ReflectiveOperationException | LinkageError e) {
            return false; // Et Futurum without cube populators: only the world generator below
        }
    }

    /**
     * One cube population window. Every block read or written stays within the two generated cubes on each axis
     * ({@code cube << 4} to {@code + 31}): the shrine is 9 wide and its tunnel reaches 7 past the centre.
     */
    private static void populateCube(World world, int[] c) {
        if (world.provider.dimensionId != 0 && !Config.anyDimension) return;
        int x0 = c[0] << 4, y0 = c[1] << 4, z0 = c[2] << 4, floorY = c[3];
        int lo = Math.max(y0 + 1, floorY + 4), hi = Math.min(y0 + 22, Config.maxY);
        if (lo > hi) return;
        Random rand = new Random(
            world.getSeed() ^ c[0] * 341873128712L ^ c[2] * 132897987541L ^ c[1] * 42317861L ^ 0x7EA5L);
        if (rand.nextInt(Math.max(1, Config.cubeChance)) != 0) return;
        for (int i = 0; i < 15; i++) {
            int x = x0 + 11 + rand.nextInt(10), z = z0 + 11 + rand.nextInt(10);
            int y = lo + rand.nextInt(hi - lo + 1);
            if (tryPlace(world, x, y, z, rand)) return;
        }
    }

    /** Worlds without Et Futurum's cubic shape: upstream's chance and height range, one try spot set per chunk. */
    private static final class Legacy implements IWorldGenerator {

        @Override
        public void generate(Random random, int chunkX, int chunkZ, World world, IChunkProvider generator,
            IChunkProvider provider) {
            if (world.provider.dimensionId != 0 && !Config.anyDimension) return;
            if (isCubicClaimed(world)) return;
            if (random.nextInt(Math.max(1, Config.chunkChance)) != 0) return;
            for (int i = 0; i < 15; i++) {
                int x = chunkX * 16 + 8 + random.nextInt(16), z = chunkZ * 16 + 8 + random.nextInt(16);
                int y = Config.minY + random.nextInt(Math.max(1, Config.maxY - Config.minY));
                if (tryPlace(world, x, y, z, random)) return;
            }
        }
    }

    private static java.lang.reflect.Method isClaimed;
    private static boolean isClaimedLooked;

    /** Et Futurum's cubic shape claims the world (reflection: Astral Sorcery compiles against an older Et Futurum). */
    private static boolean isCubicClaimed(World world) {
        if (!isClaimedLooked) {
            isClaimedLooked = true;
            try {
                isClaimed = Class.forName("ganymedes01.etfuturum.api.cubic.EtFuturumCubicGen")
                    .getMethod("isClaimed", World.class);
            } catch (ReflectiveOperationException | LinkageError ignored) {}
        }
        try {
            return isClaimed != null && (Boolean) isClaimed.invoke(null, world);
        } catch (ReflectiveOperationException e) {
            return false;
        }
    }

    // --- template (upstream StructureTreasureShrine) ---

    private static final class Template extends StructureBlockArray {

        Template() {
            Block m = BlocksAS.blockMarble;
            BlockMeta mrw = new BlockMeta(m, BlockMarble.MarbleBlockType.RAW.getMeta());
            BlockMeta mru = new BlockMeta(m, BlockMarble.MarbleBlockType.RUNED.getMeta());
            BlockMeta mpl = new BlockMeta(m, BlockMarble.MarbleBlockType.PILLAR.getMeta());
            BlockMeta mbr = new BlockMeta(m, BlockMarble.MarbleBlockType.BRICKS.getMeta());

            addBlockCube(mrw, -4, 0, -4, 4, 8, 4);
            addBlockCube(Blocks.air, -3, 2, -3, 3, 7, 3);

            addBlock(0, 1, 0, mru);
            addBlock(0, 2, 0, mpl);
            addBlock(0, 3, 0, mpl);
            addBlock(0, 4, 0, Blocks.stone); // the ore generator
            addBlock(0, 5, 0, mpl);
            addBlock(0, 6, 0, mpl);
            addBlock(0, 7, 0, mru);

            int[][] water = { { -1, 1 }, { 0, 1 }, { 1, 1 }, { 1, 0 }, { 1, -1 }, { 0, -1 }, { -1, -1 }, { -1, 0 },
                { 2, 0 }, { 3, 0 }, { -2, 0 }, { -3, 0 }, { 0, 2 }, { 0, 3 }, { 0, -2 }, { 0, -3 } };
            for (int[] w : water) addBlock(w[0], 1, w[1], Blocks.water);
            int[][] bricks = { { 2, 1 }, { 3, 1 }, { 2, -1 }, { 3, -1 }, { -2, 1 }, { -3, 1 }, { -2, -1 }, { -3, -1 },
                { 1, 2 }, { 1, 3 }, { -1, 2 }, { -1, 3 }, { 1, -2 }, { 1, -3 }, { -1, -2 }, { -1, -3 } };
            for (int[] b : bricks) addBlock(b[0], 1, b[1], mbr);

            pillar(mpl, -3, -3);
            pillar(mpl, 3, -3);
            pillar(mpl, 3, 3);
            pillar(mpl, -3, 3);
        }

        private void pillar(BlockMeta mpl, int x, int z) {
            for (int i = 0; i < 5; i++) addBlock(x, 2 + i, z, mpl);
            addLightBlock(x, 7, z); // sea lantern with Et Futurum, glowstone otherwise
        }
    }

    // --- config ---

    public static final class Config extends ConfigEntry {

        public static final Config INSTANCE = new Config();

        static boolean enabled = true, anyDimension = false;
        static int minY = 10, maxY = 40, chunkChance = 20, cubeChance = 90;

        private Config() {
            super(Section.WORLDGEN, "treasureShrine");
        }

        @Override
        public void loadFromConfig(Configuration cfg) {
            String s = getConfigurationSection();
            enabled = cfg.getBoolean(
                "enabled",
                s,
                enabled,
                "Generate treasure shrines: sealed marble chambers next to caves with an ore-regenerating stone block.");
            anyDimension = cfg.getBoolean("anyDimension", s, anyDimension, "Also generate them outside the Overworld.");
            minY = cfg.getInt(
                "minY",
                s,
                minY,
                1,
                255,
                "Lowest Y in worlds without Et Futurum's cubic shape. Cubic worlds go down to just above their floor (below Y 0).");
            maxY = cfg.getInt("maxY", s, maxY, 1, 255, "Highest Y of the shrine's floor.");
            chunkChance = cfg.getInt(
                "chunkChance",
                s,
                chunkChance,
                1,
                10000,
                "Worlds without the cubic shape: 1 in this many chunks tries to place one (upstream: 20).");
            cubeChance = cfg.getInt(
                "cubeChance",
                s,
                cubeChance,
                1,
                100000,
                "Cubic worlds: 1 in this many cube population windows (16 high) between the floor and maxY tries to place one. With about 6 windows per column between Y -64 and 40, 90 is about one try per 15 chunks.");
        }
    }
}
