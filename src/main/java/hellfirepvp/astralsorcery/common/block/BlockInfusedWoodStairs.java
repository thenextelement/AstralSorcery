package hellfirepvp.astralsorcery.common.block;

import net.minecraft.block.BlockStairs;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.common.util.ForgeDirection;

import hellfirepvp.astralsorcery.common.registry.RegistryItems;

/** Infused wood stairs (1.16), from infused wood planks. */
public class BlockInfusedWoodStairs extends BlockStairs {

    public BlockInfusedWoodStairs() {
        super(BlockInfusedWood.WoodType.PLANKS.asBlock(), BlockInfusedWood.WoodType.PLANKS.getMeta());
        setBlockName("BlockInfusedWoodStairs");
        setHardness(2.5F);
        setHarvestLevel("axe", 0);
        setCreativeTab(RegistryItems.creativeTabAstralSorcery);
        useNeighborBrightness = true;
    }

    @Override
    public int getFlammability(IBlockAccess world, int x, int y, int z, ForgeDirection face) {
        return 60;
    }

    @Override
    public int getFireSpreadSpeed(IBlockAccess world, int x, int y, int z, ForgeDirection face) {
        return 5;
    }
}
