package hellfirepvp.astralsorcery.common.world;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.world.World;
import net.minecraft.world.WorldSavedData;
import net.minecraftforge.common.config.Configuration;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraftforge.event.world.BlockEvent;

import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.TickEvent;
import hellfirepvp.astralsorcery.common.base.OreTypes;
import hellfirepvp.astralsorcery.common.block.BlockCustomOre;
import hellfirepvp.astralsorcery.common.data.config.entry.ConfigEntry;
import hellfirepvp.astralsorcery.common.data.world.WorldCacheManager;
import hellfirepvp.astralsorcery.common.data.world.data.RockCrystalBuffer;
import hellfirepvp.astralsorcery.common.lib.BlocksAS;
import hellfirepvp.astralsorcery.common.util.BlockPos;

/**
 * The treasure shrine's ore generator (upstream TileOreGenerator). 1.12 kept a tile entity on the stone block and
 * caught
 * its replacement in {@code shouldRefresh}; a tile entity on a plain stone block is not reliable in 1.7.10 (nor in
 * Cubic Chunks' cube saves), so the positions are world saved data instead. When a real player breaks the block there,
 * the next tick puts back stone, or with a 1 in {@code oreChance} chance a random ore from the "treasure_shrine" ore
 * list (1 in 200 of those a rock crystal). After {@code guaranteedBlocks} refills it stops. A fake player (a quarry, a
 * breaker) ends it at once, as upstream did when no real player was near.
 */
public final class OreGenerators extends WorldSavedData {

    public static final OreGenerators.Handler HANDLER = new Handler();
    private static final String NAME = "astralsorcery_oregenerators";
    private static final Random RAND = new Random();

    /** packed position -> refills left */
    private final Map<Long, Integer> remaining = new HashMap<>();

    public OreGenerators(String name) {
        super(name);
    }

    static OreGenerators get(World world) {
        OreGenerators data = (OreGenerators) world.perWorldStorage.loadData(OreGenerators.class, NAME);
        if (data == null) {
            data = new OreGenerators(NAME);
            world.perWorldStorage.setData(NAME, data);
        }
        return data;
    }

    static void add(World world, int x, int y, int z) {
        OreGenerators data = get(world);
        data.remaining.put(pack(x, y, z), Config.guaranteedBlocks);
        data.markDirty();
    }

    private static long pack(int x, int y, int z) {
        return ((long) x & 0x3FFFFFFL) << 38 | ((long) y & 0xFFFL) << 26 | (long) z & 0x3FFFFFFL;
    }

    @Override
    public void readFromNBT(NBTTagCompound tag) {
        remaining.clear();
        NBTTagList list = tag.getTagList("generators", 10);
        for (int i = 0; i < list.tagCount(); i++) {
            NBTTagCompound t = list.getCompoundTagAt(i);
            remaining.put(t.getLong("pos"), t.getInteger("remaining"));
        }
    }

    @Override
    public void writeToNBT(NBTTagCompound tag) {
        NBTTagList list = new NBTTagList();
        for (Map.Entry<Long, Integer> e : remaining.entrySet()) {
            NBTTagCompound t = new NBTTagCompound();
            t.setLong("pos", e.getKey());
            t.setInteger("remaining", e.getValue());
            list.appendTag(t);
        }
        tag.setTag("generators", list);
    }

    public static final class Handler {

        private final List<Object[]> pending = new ArrayList<>();

        @SubscribeEvent
        public void onBreak(BlockEvent.BreakEvent event) {
            World world = event.world;
            if (world.isRemote) return;
            OreGenerators data = get(world);
            long key = pack(event.x, event.y, event.z);
            Integer left = data.remaining.get(key);
            if (left == null) return;
            if (event.getPlayer() instanceof FakePlayer || left <= 0) {
                data.remaining.remove(key);
                data.markDirty();
                return;
            }
            synchronized (pending) {
                pending.add(new Object[] { world, event.x, event.y, event.z });
            }
        }

        @SubscribeEvent
        public void onTick(TickEvent.ServerTickEvent event) {
            if (event.phase != TickEvent.Phase.END) return;
            List<Object[]> jobs;
            synchronized (pending) {
                if (pending.isEmpty()) return;
                jobs = new ArrayList<>(pending);
                pending.clear();
            }
            for (Object[] job : jobs) {
                World world = (World) job[0];
                int x = (Integer) job[1], y = (Integer) job[2], z = (Integer) job[3];
                OreGenerators data = get(world);
                long key = pack(x, y, z);
                Integer left = data.remaining.get(key);
                if (left == null) continue;
                // the break was cancelled, or something else took the spot
                if (!world.isAirBlock(x, y, z)) continue;
                regenerate(world, x, y, z);
                if (left - 1 <= 0) data.remaining.remove(key);
                else data.remaining.put(key, left - 1);
                data.markDirty();
            }
        }

        private static void regenerate(World world, int x, int y, int z) {
            Block block = Blocks.stone;
            int meta = 0;
            if (Config.oreChance > 0 && RAND.nextInt(Config.oreChance) == 0) {
                if (RAND.nextInt(200) == 0) {
                    block = BlocksAS.customOre;
                    meta = BlockCustomOre.OreType.ROCK_CRYSTAL.getMeta();
                } else {
                    ItemStack ore = OreTypes.TREASURE_SHRINE_GEN.getRandomOre(RAND);
                    Block b = ore == null ? null : Block.getBlockFromItem(ore.getItem());
                    if (b != null && b != Blocks.air) {
                        block = b;
                        meta = ore.getItem()
                            .getMetadata(ore.getItemDamage());
                    }
                }
            }
            world.setBlock(x, y, z, block, meta, 3);
            if (block == BlocksAS.customOre) {
                RockCrystalBuffer buf = WorldCacheManager.getOrLoadData(world, WorldCacheManager.SaveKey.ROCK_CRYSTAL);
                buf.addOre(new BlockPos(x, y, z));
            }
            world.playAuxSFX(2001, x, y, z, Block.getIdFromBlock(block) + (meta << 12));
        }
    }

    public static final class Config extends ConfigEntry {

        public static final Config INSTANCE = new Config();

        static int guaranteedBlocks = 550, oreChance = 2;

        private Config() {
            super(Section.MACHINERY, "multi-ore");
        }

        @Override
        public void loadFromConfig(Configuration cfg) {
            String s = getConfigurationSection();
            guaranteedBlocks = cfg.getInt(
                "guaranteedBlocks",
                s,
                guaranteedBlocks,
                0,
                Integer.MAX_VALUE,
                "How often the treasure shrine's block can be broken and will respawn.");
            oreChance = cfg.getInt(
                "oreChance",
                s,
                oreChance,
                0,
                Integer.MAX_VALUE,
                "1 in this many respawns is an ore instead of stone. 0: always stone.");
        }
    }
}
