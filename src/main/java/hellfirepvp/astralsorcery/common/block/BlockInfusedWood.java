package hellfirepvp.astralsorcery.common.block;

import java.util.List;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.common.util.ForgeDirection;

import hellfirepvp.astralsorcery.common.lib.BlocksAS;

/**
 * Infused wood (1.16): raw infused wood from logs dropped into liquid starlight, and the decorative pieces made from
 * its planks at the luminous crafting table. The column is the same model as the marble pillar, so it shares
 * {@link BlockMarbleBase} (the column sits on the pillar's metadata).
 */
public class BlockInfusedWood extends BlockMarbleBase {

    public BlockInfusedWood() {
        super("BlockInfusedWood", "wood", names(), Material.wood, "column");
        setHardness(2.5F);
        setResistance(7.0F / 3.0F * 5.0F);
        setHarvestLevel("axe", 0);
        setStepSound(soundTypeWood);
    }

    private static String[] names() {
        WoodType[] values = WoodType.values();
        String[] out = new String[values.length];
        for (int i = 0; i < values.length; i++) out[i] = values[i].getName();
        return out;
    }

    @Override
    public void getSubBlocks(Item item, CreativeTabs tab, List<ItemStack> list) {
        for (WoodType t : WoodType.values()) list.add(new ItemStack(item, 1, t.getMeta()));
    }

    @Override
    public int getFlammability(IBlockAccess world, int x, int y, int z, ForgeDirection face) {
        return 60;
    }

    @Override
    public int getFireSpreadSpeed(IBlockAccess world, int x, int y, int z, ForgeDirection face) {
        return 5;
    }

    /** Metadata order puts the column on the marble pillar's slot ({@link IMarblePillarBlock#PILLAR_META}). */
    public static enum WoodType {

        RAW(0),
        PLANKS(1),
        COLUMN(2),
        ARCH(3),
        ENGRAVED(4),
        ENRICHED(5),
        INFUSED(6);

        private final int meta;

        private WoodType(int meta) {
            this.meta = meta;
        }

        public ItemStack asStack() {
            return asStack(1);
        }

        public ItemStack asStack(int count) {
            return new ItemStack(BlocksAS.infusedWood, count, meta);
        }

        public Block asBlock() {
            return BlocksAS.infusedWood;
        }

        public int getMeta() {
            return meta;
        }

        public String getName() {
            return name().toLowerCase();
        }
    }
}
