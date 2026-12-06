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

import hellfirepvp.astralsorcery.common.data.world.data.StructureGenBuffer;
import hellfirepvp.astralsorcery.common.lib.MultiBlockArrays;
import hellfirepvp.astralsorcery.common.util.BlockPos;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: StructureAncientShrine
 * Created by HellFirePvP
 * Date: 21.10.2016 / 13:38
 */
public class StructureAncientShrine extends WorldGenAttributeStructure {

    public StructureAncientShrine() {
        super(
            0,
            "ancientShrine",
            () -> MultiBlockArrays.ancientShrine,
            StructureGenBuffer.StructureType.MOUNTAIN,
            BiomeDictionary.Type.MOUNTAIN,
            BiomeDictionary.Type.SNOWY);
        this.idealDistance = 512F;
    }

    /** {@link #liquidNear} looks 11 blocks out, past the template's edge. */
    @Override
    protected int scanRadius() {
        return Math.max(super.scanRadius(), 11);
    }

    @Override
    public void generate(BlockPos pos, World world, Random rand) {
        getStructureTemplate().placeInWorld(world, pos);
        getBuffer(world).markStructureGeneration(pos, getStructureType());
    }

    @Override
    public boolean fulfillsSpecificConditions(BlockPos pos, World world, Random random) {
        if (!isApplicableBiome(world, pos)) return false;
        if (onLiquid(world, pos.getX(), pos.getY(), pos.getZ())) return false;
        if (!canSpawnShrineCorner(world, pos.add(-7, 0, 7))) return false;
        if (!canSpawnShrineCorner(world, pos.add(7, 0, -7))) return false;
        if (!canSpawnShrineCorner(world, pos.add(7, 0, 7))) return false;
        if (!canSpawnShrineCorner(world, pos.add(-7, 0, -7))) return false;
        // edge midpoints too: a narrow river or pond can run between the corners
        if (!canSpawnShrineCorner(world, pos.add(0, 0, 7))) return false;
        if (!canSpawnShrineCorner(world, pos.add(0, 0, -7))) return false;
        if (!canSpawnShrineCorner(world, pos.add(7, 0, 0))) return false;
        if (!canSpawnShrineCorner(world, pos.add(-7, 0, 0))) return false;
        return !liquidNear(world, pos);
    }

    /**
     * Liquid anywhere over the shrine's footprint (9 blocks out) and a 2 block margin, at the ground or the shrine's
     * floor: the corner checks missed ponds and rivers inside or right beside it, whose water then flowed in.
     */
    private static boolean liquidNear(World world, BlockPos pos) {
        for (int dx = -11; dx <= 11; dx += 2) for (int dz = -11; dz <= 11; dz += 2) {
            int x = pos.getX() + dx, z = pos.getZ() + dz;
            if (onLiquid(world, x, world.getTopSolidOrLiquidBlock(x, z), z)) return true;
            if (onLiquid(world, x, pos.getY(), z)) return true;
        }
        return false;
    }

    @Override
    public BlockPos getGenerationPosition(int chX, int chZ, World world, Random rand) {
        return windowPosition(chX, chZ, world, rand);
    }

    private boolean canSpawnShrineCorner(World world, BlockPos pos) {
        int dY = world.getTopSolidOrLiquidBlock(pos.getX(), pos.getZ());
        return dY >= cfgEntry.getMinY() && dY <= cfgEntry.getMaxY()
            && Math.abs(dY - pos.getY()) <= 6
            && !onLiquid(world, pos.getX(), dY, pos.getZ())
            && isApplicableBiome(world, pos);
    }

    /**
     * Whether this column is under or on water or lava: with biome rules ignored (MQ lets ancient shrines spawn in any
     * biome) a shrine could otherwise stand in the sea, a lake or a river. {@code surfaceY} comes from
     * getTopSolidOrLiquidBlock, which passes through water (it doesn't block movement) and returns the height above
     * the sea or river bed, so the liquid is at and above {@code surfaceY}, not below it.
     */
    private static boolean onLiquid(World world, int x, int surfaceY, int z) {
        for (int y = surfaceY - 1; y <= surfaceY + 2; y++) {
            if (world.getBlock(x, y, z)
                .getMaterial()
                .isLiquid()) return true;
        }
        return false;
    }

    private boolean isApplicableBiome(World world, BlockPos pos) {
        if (cfgEntry.shouldIgnoreBiomeSpecifications()) return true;

        net.minecraft.world.biome.BiomeGenBase b = world.getBiomeGenForCoords(pos.getX(), pos.getZ());
        BiomeDictionary.Type[] types = BiomeDictionary.getTypesForBiome(b);
        if (types == null || types.length == 0) return false;
        for (BiomeDictionary.Type t : types) {
            if (cfgEntry.getTypes()
                .contains(t)) return true;
        }
        return false;
    }
}
