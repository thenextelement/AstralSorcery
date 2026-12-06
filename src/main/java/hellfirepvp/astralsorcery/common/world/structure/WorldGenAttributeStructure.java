/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2017
 *
 * This project is licensed under GNU GENERAL PUBLIC LICENSE Version 3.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.world.structure;

import java.util.Random;

import net.minecraft.world.World;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraftforge.common.config.Configuration;

import hellfirepvp.astralsorcery.common.data.world.WorldCacheManager;
import hellfirepvp.astralsorcery.common.data.world.data.StructureGenBuffer;
import hellfirepvp.astralsorcery.common.util.struct.StructureBlockArray;
import hellfirepvp.astralsorcery.common.world.WorldGenAttributeCommon;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: WorldGenAttributeStructure
 * Created by HellFirePvP
 * Date: 30.03.2017 / 10:51
 */
public abstract class WorldGenAttributeStructure extends WorldGenAttributeCommon {

    private static boolean generatingStructure = false;

    protected final StructureGenBuffer.StructureType type;
    protected float idealDistance = 256F;
    private final StructureQuery query;

    public WorldGenAttributeStructure(int attributeVersion, String entry, StructureQuery query,
        StructureGenBuffer.StructureType type, BiomeDictionary.Type... types) {
        super(attributeVersion, true, entry, types);
        this.query = query;
        this.type = type;
    }

    public StructureGenBuffer.StructureType getStructureType() {
        return type;
    }

    public float getIdealDistance() {
        return idealDistance;
    }

    public StructureBlockArray getStructureTemplate() {
        return query.getStructure();
    }

    protected StructureGenBuffer getBuffer(World world) {
        return WorldCacheManager.getOrLoadData(world, WorldCacheManager.SaveKey.STRUCTURE_GEN);
    }

    @Override
    public void generate(Random random, int chunkX, int chunkZ, World world) {
        if (generatingStructure) return;
        generatingStructure = true;
        popChunkX = chunkX;
        popChunkZ = chunkZ;
        try {
            super.generate(random, chunkX, chunkZ, world);
        } finally {
            generatingStructure = false;
        }
    }

    /** The chunk being populated while {@link #generate(Random, int, int, World)} runs. */
    private static int popChunkX, popChunkZ;

    /**
     * How far from the generation position, in x and z, this structure reads or sets blocks: the template's extent by
     * default. Every read has to stay inside the 2x2 chunks being populated (chunk*16 .. chunk*16+31), or it loads and
     * generates a neighbouring chunk in the middle of population.
     */
    protected int scanRadius() {
        int r = 0;
        for (hellfirepvp.astralsorcery.common.util.BlockPos rel : getStructureTemplate().getPattern()
            .keySet()) r = Math.max(r, Math.max(Math.abs(rel.getX()), Math.abs(rel.getZ())));
        return r;
    }

    /**
     * A generation position whose {@link #scanRadius()} stays inside the chunks being populated: the usual chunk*16+8
     * .. +23, narrowed for structures that reach further than 8 blocks.
     */
    protected hellfirepvp.astralsorcery.common.util.BlockPos windowPosition(int chX, int chZ, World world,
        Random rand) {
        int lo = Math.min(15, Math.max(8, scanRadius()));
        int span = 32 - 2 * lo;
        int rX = chX * 16 + lo + rand.nextInt(span);
        int rZ = chZ * 16 + lo + rand.nextInt(span);
        return new hellfirepvp.astralsorcery.common.util.BlockPos(rX, world.getTopSolidOrLiquidBlock(rX, rZ), rZ);
    }

    /** Whether vanilla logs and leaves count as ground this structure may replace (forest shrines need it). */
    protected boolean buildsOverVanillaTrees() {
        return false;
    }

    /** Where the template's origin goes for a generation position (the desert shrine sits one lower). */
    protected hellfirepvp.astralsorcery.common.util.BlockPos placementOrigin(
        hellfirepvp.astralsorcery.common.util.BlockPos pos) {
        return pos;
    }

    /**
     * MQ: never build over another generator's work. Every block the template would set must replace natural ground,
     * water, plants or air: no trees (a greatwood; vanilla ones only where {@link #buildsOverVanillaTrees()}), no other
     * structure (a Travel Hut, a village house),
     * nothing with a tile entity. Otherwise this site is skipped.
     */
    @Override
    public void tryGenerateAtPosition(hellfirepvp.astralsorcery.common.util.BlockPos pos, World world,
        java.util.Random random) {
        if (generatingStructure) {
            int r = scanRadius(), minX = popChunkX * 16, minZ = popChunkZ * 16;
            if (pos.getX() - r < minX || pos.getX() + r > minX + 31
                || pos.getZ() - r < minZ
                || pos.getZ() + r > minZ + 31) return;
        }
        boolean trees = buildsOverVanillaTrees();
        hellfirepvp.astralsorcery.common.util.BlockPos o = placementOrigin(pos);
        for (hellfirepvp.astralsorcery.common.util.BlockPos rel : getStructureTemplate().getPattern()
            .keySet()) {
            int x = o.getX() + rel.getX(), y = o.getY() + rel.getY(), z = o.getZ() + rel.getZ();
            if (!hellfirepvp.astralsorcery.common.world.NaturalGround.isNatural(world, x, y, z, trees)) return;
        }
        super.tryGenerateAtPosition(pos, world, random);
    }

    @Override
    protected void loadAdditionalConfigEntries(Configuration cfg) {
        super.loadAdditionalConfigEntries(cfg);

        idealDistance = cfg.getFloat(
            "idealDistance",
            cfgEntry.getConfigurationSection(),
            idealDistance,
            1F,
            16384F,
            "Sets the 'ideal' distance between 2 structures of the same type. If the distance is lower, it's unlikely that the same type of structure will spawn,"
                + "if it's higher it's more likely that this type of structure will spawn. Only has influence if the config option 'respectIdealStructureDistances' is enabled.");
    }

}
