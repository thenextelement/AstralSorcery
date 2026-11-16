/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2017
 *
 * This project is licensed under GNU GENERAL PUBLIC LICENSE Version 3.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.registry;

import static hellfirepvp.astralsorcery.common.lib.BlocksAS.*;

import java.util.LinkedList;
import java.util.List;

import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.fluids.FluidRegistry;

import cpw.mods.fml.common.registry.GameRegistry;
import hellfirepvp.astralsorcery.common.block.BlockAttunementRelay;
import hellfirepvp.astralsorcery.common.block.BlockBlackMarble;
import hellfirepvp.astralsorcery.common.block.BlockCelestialCrystals;
import hellfirepvp.astralsorcery.common.block.BlockCelestialGateway;
import hellfirepvp.astralsorcery.common.block.BlockCustomFlower;
import hellfirepvp.astralsorcery.common.block.BlockCustomOre;
import hellfirepvp.astralsorcery.common.block.BlockCustomSandOre;
import hellfirepvp.astralsorcery.common.block.BlockDynamicColor;
import hellfirepvp.astralsorcery.common.block.BlockFakeTree;
import hellfirepvp.astralsorcery.common.block.BlockFlareLight;
import hellfirepvp.astralsorcery.common.block.BlockMachine;
import hellfirepvp.astralsorcery.common.block.BlockMapDrawingTable;
import hellfirepvp.astralsorcery.common.block.BlockMarble;
import hellfirepvp.astralsorcery.common.block.BlockMarbleSlab;
import hellfirepvp.astralsorcery.common.block.BlockMarbleStairs;
import hellfirepvp.astralsorcery.common.block.BlockRitualLink;
import hellfirepvp.astralsorcery.common.block.BlockStarlightInfuser;
import hellfirepvp.astralsorcery.common.block.BlockStructural;
import hellfirepvp.astralsorcery.common.block.BlockTranslucentBlock;
import hellfirepvp.astralsorcery.common.block.BlockTreeBeacon;
import hellfirepvp.astralsorcery.common.block.BlockWorldIlluminator;
import hellfirepvp.astralsorcery.common.block.fluid.FluidBlockLiquidStarlight;
import hellfirepvp.astralsorcery.common.block.fluid.FluidLiquidStarlight;
import hellfirepvp.astralsorcery.common.block.network.BlockAltar;
import hellfirepvp.astralsorcery.common.block.network.BlockAttunementAltar;
import hellfirepvp.astralsorcery.common.block.network.BlockCelestialCollectorCrystal;
import hellfirepvp.astralsorcery.common.block.network.BlockCollectorCrystal;
import hellfirepvp.astralsorcery.common.block.network.BlockLens;
import hellfirepvp.astralsorcery.common.block.network.BlockPrism;
import hellfirepvp.astralsorcery.common.block.network.BlockRitualPedestal;
import hellfirepvp.astralsorcery.common.block.network.BlockWell;
import hellfirepvp.astralsorcery.common.item.block.ItemBlockAltar;
import hellfirepvp.astralsorcery.common.item.block.ItemBlockCustomName;
import hellfirepvp.astralsorcery.common.item.block.ItemBlockRitualPedestal;
import hellfirepvp.astralsorcery.common.item.block.ItemCollectorCrystal;
import hellfirepvp.astralsorcery.common.tile.TileAltar;
import hellfirepvp.astralsorcery.common.tile.TileAttunementAltar;
import hellfirepvp.astralsorcery.common.tile.TileAttunementRelay;
import hellfirepvp.astralsorcery.common.tile.TileCelestialCrystals;
import hellfirepvp.astralsorcery.common.tile.TileCelestialGateway;
import hellfirepvp.astralsorcery.common.tile.TileFakeTree;
import hellfirepvp.astralsorcery.common.tile.TileGrindstone;
import hellfirepvp.astralsorcery.common.tile.TileIlluminator;
import hellfirepvp.astralsorcery.common.tile.TileMapDrawingTable;
import hellfirepvp.astralsorcery.common.tile.TileRitualLink;
import hellfirepvp.astralsorcery.common.tile.TileRitualPedestal;
import hellfirepvp.astralsorcery.common.tile.TileStarlightInfuser;
import hellfirepvp.astralsorcery.common.tile.TileStructuralConnector;
import hellfirepvp.astralsorcery.common.tile.TileTelescope;
import hellfirepvp.astralsorcery.common.tile.TileTranslucent;
import hellfirepvp.astralsorcery.common.tile.TileTreeBeacon;
import hellfirepvp.astralsorcery.common.tile.TileWell;
import hellfirepvp.astralsorcery.common.tile.network.TileCollectorCrystal;
import hellfirepvp.astralsorcery.common.tile.network.TileCrystalLens;
import hellfirepvp.astralsorcery.common.tile.network.TileCrystalPrismLens;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: RegistryBlocks
 * Created by HellFirePvP
 * Date: 07.05.2016 / 18:16
 */
public class RegistryBlocks {

    public static List<Block> defaultItemBlocksToRegister = new LinkedList<>();
    public static List<Block> customNameItemBlocksToRegister = new LinkedList<>();
    public static List<BlockDynamicColor> pendingIBlockColorBlocks = new LinkedList<>();

    public static void init() {
        registerFluids();

        registerBlocks();

        registerTileEntities();
    }

    private static void registerFluids() {
        FluidLiquidStarlight f = new FluidLiquidStarlight();
        FluidRegistry.registerFluid(f);
        fluidLiquidStarlight = FluidRegistry.getFluid(f.getName());
        blockLiquidStarlight = new FluidBlockLiquidStarlight();
        blockLiquidStarlight.setBlockName(
            blockLiquidStarlight.getClass()
                .getSimpleName());
        GameRegistry.registerBlock(
            blockLiquidStarlight,
            blockLiquidStarlight.getClass()
                .getSimpleName());
        fluidLiquidStarlight.setBlock(blockLiquidStarlight);

        // 1.10 used Forge's UniversalBucket; 1.7 needs a dedicated bucket item + container registration.
        net.minecraft.item.Item bucket = new net.minecraft.item.ItemBucket(blockLiquidStarlight)
            .setUnlocalizedName("BucketLiquidStarlight")
            .setTextureName("astralsorcery:bucket_liquidstarlight")
            .setContainerItem(net.minecraft.init.Items.bucket)
            .setCreativeTab(hellfirepvp.astralsorcery.common.registry.RegistryItems.creativeTabAstralSorcery);
        GameRegistry.registerItem(bucket, "ItemBucketLiquidStarlight");
        hellfirepvp.astralsorcery.common.lib.ItemsAS.itemBucketLiquidStarlight = new net.minecraft.item.ItemStack(
            bucket);
        net.minecraftforge.fluids.FluidContainerRegistry.registerFluidContainer(
            new net.minecraftforge.fluids.FluidStack(
                fluidLiquidStarlight,
                net.minecraftforge.fluids.FluidContainerRegistry.BUCKET_VOLUME),
            new net.minecraft.item.ItemStack(bucket),
            new net.minecraft.item.ItemStack(net.minecraft.init.Items.bucket));
        net.minecraftforge.common.MinecraftForge.EVENT_BUS.register(new BucketHandler(bucket));
    }

    /** Lets empty buckets pick up liquid starlight source blocks (vanilla only handles water/lava). */
    public static class BucketHandler {

        private final net.minecraft.item.Item bucket;

        private BucketHandler(net.minecraft.item.Item bucket) {
            this.bucket = bucket;
        }

        @cpw.mods.fml.common.eventhandler.SubscribeEvent
        public void onFill(net.minecraftforge.event.entity.player.FillBucketEvent event) {
            net.minecraft.util.MovingObjectPosition mop = event.target;
            if (mop == null || mop.typeOfHit != net.minecraft.util.MovingObjectPosition.MovingObjectType.BLOCK) return;
            if (event.world.getBlock(mop.blockX, mop.blockY, mop.blockZ) == blockLiquidStarlight
                && event.world.getBlockMetadata(mop.blockX, mop.blockY, mop.blockZ) == 0) {
                event.world.setBlockToAir(mop.blockX, mop.blockY, mop.blockZ);
                event.result = new net.minecraft.item.ItemStack(bucket);
                if (event.entityPlayer != null && RegistryAchievements.achvLiqStarlight != null) {
                    event.entityPlayer.addStat(RegistryAchievements.achvLiqStarlight, 1);
                }
                event.setResult(cpw.mods.fml.common.eventhandler.Event.Result.ALLOW);
            }
        }
    }

    // Blocks
    private static void registerBlocks() {
        // WorldGen&Related
        customOre = registerBlockCustomName(new BlockCustomOre());

        customSandOre = registerBlockCustomName(new BlockCustomSandOre());

        customFlower = registerBlockCustomName(new BlockCustomFlower());

        blockMarble = registerBlockCustomName(new BlockMarble());

        blockMarbleStairs = registerBlock(new BlockMarbleStairs());
        blockMarbleSlab = new BlockMarbleSlab(false);
        blockMarbleDoubleSlab = new BlockMarbleSlab(true);
        GameRegistry.registerBlock(
            blockMarbleSlab,
            hellfirepvp.astralsorcery.common.item.block.ItemBlockMarbleSlab.class,
            "BlockMarbleSlab");
        GameRegistry.registerBlock(
            blockMarbleDoubleSlab,
            hellfirepvp.astralsorcery.common.item.block.ItemBlockMarbleSlab.class,
            "BlockMarbleDoubleSlab");

        blockBlackMarble = registerBlockCustomName(new BlockBlackMarble());

        // 1.16: infused wood set
        infusedWood = registerBlockCustomName(new hellfirepvp.astralsorcery.common.block.BlockInfusedWood());
        infusedWoodStairs = registerBlock(new hellfirepvp.astralsorcery.common.block.BlockInfusedWoodStairs());
        infusedWoodSlab = new hellfirepvp.astralsorcery.common.block.BlockInfusedWoodSlab(false);
        infusedWoodDoubleSlab = new hellfirepvp.astralsorcery.common.block.BlockInfusedWoodSlab(true);
        GameRegistry.registerBlock(
            infusedWoodSlab,
            hellfirepvp.astralsorcery.common.item.block.ItemBlockInfusedWoodSlab.class,
            "BlockInfusedWoodSlab");
        GameRegistry.registerBlock(
            infusedWoodDoubleSlab,
            hellfirepvp.astralsorcery.common.item.block.ItemBlockInfusedWoodSlab.class,
            "BlockInfusedWoodDoubleSlab");

        blockVolatileLight = registerBlock(new BlockFlareLight());

        // Mechanics
        blockAltar = registerBlock(new BlockAltar(), ItemBlockAltar.class);

        attunementAltar = registerBlock(new BlockAttunementAltar());

        attunementRelay = registerBlock(new BlockAttunementRelay());

        ritualPedestal = registerBlock(new BlockRitualPedestal(), ItemBlockRitualPedestal.class);

        blockWell = registerBlock(new BlockWell());

        blockIlluminator = registerBlock(new BlockWorldIlluminator());

        blockMachine = registerBlockCustomName(new BlockMachine());

        blockFakeTree = registerBlock(new BlockFakeTree());

        starlightInfuser = registerBlock(new BlockStarlightInfuser());

        ritualLink = registerBlock(new BlockRitualLink());

        treeBeacon = registerBlock(new BlockTreeBeacon());

        translucentBlock = registerBlock(new BlockTranslucentBlock());

        drawingTable = registerBlockCustomName(new BlockMapDrawingTable());

        // celestialOrrery = registerBlock(new BlockCelestialOrrery());
        // queueDefaultItemBlock(celestialOrrery);

        celestialGateway = registerBlock(new BlockCelestialGateway());

        lens = registerBlock(new BlockLens());
        lensPrism = registerBlock(new BlockPrism());

        celestialCrystals = registerBlockCustomName(new BlockCelestialCrystals());

        // Machines&Related
        // stoneMachine = registerBlock(new BlockStoneMachine());
        collectorCrystal = registerBlock(new BlockCollectorCrystal(), ItemCollectorCrystal.class);
        celestialCollectorCrystal = registerBlock(new BlockCelestialCollectorCrystal(), ItemCollectorCrystal.class);

        blockStructural = registerBlockCustomName(new BlockStructural());

    }

    // Called after items are registered.
    // Necessary for blocks that require different models/renders for different metadata values
    public static void initRenderRegistry() {
        // registerBlockRender(blockMarble);
        // registerBlockRender(blockBlackMarble);
        // registerBlockRender(blockAltar);
        // registerBlockRender(customOre);
        // registerBlockRender(customSandOre);
        // registerBlockRender(customFlower);
        // registerBlockRender(blockStructural);
        // registerBlockRender(blockMachine);
    }

    // Tiles
    private static void registerTileEntities() {
        registerTile(TileAltar.class);
        registerTile(TileRitualPedestal.class);
        registerTile(TileCollectorCrystal.class);
        registerTile(TileCelestialCrystals.class);
        registerTile(TileWell.class);
        registerTile(TileIlluminator.class);
        registerTile(TileTelescope.class);
        registerTile(TileGrindstone.class);
        registerTile(TileStructuralConnector.class);
        registerTile(TileFakeTree.class);
        registerTile(TileAttunementAltar.class);
        registerTile(TileStarlightInfuser.class);
        registerTile(TileTreeBeacon.class);
        registerTile(TileRitualLink.class);
        registerTile(TileTranslucent.class);
        registerTile(TileAttunementRelay.class);
        registerTile(TileMapDrawingTable.class);
        // registerTile(TileCelestialOrrery.class);
        registerTile(TileCelestialGateway.class);

        registerTile(TileCrystalLens.class);
        registerTile(TileCrystalPrismLens.class);
    }

    private static <T extends Block> T registerBlock(T block, Class<? extends ItemBlock> itemclass, String name) {
        GameRegistry.registerBlock(block, itemclass, name);
        if (block instanceof BlockDynamicColor) {
            pendingIBlockColorBlocks.add((BlockDynamicColor) block);
        }
        return block;
    }

    private static <T extends Block> T registerBlock(T block, Class<? extends ItemBlock> itemclass) {
        return registerBlock(
            block,
            itemclass,
            block.getClass()
                .getSimpleName());
    }

    private static <T extends Block> T registerBlock(T block) {
        return registerBlock(block, ItemBlock.class);
    }

    private static <T extends Block> T registerBlockCustomName(T block) {
        return registerBlock(block, ItemBlockCustomName.class);
    }

    // private static void registerBlockRender(Block block) {
    // if(block instanceof BlockVariants) {
    // for (Block state : ((BlockVariants) block).getValidStates()) {
    // int meta = ((BlockVariants) block).getMeta();
    // String unlocName = ((BlockVariants) block).getBlockName(state);
    // String name = unlocName + "_" + ((BlockVariants) block).getMetaName(meta);
    // AstralSorcery.proxy.registerVariantName(Item.getItemFromBlock(block), name);
    // AstralSorcery.proxy.registerBlockRender(block, meta, name);
    // }
    // } else {
    // AstralSorcery.proxy.registerVariantName(Item.getItemFromBlock(block), block.getUnlocalizedName());
    // AstralSorcery.proxy.registerBlockRender(block, 0, block.getUnlocalizedName());
    // }
    // }

    private static void registerTile(Class<? extends TileEntity> tile, String name) {
        GameRegistry.registerTileEntity(tile, name);
    }

    private static void registerTile(Class<? extends TileEntity> tile) {
        registerTile(tile, tile.getSimpleName());
    }

}
