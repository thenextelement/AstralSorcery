package hellfirepvp.astralsorcery.common.world;

import java.util.Locale;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

import cpw.mods.fml.common.registry.GameRegistry;

/**
 * What world generation may build over: terrain, water, plants and air. Anything else (trees, other mods' structures,
 * blocks with tile entities, built blocks) belongs to some other generator and is left alone.
 */
public final class NaturalGround {

    private NaturalGround() {}

    private static final String[] BUILT = { "brick", "cobble", "slab", "stair", "wall", "fence", "plank", "polished",
        "chisel", "smooth", "tile", "pillar", "carved", "glass", "door", "lamp", "lantern", "bars", "torch", "chest",
        "rail", "wool", "carpet", "bookshelf", "pane", "waystone", "portal", "shrine" };

    /**
     * Whether the block at x, y, z is natural ground, water, a plant or air. Trees count as natural only if allowed.
     */
    public static boolean isNatural(World world, int x, int y, int z, boolean vanillaTrees) {
        Block b = world.getBlock(x, y, z);
        if (b.isAir(world, x, y, z)) return true;
        if (b.hasTileEntity(world.getBlockMetadata(x, y, z))) return false;
        Material m = b.getMaterial();
        if (m.isLiquid() || m == Material.plants
            || m == Material.vine
            || m == Material.snow
            || m == Material.craftedSnow
            || m == Material.ice
            || m == Material.packedIce
            || m == Material.grass
            || m == Material.ground
            || m == Material.sand
            || m == Material.clay
            || m == Material.gourd) return true;
        if (m == Material.wood || m == Material.leaves)
            return vanillaTrees && (b == Blocks.log || b == Blocks.log2 || b == Blocks.leaves || b == Blocks.leaves2);
        if (m == Material.rock) {
            GameRegistry.UniqueIdentifier id = GameRegistry.findUniqueIdentifierFor(b);
            if (id == null) return false;
            String n = id.name.toLowerCase(Locale.ROOT);
            if (n.contains("ore")) return true;
            for (String w : BUILT) if (n.contains(w)) return false;
            return true;
        }
        return false;
    }
}
