package hellfirepvp.astralsorcery.common.data.world.data;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.world.World;
import net.minecraftforge.common.util.Constants;

import hellfirepvp.astralsorcery.common.data.world.CachedWorldData;
import hellfirepvp.astralsorcery.common.data.world.WorldCacheManager;
import hellfirepvp.astralsorcery.common.util.BlockPos;
import hellfirepvp.astralsorcery.common.util.nbt.NBTUtils;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: StructureGenBuffer
 * Created by HellFirePvP
 * Date: 17.04.2017 / 10:26
 */
public class StructureGenBuffer extends CachedWorldData {

    private Map<StructureType, List<BlockPos>> generatedStructures = new HashMap<>();

    public StructureGenBuffer() {
        super(WorldCacheManager.SaveKey.STRUCTURE_GEN);
        for (StructureType type : StructureType.values()) {
            generatedStructures.put(type, new LinkedList<>());
        }
    }

    public void markStructureGeneration(BlockPos pos, StructureType type) {
        generatedStructures.get(type)
            .add(pos);
        markDirty();
    }

    public double getDstToClosest(StructureType type, BlockPos dstTo) {
        double closest = Double.MAX_VALUE;
        int x = dstTo.getX();
        int y = dstTo.getY();
        int z = dstTo.getZ();
        for (BlockPos position : generatedStructures.get(type)) {
            double dst = position.getDistance(x, y, z);
            if (dst < closest) {
                closest = dst;
            }
        }
        return closest;
    }

    /** How many structures of all types have been generated. */
    public int getTotalCount() {
        int n = 0;
        for (List<BlockPos> l : generatedStructures.values()) n += l.size();
        return n;
    }

    /**
     * The generated structure of this type nearest to (x, z), or null when none has generated yet. Used by Et Futurum's
     * {@code /locate structure astralsorcery:<type>}; structures in chunks nobody has visited are not known.
     */
    public BlockPos getClosest(StructureType type, int x, int z) {
        BlockPos best = null;
        double bd = Double.MAX_VALUE;
        for (BlockPos p : generatedStructures.get(type)) {
            double dx = p.getX() - x, dz = p.getZ() - z, d = dx * dx + dz * dz;
            if (d < bd) {
                bd = d;
                best = p;
            }
        }
        return best;
    }

    @Override
    public void readFromNBT(NBTTagCompound compound) {
        for (StructureType type : StructureType.values()) {
            generatedStructures.get(type)
                .clear();
        }

        for (StructureType type : StructureType.values()) {
            NBTTagList list = compound.getTagList(
                type.name()
                    .toLowerCase(),
                Constants.NBT.TAG_COMPOUND);
            for (int i = 0; i < list.tagCount(); i++) {
                NBTTagCompound cmp = list.getCompoundTagAt(i);
                BlockPos pos = NBTUtils.readBlockPosFromNBT(cmp);
                generatedStructures.get(type)
                    .add(pos);
            }
        }
    }

    @Override
    public void writeToNBT(NBTTagCompound compound) {
        for (StructureType type : StructureType.values()) {
            NBTTagList list = new NBTTagList();
            for (BlockPos pos : generatedStructures.get(type)) {
                NBTTagCompound tag = new NBTTagCompound();
                NBTUtils.writeBlockPosToNBT(pos, tag);
                list.appendTag(tag);
            }
            compound.setTag(
                type.name()
                    .toLowerCase(),
                list);
        }
    }

    @Override
    public void updateTick(World world) {}

    public static enum StructureType {

        MOUNTAIN,
        DESERT,
        SMALL

    }

}
