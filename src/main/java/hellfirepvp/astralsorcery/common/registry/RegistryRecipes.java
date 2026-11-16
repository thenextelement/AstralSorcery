/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2017
 *
 * This project is licensed under GNU GENERAL PUBLIC LICENSE Version 3.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.registry;

import static hellfirepvp.astralsorcery.common.crafting.altar.AltarRecipeRegistry.*;
import static hellfirepvp.astralsorcery.common.crafting.infusion.InfusionRecipeRegistry.registerInfusionRecipe;
import static hellfirepvp.astralsorcery.common.crafting.infusion.InfusionRecipeRegistry.registerLowConsumptionInfusion;

import java.util.List;

import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.CraftingManager;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraftforge.oredict.RecipeSorter;

import com.google.common.collect.Lists;

import hellfirepvp.astralsorcery.common.block.BlockBlackMarble;
import hellfirepvp.astralsorcery.common.block.BlockCustomOre;
import hellfirepvp.astralsorcery.common.block.BlockCustomSandOre;
import hellfirepvp.astralsorcery.common.block.BlockMarble;
import hellfirepvp.astralsorcery.common.block.BlockMarbleSlab;
import hellfirepvp.astralsorcery.common.crafting.ItemHandle;
import hellfirepvp.astralsorcery.common.crafting.RecipeChangeWandColor;
import hellfirepvp.astralsorcery.common.crafting.ShapedLightProximityRecipe;
import hellfirepvp.astralsorcery.common.crafting.altar.AltarRecipeRegistry;
import hellfirepvp.astralsorcery.common.crafting.altar.recipes.AttunementAltarRecipe;
import hellfirepvp.astralsorcery.common.crafting.altar.recipes.AttunementRecipe;
import hellfirepvp.astralsorcery.common.crafting.altar.recipes.CelestialGatewayRecipe;
import hellfirepvp.astralsorcery.common.crafting.altar.recipes.CollectorCrystalRecipe;
import hellfirepvp.astralsorcery.common.crafting.altar.recipes.ConstellationRecipe;
import hellfirepvp.astralsorcery.common.crafting.altar.recipes.CrystalToolRecipe;
import hellfirepvp.astralsorcery.common.crafting.altar.recipes.DiscoveryRecipe;
import hellfirepvp.astralsorcery.common.crafting.altar.recipes.DrawingTableRecipe;
import hellfirepvp.astralsorcery.common.crafting.altar.recipes.GrindstoneRecipe;
import hellfirepvp.astralsorcery.common.crafting.altar.recipes.LensRecipe;
import hellfirepvp.astralsorcery.common.crafting.altar.recipes.PrismLensRecipe;
import hellfirepvp.astralsorcery.common.crafting.altar.recipes.RecipeRitualPedestal;
import hellfirepvp.astralsorcery.common.crafting.altar.recipes.TelescopeRecipe;
import hellfirepvp.astralsorcery.common.crafting.altar.recipes.TraitRecipe;
import hellfirepvp.astralsorcery.common.crafting.altar.recipes.upgrade.AttunementUpgradeRecipe;
import hellfirepvp.astralsorcery.common.crafting.altar.recipes.upgrade.ConstellationUpgradeRecipe;
import hellfirepvp.astralsorcery.common.crafting.grindstone.CrystalSharpeningRecipe;
import hellfirepvp.astralsorcery.common.crafting.grindstone.CrystalToolSharpeningRecipe;
import hellfirepvp.astralsorcery.common.crafting.grindstone.DustGrindstoneRecipe;
import hellfirepvp.astralsorcery.common.crafting.grindstone.GrindstoneRecipeRegistry;
import hellfirepvp.astralsorcery.common.crafting.grindstone.SwordSharpeningRecipe;
import hellfirepvp.astralsorcery.common.crafting.helper.AccessibleRecipeAdapater;
import hellfirepvp.astralsorcery.common.crafting.helper.ShapedRecipe;
import hellfirepvp.astralsorcery.common.crafting.helper.ShapedRecipeSlot;
import hellfirepvp.astralsorcery.common.crafting.helper.SmeltingRecipe;
import hellfirepvp.astralsorcery.common.crafting.infusion.InfusionRecipeRegistry;
import hellfirepvp.astralsorcery.common.crafting.infusion.recipes.InfusionRecipeChargeTool;
import hellfirepvp.astralsorcery.common.item.ItemColoredLens;
import hellfirepvp.astralsorcery.common.item.ItemCraftingComponent;
import hellfirepvp.astralsorcery.common.lib.BlocksAS;
import hellfirepvp.astralsorcery.common.lib.ItemsAS;
import hellfirepvp.astralsorcery.common.util.ItemUtils;
import hellfirepvp.astralsorcery.common.util.OreDictAlias;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: RegistryRecipes
 * Created by HellFirePvP
 * Date: 31.07.2016 / 10:49
 */
public class RegistryRecipes {

    public static ShapedRecipe rMarbleRuned, rMarbleEngraved, rMarbleChiseled, rMarbleArch, rMarblePillar,
        rMarbleBricks, rMarbleStairs;
    public static ShapedRecipe rBlackMarbleRaw;
    public static ShapedRecipe rBlackMarbleArch, rBlackMarbleBricks, rBlackMarbleChiseled, rBlackMarbleEngraved,
        rBlackMarbleRuned, rBlackMarblePillar, rMarbleSlab;

    // LightProximityRecipes
    public static ShapedRecipe rLPRAltar;
    public static ShapedRecipe rLPRWand;
    public static ShapedRecipe rRJournal;

    public static DiscoveryRecipe rJournal;
    public static DiscoveryRecipe rHandTelescope;
    public static TelescopeRecipe rTelescope;
    public static GrindstoneRecipe rGrindstone;
    public static RecipeRitualPedestal rRitualPedestal;
    public static DiscoveryRecipe rLightwell;
    public static DiscoveryRecipe rSkyResonator;
    public static AttunementRecipe rIlluminator;
    public static DiscoveryRecipe rAttenuationAltarRelay;
    public static AttunementAltarRecipe rAttunementAltar;
    public static ConstellationRecipe rStarlightInfuser;
    public static ConstellationRecipe rTreeBeacon;
    public static ConstellationRecipe rIlluminationWand;
    public static AttunementRecipe rArchitectWand;
    public static AttunementRecipe rExchangeWand;
    public static AttunementRecipe rShiftStar;
    public static ConstellationRecipe rRitualLink;
    public static DiscoveryRecipe rIlluminationPowder;
    public static CelestialGatewayRecipe rCelestialGateway;
    public static DrawingTableRecipe rDrawingTable;
    public static ConstellationRecipe rInfusedGlass;

    public static LensRecipe rLens;
    public static PrismLensRecipe rPrism;
    public static CollectorCrystalRecipe rCollectRock, rCollectCel;

    public static AttunementUpgradeRecipe rAltarUpgradeAttenuation;
    public static ConstellationUpgradeRecipe rAltarUpgradeConstellation;
    public static TraitRecipe rCapeBase;
    public static java.util.Map<hellfirepvp.astralsorcery.common.constellation.IConstellation, hellfirepvp.astralsorcery.common.crafting.altar.recipes.CapeAttunementRecipe> capeCraftingRecipes = new java.util.HashMap<>();
    public static hellfirepvp.astralsorcery.common.crafting.altar.recipes.upgrade.TraitUpgradeRecipe rAltarUpgradeTrait;

    // CraftingComponents
    public static DiscoveryRecipe rCCGlassLens;
    public static ShapedRecipe rCCParchment;
    public static ConstellationRecipe rGlassLensFire, rGlassLensBreak, rGlassLensGrowth, rGlassLensDamage,
        rGlassLensRegeneration, rGlassLensPush, rGlassLensSpectral;

    // Smelting
    public static SmeltingRecipe rSmeltStarmetalOre;
    public static SmeltingRecipe rSmeltAquamarineOre;

    // Tools
    public static CrystalToolRecipe rCToolPick, rCToolShovel, rCToolAxe, rCToolSword;

    public static DiscoveryRecipe rWand;
    public static AttunementRecipe rLinkTool;

    public static void init() {
        initVanillaRecipes();

        initAltarRecipes();

        initInfusionRecipes();

        initGrindstoneRecipes();

        InfusionRecipeRegistry.cacheLocalRecipes();
        AltarRecipeRegistry.cacheLocalRecipes();
    }

    public static void initInfusionRecipes() {
        registerLowConsumptionInfusion(
            ItemCraftingComponent.MetaType.RESO_GEM.asStack(),
            ItemCraftingComponent.MetaType.AQUAMARINE.asStack());
        registerLowConsumptionInfusion(
            ItemCraftingComponent.MetaType.GLASS_LENS.asStack(),
            new ItemStack(Blocks.glass_pane, 1, 0));
        registerLowConsumptionInfusion(new ItemStack(Blocks.clay, 1, 0), new ItemStack(Blocks.sand, 1, 0));
        registerLowConsumptionInfusion(new ItemStack(Blocks.grass, 1, 0), new ItemStack(Blocks.dirt, 1, 0));
        registerLowConsumptionInfusion(new ItemStack(Items.ender_eye, 1, 0), new ItemStack(Items.ender_pearl, 1, 0));
        registerLowConsumptionInfusion(new ItemStack(Items.glowstone_dust, 1, 0), new ItemStack(Items.gunpowder, 1, 0));
        registerLowConsumptionInfusion(new ItemStack(Items.gunpowder, 1, 0), new ItemStack(Items.redstone, 1, 0));
        registerLowConsumptionInfusion(new ItemStack(Items.dye, 4, 15), new ItemStack(Items.bone, 1, 0));
        registerLowConsumptionInfusion(new ItemStack(Items.blaze_powder, 4, 0), new ItemStack(Items.blaze_rod, 1, 0));
        registerLowConsumptionInfusion(new ItemStack(Items.magma_cream, 1, 0), new ItemStack(Items.slime_ball, 1, 0));
        registerLowConsumptionInfusion(new ItemStack(Items.golden_carrot, 1, 0), new ItemStack(Items.carrot, 1, 0));
        registerLowConsumptionInfusion(new ItemStack(Items.speckled_melon, 1, 0), new ItemStack(Items.melon, 1, 0));
        registerLowConsumptionInfusion(new ItemStack(Items.iron_ingot, 2, 0), new ItemStack(Blocks.iron_ore, 1, 0));
        registerLowConsumptionInfusion(new ItemStack(Items.gold_ingot, 2, 0), new ItemStack(Blocks.gold_ore, 1, 0));
        registerLowConsumptionInfusion(new ItemStack(Blocks.lapis_block, 1, 0), new ItemStack(Blocks.lapis_ore, 1, 0));
        registerLowConsumptionInfusion(
            new ItemStack(Blocks.redstone_block, 1, 0),
            new ItemStack(Blocks.redstone_ore, 1, 0));
        registerLowConsumptionInfusion(new ItemStack(Items.diamond, 4, 0), new ItemStack(Blocks.diamond_ore, 1, 0));
        registerLowConsumptionInfusion(new ItemStack(Items.emerald, 4, 0), new ItemStack(Blocks.emerald_ore, 1, 0));
        registerLowConsumptionInfusion(new ItemStack(Blocks.ice, 1, 0), new ItemStack(Blocks.glass, 1, 0));

        registerInfusionRecipe(new InfusionRecipeChargeTool(ItemsAS.chargedCrystalAxe));
        registerInfusionRecipe(new InfusionRecipeChargeTool(ItemsAS.chargedCrystalPickaxe));
        registerInfusionRecipe(new InfusionRecipeChargeTool(ItemsAS.chargedCrystalShovel));
        registerInfusionRecipe(new InfusionRecipeChargeTool(ItemsAS.chargedCrystalSword));
    }

    // ---- Grindstone (backported from 1.12.2-1.8.5)

    private static void initGrindstoneRecipes() {
        GrindstoneRecipeRegistry.registerGrindstoneRecipe(new CrystalToolSharpeningRecipe(1));
        GrindstoneRecipeRegistry.registerGrindstoneRecipe(new CrystalSharpeningRecipe(1));
        GrindstoneRecipeRegistry.registerGrindstoneRecipe(new SwordSharpeningRecipe());

        GrindstoneRecipeRegistry.registerGrindstoneRecipe(
            ItemCraftingComponent.MetaType.STARMETAL_INGOT.asStack(),
            ItemCraftingComponent.MetaType.STARDUST.asStack(),
            20);
    }

    /** ore* -> dust* recipes for every ore dictionary pair; runs after all mods registered their ores. */
    public static void initGrindstoneOreRecipes() {
        String srcPrefix = "ore";
        String dstPrefix = "dust";

        for (String oreDict : OreDictionary.getOreNames()) {
            if (oreDict.startsWith(srcPrefix)) {
                String suffix = oreDict.substring(srcPrefix.length());
                attemptRegisterGrindstoneRecipe(oreDict, dstPrefix + suffix, 0.85F);
            }
        }
        // cache after the ore recipes so /mt reload restores them too
        GrindstoneRecipeRegistry.cacheLocalFallback();
    }

    private static void attemptRegisterGrindstoneRecipe(String nameIn, String nameOut, float doubleChance) {
        boolean multi = nameIn.endsWith("Redstone");

        List<ItemStack> inputs = new java.util.ArrayList<>(OreDictionary.getOres(nameIn));
        List<ItemStack> outputs = OreDictionary.getOres(nameOut);
        ItemStack output = outputs.isEmpty() ? null : outputs.get(0);
        if (inputs.isEmpty() || output == null || output.getItem() == null) return;
        if (output.getItemDamage() == OreDictionary.WILDCARD_VALUE) {
            List<ItemStack> st = new java.util.ArrayList<>();
            output.getItem()
                .getSubItems(
                    output.getItem(),
                    output.getItem()
                        .getCreativeTab(),
                    st);
            output = st.isEmpty() ? new ItemStack(output.getItem(), output.stackSize, 0) : st.get(0);
        }
        output = ItemUtils.copyStackWithSize(output, output.stackSize);
        if (multi) {
            output.stackSize = output.stackSize * 4;
        }
        GrindstoneRecipeRegistry
            .registerGrindstoneRecipe(new DustGrindstoneRecipe(new ItemHandle(inputs), output, 12, doubleChance));
    }

    public static void initVanillaRecipes() {
        RecipeSorter.register(
            "LightProximityCrafting",
            ShapedLightProximityRecipe.class,
            RecipeSorter.Category.SHAPED,
            "after:minecraft:shaped");
        RecipeSorter.register(
            "ShapedRecipeAdapter",
            AccessibleRecipeAdapater.class,
            RecipeSorter.Category.SHAPED,
            "after:minecraft:shaped");
        RecipeSorter.register(
            "RecipeChangeIlluminationWandColor",
            RecipeChangeWandColor.class,
            RecipeSorter.Category.SHAPELESS,
            "after:minecraft:shapeless");

        CraftingManager manager = CraftingManager.getInstance();

        manager.getRecipeList()
            .add(new RecipeChangeWandColor());

        rLPRAltar = new ShapedRecipe(BlocksAS.blockAltar)
            .addPart(BlockBlackMarble.BlackMarbleBlockType.RAW.asStack(), ShapedRecipeSlot.UPPER_CENTER)
            .addPart(
                OreDictAlias.BLOCK_MARBLE,
                ShapedRecipeSlot.UPPER_LEFT,
                ShapedRecipeSlot.LEFT,
                ShapedRecipeSlot.LOWER_LEFT,
                ShapedRecipeSlot.UPPER_RIGHT,
                ShapedRecipeSlot.RIGHT,
                ShapedRecipeSlot.LOWER_RIGHT)
            .addPart(OreDictAlias.BLOCK_CRAFTING_TABLE, ShapedRecipeSlot.CENTER);
        rLPRWand = new ShapedRecipe(ItemsAS.wand)
            .addPart(
                ItemCraftingComponent.MetaType.AQUAMARINE.asStack(),
                ShapedRecipeSlot.UPPER_CENTER,
                ShapedRecipeSlot.RIGHT)
            .addPart(OreDictAlias.ITEM_ENDERPEARL, ShapedRecipeSlot.UPPER_RIGHT)
            .addPart(OreDictAlias.BLOCK_MARBLE, ShapedRecipeSlot.CENTER, ShapedRecipeSlot.LOWER_LEFT);
        rRJournal = new ShapedRecipe(ItemsAS.journal)
            .addPart(ItemCraftingComponent.MetaType.PARCHMENT.asStack(), ShapedRecipeSlot.UPPER_CENTER)
            .addPart(Items.book, ShapedRecipeSlot.CENTER)
            .addPart(
                ItemCraftingComponent.MetaType.AQUAMARINE.asStack(),
                ShapedRecipeSlot.LEFT,
                ShapedRecipeSlot.RIGHT,
                ShapedRecipeSlot.LOWER_CENTER);
        rCCParchment = new ShapedRecipe(
            ItemUtils.copyStackWithSize(ItemCraftingComponent.MetaType.PARCHMENT.asStack(), 4))
                .addPart(ItemCraftingComponent.MetaType.AQUAMARINE.asStack(), ShapedRecipeSlot.CENTER)
                .addPart(
                    Items.paper,
                    ShapedRecipeSlot.UPPER_CENTER,
                    ShapedRecipeSlot.LOWER_CENTER,
                    ShapedRecipeSlot.LEFT,
                    ShapedRecipeSlot.RIGHT);

        rBlackMarbleRaw = new ShapedRecipe(
            new ItemStack(BlocksAS.blockBlackMarble, 8, BlockBlackMarble.BlackMarbleBlockType.RAW.ordinal()))
                .addPart(OreDictAlias.BLOCK_MARBLE, ShapedRecipeSlot.values())
                .addPart(Items.coal, ShapedRecipeSlot.CENTER);

        rMarbleEngraved = new ShapedRecipe(
            new ItemStack(BlocksAS.blockMarble, 5, BlockMarble.MarbleBlockType.ENGRAVED.ordinal()))
                .addPart(
                    OreDictAlias.BLOCK_MARBLE,
                    ShapedRecipeSlot.UPPER_CENTER,
                    ShapedRecipeSlot.LEFT,
                    ShapedRecipeSlot.RIGHT,
                    ShapedRecipeSlot.LOWER_CENTER)
                .addPart(BlockMarble.MarbleBlockType.CHISELED.asStack(), ShapedRecipeSlot.CENTER);
        rMarbleRuned = new ShapedRecipe(
            new ItemStack(BlocksAS.blockMarble, 3, BlockMarble.MarbleBlockType.RUNED.ordinal()))
                .addPart(OreDictAlias.BLOCK_MARBLE, ShapedRecipeSlot.UPPER_LEFT, ShapedRecipeSlot.UPPER_RIGHT)
                .addPart(BlockMarble.MarbleBlockType.CHISELED.asStack(), ShapedRecipeSlot.UPPER_CENTER);
        rMarbleChiseled = new ShapedRecipe(
            new ItemStack(BlocksAS.blockMarble, 4, BlockMarble.MarbleBlockType.CHISELED.ordinal())).addPart(
                OreDictAlias.BLOCK_MARBLE,
                ShapedRecipeSlot.UPPER_CENTER,
                ShapedRecipeSlot.LEFT,
                ShapedRecipeSlot.RIGHT,
                ShapedRecipeSlot.LOWER_CENTER);
        rMarbleArch = new ShapedRecipe(
            new ItemStack(BlocksAS.blockMarble, 3, BlockMarble.MarbleBlockType.ARCH.ordinal())).addPart(
                OreDictAlias.BLOCK_MARBLE,
                ShapedRecipeSlot.UPPER_LEFT,
                ShapedRecipeSlot.UPPER_CENTER,
                ShapedRecipeSlot.UPPER_RIGHT);
        rMarblePillar = new ShapedRecipe(
            new ItemStack(BlocksAS.blockMarble, 2, BlockMarble.MarbleBlockType.PILLAR.ordinal()))
                .addPart(OreDictAlias.BLOCK_MARBLE, ShapedRecipeSlot.UPPER_LEFT, ShapedRecipeSlot.LEFT);
        rMarbleBricks = new ShapedRecipe(
            new ItemStack(BlocksAS.blockMarble, 4, BlockMarble.MarbleBlockType.BRICKS.ordinal())).addPart(
                OreDictAlias.BLOCK_MARBLE,
                ShapedRecipeSlot.UPPER_LEFT,
                ShapedRecipeSlot.UPPER_CENTER,
                ShapedRecipeSlot.LEFT,
                ShapedRecipeSlot.CENTER);
        rMarbleStairs = new ShapedRecipe(new ItemStack(BlocksAS.blockMarbleStairs, 4)).addPart(
            OreDictAlias.BLOCK_MARBLE,
            ShapedRecipeSlot.UPPER_LEFT,
            ShapedRecipeSlot.LEFT,
            ShapedRecipeSlot.CENTER,
            ShapedRecipeSlot.LOWER_LEFT,
            ShapedRecipeSlot.LOWER_CENTER,
            ShapedRecipeSlot.LOWER_RIGHT);

        ShapedRecipe[] black = buildBlackMarbleRecipes();
        rBlackMarbleArch = black[0];
        rBlackMarbleBricks = black[1];
        rBlackMarbleChiseled = black[2];
        rBlackMarbleEngraved = black[3];
        rBlackMarbleRuned = black[4];
        rBlackMarblePillar = black[5];
        rMarbleSlab = new ShapedRecipe(
            new ItemStack(BlocksAS.blockMarbleSlab, 6, BlockMarbleSlab.EnumType.BRICKS.ordinal())).addPart(
                BlockMarble.MarbleBlockType.BRICKS.asStack(),
                ShapedRecipeSlot.UPPER_LEFT,
                ShapedRecipeSlot.UPPER_CENTER,
                ShapedRecipeSlot.UPPER_RIGHT);

        rSmeltStarmetalOre = new SmeltingRecipe(ItemCraftingComponent.MetaType.STARMETAL_INGOT.asStack())
            .setInput(new ItemStack(BlocksAS.customOre, 1, BlockCustomOre.OreType.STARMETAL.ordinal()))
            .setExp(2F);

        rSmeltAquamarineOre = new SmeltingRecipe(
            ItemUtils.copyStackWithSize(ItemCraftingComponent.MetaType.AQUAMARINE.asStack(), 3))
                .setInput(new ItemStack(BlocksAS.customSandOre, 1, BlockCustomSandOre.OreType.AQUAMARINE.ordinal()))
                .setExp(1F);

        addRecipe(manager, rLPRAltar.makeLightProximityRecipe());
        addRecipe(manager, rLPRWand.makeLightProximityRecipe());
        addRecipe(manager, rRJournal.make());
        addRecipe(manager, rCCParchment.make());

        addRecipe(manager, rBlackMarbleRaw.make());
        addRecipe(manager, rMarbleArch.make());
        addRecipe(manager, rMarblePillar.make());
        addRecipe(manager, rMarbleRuned.make());
        addRecipe(manager, rMarbleEngraved.make());
        addRecipe(manager, rMarbleChiseled.make());
        addRecipe(manager, rMarbleBricks.make());
        addRecipe(manager, rMarbleStairs.make());
        addRecipe(manager, rMarbleSlab.make());
        for (ShapedRecipe r : black) {
            addRecipe(manager, r.make());
        }

        rSmeltStarmetalOre.register();
        rSmeltAquamarineOre.register();
    }

    /** 1.12.2-1.8.5 Mantle of the Stars: base mantle + one attunement recipe per non-minor constellation. */
    private static void initMantleRecipes() {
        rCapeBase = registerTraitRecipe(
            new ShapedRecipe(new ItemStack(ItemsAS.armorImbuedCape))
                .addPart(net.minecraft.init.Items.leather_chestplate, ShapedRecipeSlot.CENTER)
                .addPart(ItemHandle.getCrystalVariant(false, false), ShapedRecipeSlot.UPPER_CENTER)
                .addPart(
                    ItemsAS.illuminationPowder,
                    ShapedRecipeSlot.LEFT,
                    ShapedRecipeSlot.LOWER_LEFT,
                    ShapedRecipeSlot.RIGHT,
                    ShapedRecipeSlot.LOWER_RIGHT));
        rCapeBase.setInnerTraitItem(
            ItemCraftingComponent.MetaType.RESO_GEM.asStack(),
            TraitRecipe.TraitRecipeSlot.LEFT_CENTER,
            TraitRecipe.TraitRecipeSlot.RIGHT_CENTER);
        rCapeBase.setCstItem(
            ItemCraftingComponent.MetaType.RESO_GEM.asStack(),
            ConstellationRecipe.ConstellationAtlarSlot.UP_LEFT_LEFT,
            ConstellationRecipe.ConstellationAtlarSlot.UP_RIGHT_RIGHT);
        rCapeBase.setCstItem(
            ItemCraftingComponent.MetaType.STARDUST.asStack(),
            ConstellationRecipe.ConstellationAtlarSlot.DOWN_LEFT_LEFT,
            ConstellationRecipe.ConstellationAtlarSlot.DOWN_RIGHT_RIGHT);
        rCapeBase.setAttItem(
            ItemCraftingComponent.MetaType.STARDUST.asStack(),
            AttunementRecipe.AttunementAltarSlot.LOWER_LEFT,
            AttunementRecipe.AttunementAltarSlot.LOWER_RIGHT);
        rCapeBase.addOuterTraitItem(net.minecraft.init.Items.feather)
            .addOuterTraitItem(net.minecraft.init.Items.ender_pearl)
            .addOuterTraitItem(ItemCraftingComponent.MetaType.STARDUST.asStack())
            .addOuterTraitItem(ItemCraftingComponent.MetaType.STARMETAL_INGOT.asStack());

        for (hellfirepvp.astralsorcery.common.constellation.IConstellation c : hellfirepvp.astralsorcery.common.constellation.ConstellationRegistry
            .getAllConstellations()) {
            if (c instanceof hellfirepvp.astralsorcery.common.constellation.IMinorConstellation) continue;
            List<ItemHandle> signature = c.getConstellationSignatureItems();
            if (signature.isEmpty()) continue;
            ItemHandle first = signature.get(0);
            hellfirepvp.astralsorcery.common.crafting.altar.recipes.CapeAttunementRecipe recipe = new hellfirepvp.astralsorcery.common.crafting.altar.recipes.CapeAttunementRecipe(
                c,
                new ShapedRecipe(new ItemStack(ItemsAS.armorImbuedCape))
                    .addPart(ItemsAS.armorImbuedCape, ShapedRecipeSlot.CENTER)
                    .addPart(
                        first,
                        ShapedRecipeSlot.UPPER_CENTER,
                        ShapedRecipeSlot.LEFT,
                        ShapedRecipeSlot.RIGHT,
                        ShapedRecipeSlot.LOWER_CENTER));
            for (ItemHandle sig : signature) {
                recipe.addOuterTraitItem(sig);
            }
            recipe.setInnerTraitItem(
                ItemCraftingComponent.MetaType.STARDUST.asStack(),
                TraitRecipe.TraitRecipeSlot.values());
            registerAltarRecipe(recipe);
            capeCraftingRecipes.put(c, recipe);
        }
    }

    /** Sooty marble variants (1.12.2-1.8.5): arch, bricks, chiseled, engraved, runed, pillar. */
    private static ShapedRecipe[] buildBlackMarbleRecipes() {
        ItemStack raw = BlockBlackMarble.BlackMarbleBlockType.RAW.asStack();
        ItemStack chiseled = BlockBlackMarble.BlackMarbleBlockType.CHISELED.asStack();
        return new ShapedRecipe[] {
            new ShapedRecipe(blackMarble(BlockBlackMarble.BlackMarbleBlockType.ARCH, 3))
                .addPart(raw, ShapedRecipeSlot.UPPER_LEFT, ShapedRecipeSlot.UPPER_CENTER, ShapedRecipeSlot.UPPER_RIGHT),
            new ShapedRecipe(blackMarble(BlockBlackMarble.BlackMarbleBlockType.BRICKS, 4)).addPart(
                raw,
                ShapedRecipeSlot.UPPER_LEFT,
                ShapedRecipeSlot.UPPER_CENTER,
                ShapedRecipeSlot.LEFT,
                ShapedRecipeSlot.CENTER),
            new ShapedRecipe(blackMarble(BlockBlackMarble.BlackMarbleBlockType.CHISELED, 4)).addPart(
                raw,
                ShapedRecipeSlot.UPPER_CENTER,
                ShapedRecipeSlot.LEFT,
                ShapedRecipeSlot.RIGHT,
                ShapedRecipeSlot.LOWER_CENTER),
            new ShapedRecipe(blackMarble(BlockBlackMarble.BlackMarbleBlockType.ENGRAVED, 5))
                .addPart(
                    raw,
                    ShapedRecipeSlot.UPPER_CENTER,
                    ShapedRecipeSlot.LEFT,
                    ShapedRecipeSlot.RIGHT,
                    ShapedRecipeSlot.LOWER_CENTER)
                .addPart(chiseled, ShapedRecipeSlot.CENTER),
            new ShapedRecipe(blackMarble(BlockBlackMarble.BlackMarbleBlockType.RUNED, 3))
                .addPart(raw, ShapedRecipeSlot.UPPER_LEFT, ShapedRecipeSlot.UPPER_RIGHT)
                .addPart(chiseled, ShapedRecipeSlot.UPPER_CENTER),
            new ShapedRecipe(blackMarble(BlockBlackMarble.BlackMarbleBlockType.PILLAR, 2))
                .addPart(raw, ShapedRecipeSlot.UPPER_LEFT, ShapedRecipeSlot.LEFT) };
    }

    private static ItemStack blackMarble(BlockBlackMarble.BlackMarbleBlockType type, int amount) {
        return new ItemStack(BlocksAS.blockBlackMarble, amount, type.getMeta());
    }

    @SuppressWarnings("unchecked")
    /**
     * 1.16 infused wood: everything is cut from infused wood planks at the luminous crafting table (40 ticks, 100
     * starlight each); vibrant infused wood comes from the starlight infuser.
     */
    private static void initInfusedWoodRecipes() {
        ItemStack planks = hellfirepvp.astralsorcery.common.block.BlockInfusedWood.WoodType.PLANKS.asStack();
        DiscoveryRecipe r;
        r = registerDiscoveryRecipe(
            new ShapedRecipe(hellfirepvp.astralsorcery.common.block.BlockInfusedWood.WoodType.PLANKS.asStack(4))
                .addPart(
                    hellfirepvp.astralsorcery.common.block.BlockInfusedWood.WoodType.RAW.asStack(),
                    ShapedRecipeSlot.CENTER));
        r.setPassiveStarlightRequirement(100);
        r = registerDiscoveryRecipe(
            new ShapedRecipe(hellfirepvp.astralsorcery.common.block.BlockInfusedWood.WoodType.ARCH.asStack(2))
                .addPart(planks, ShapedRecipeSlot.LEFT, ShapedRecipeSlot.CENTER));
        r.setPassiveStarlightRequirement(100);
        r = registerDiscoveryRecipe(
            new ShapedRecipe(hellfirepvp.astralsorcery.common.block.BlockInfusedWood.WoodType.COLUMN.asStack(2))
                .addPart(planks, ShapedRecipeSlot.UPPER_CENTER, ShapedRecipeSlot.CENTER));
        r.setPassiveStarlightRequirement(100);
        r = registerDiscoveryRecipe(
            new ShapedRecipe(hellfirepvp.astralsorcery.common.block.BlockInfusedWood.WoodType.ENGRAVED.asStack(4))
                .addPart(
                    planks,
                    ShapedRecipeSlot.UPPER_CENTER,
                    ShapedRecipeSlot.LEFT,
                    ShapedRecipeSlot.RIGHT,
                    ShapedRecipeSlot.LOWER_CENTER));
        r.setPassiveStarlightRequirement(100);
        r = registerDiscoveryRecipe(
            new ShapedRecipe(hellfirepvp.astralsorcery.common.block.BlockInfusedWood.WoodType.ENRICHED.asStack(4))
                .addPart(
                    planks,
                    ShapedRecipeSlot.UPPER_CENTER,
                    ShapedRecipeSlot.LEFT,
                    ShapedRecipeSlot.RIGHT,
                    ShapedRecipeSlot.LOWER_CENTER)
                .addPart(ItemCraftingComponent.MetaType.AQUAMARINE.asStack(), ShapedRecipeSlot.CENTER));
        r.setPassiveStarlightRequirement(100);
        r = registerDiscoveryRecipe(
            new ShapedRecipe(new ItemStack(BlocksAS.infusedWoodSlab, 6, 0))
                .addPart(planks, ShapedRecipeSlot.LEFT, ShapedRecipeSlot.CENTER, ShapedRecipeSlot.RIGHT));
        r.setPassiveStarlightRequirement(100);
        r = registerDiscoveryRecipe(
            new ShapedRecipe(new ItemStack(BlocksAS.infusedWoodStairs, 8)).addPart(
                planks,
                ShapedRecipeSlot.UPPER_LEFT,
                ShapedRecipeSlot.LEFT,
                ShapedRecipeSlot.CENTER,
                ShapedRecipeSlot.LOWER_LEFT,
                ShapedRecipeSlot.LOWER_CENTER,
                ShapedRecipeSlot.LOWER_RIGHT));
        r.setPassiveStarlightRequirement(100);
        hellfirepvp.astralsorcery.common.crafting.infusion.InfusionRecipeRegistry.registerBasicInfusion(
            hellfirepvp.astralsorcery.common.block.BlockInfusedWood.WoodType.INFUSED.asStack(),
            hellfirepvp.astralsorcery.common.block.BlockInfusedWood.WoodType.RAW.asStack());
    }

    private static void addRecipe(CraftingManager manager, net.minecraft.item.crafting.IRecipe recipe) {
        manager.getRecipeList()
            .add(recipe);
    }

    public static void initAltarRecipes() {
        rTelescope = registerAltarRecipe(new TelescopeRecipe());
        rGrindstone = registerAltarRecipe(new GrindstoneRecipe());
        rGrindstone.setPassiveStarlightRequirement(150);

        rRitualPedestal = registerAltarRecipe(new RecipeRitualPedestal());

        rLens = registerAltarRecipe(new LensRecipe());
        rLens.setPassiveStarlightRequirement(1000);

        rPrism = registerAltarRecipe(new PrismLensRecipe());

        rCollectRock = registerAltarRecipe(new CollectorCrystalRecipe(false));
        rCollectCel = registerAltarRecipe(new CollectorCrystalRecipe(true));

        rAttunementAltar = registerAltarRecipe(new AttunementAltarRecipe());

        rAltarUpgradeAttenuation = registerAltarRecipe(new AttunementUpgradeRecipe());
        rAltarUpgradeConstellation = registerAltarRecipe(new ConstellationUpgradeRecipe());
        rAltarUpgradeTrait = registerAltarRecipe(
            new hellfirepvp.astralsorcery.common.crafting.altar.recipes.upgrade.TraitUpgradeRecipe());

        initMantleRecipes();

        DiscoveryRecipe dr = registerDiscoveryRecipe(rCCParchment);
        dr.setPassiveStarlightRequirement(50);

        rCelestialGateway = registerAltarRecipe(new CelestialGatewayRecipe());
        rDrawingTable = registerAltarRecipe(new DrawingTableRecipe());

        List<ItemStack> applicable = Lists.newArrayList();
        for (ItemColoredLens.ColorType type : ItemColoredLens.ColorType.values()) {
            applicable.add(type.asStack());
        }
        rInfusedGlass = registerConstellationRecipe(
            new ShapedRecipe(ItemsAS.infusedGlass)
                .addPart(
                    ItemCraftingComponent.MetaType.GLASS_LENS.asStack(),
                    ShapedRecipeSlot.LEFT,
                    ShapedRecipeSlot.RIGHT)
                .addPart(new ItemHandle(applicable), ShapedRecipeSlot.CENTER));
        rInfusedGlass.setAttItem(
            ItemCraftingComponent.MetaType.RESO_GEM.asStack(),
            AttunementRecipe.AttunementAltarSlot.values());
        rInfusedGlass.setCstItem(
            ItemCraftingComponent.MetaType.STARDUST.asStack(),
            ConstellationRecipe.ConstellationAtlarSlot.UP_LEFT_LEFT,
            ConstellationRecipe.ConstellationAtlarSlot.UP_RIGHT_RIGHT,
            ConstellationRecipe.ConstellationAtlarSlot.DOWN_LEFT_LEFT,
            ConstellationRecipe.ConstellationAtlarSlot.DOWN_RIGHT_RIGHT);

        rGlassLensSpectral = registerConstellationRecipe(
            new ShapedRecipe(ItemColoredLens.ColorType.SPECTRAL.asStack())
                .addPart(ItemCraftingComponent.MetaType.GLASS_LENS.asStack(), ShapedRecipeSlot.CENTER)
                .addPart(ItemsAS.illuminationPowder, ShapedRecipeSlot.LEFT, ShapedRecipeSlot.RIGHT)
                .addPart(
                    ItemCraftingComponent.MetaType.RESO_GEM.asStack(),
                    ShapedRecipeSlot.UPPER_CENTER,
                    ShapedRecipeSlot.LOWER_CENTER));
        rGlassLensSpectral.setAttItem(
            ItemCraftingComponent.MetaType.STARDUST.asStack(),
            AttunementRecipe.AttunementAltarSlot.values());

        initInfusedWoodRecipes();

        rIlluminationPowder = registerDiscoveryRecipe(
            new ShapedRecipe(new ItemStack(ItemsAS.illuminationPowder, 16))
                .addPart(
                    OreDictAlias.ITEM_GLOWSTONE_DUST,
                    ShapedRecipeSlot.UPPER_CENTER,
                    ShapedRecipeSlot.LEFT,
                    ShapedRecipeSlot.RIGHT,
                    ShapedRecipeSlot.LOWER_CENTER)
                .addPart(ItemCraftingComponent.MetaType.AQUAMARINE.asStack(), ShapedRecipeSlot.CENTER));
        rIlluminationPowder.setPassiveStarlightRequirement(200);

        rRitualLink = registerConstellationRecipe(
            new ShapedRecipe(new ItemStack(BlocksAS.ritualLink, 2))
                .addPart(OreDictAlias.ITEM_GOLD_NUGGET, ShapedRecipeSlot.UPPER_RIGHT, ShapedRecipeSlot.UPPER_LEFT)
                .addPart(OreDictAlias.ITEM_GOLD_INGOT, ShapedRecipeSlot.UPPER_CENTER)
                .addPart(
                    ItemCraftingComponent.MetaType.GLASS_LENS.asStack(),
                    ShapedRecipeSlot.LEFT,
                    ShapedRecipeSlot.RIGHT)
                .addPart(ItemCraftingComponent.MetaType.STARDUST.asStack(), ShapedRecipeSlot.LOWER_CENTER)
                .addPart(ItemCraftingComponent.MetaType.RESO_GEM.asStack(), ShapedRecipeSlot.CENTER)
                .addPart(
                    OreDictAlias.BLOCK_GLASS_PANE_NOCOLOR,
                    ShapedRecipeSlot.LOWER_LEFT,
                    ShapedRecipeSlot.LOWER_RIGHT));
        rRitualLink.setCstItem(
            OreDictAlias.ITEM_GOLD_NUGGET,
            ConstellationRecipe.ConstellationAtlarSlot.UP_UP_LEFT,
            ConstellationRecipe.ConstellationAtlarSlot.UP_UP_RIGHT);
        rRitualLink.setCstItem(
            OreDictAlias.BLOCK_GLASS_PANE_NOCOLOR,
            ConstellationRecipe.ConstellationAtlarSlot.DOWN_DOWN_LEFT,
            ConstellationRecipe.ConstellationAtlarSlot.DOWN_DOWN_RIGHT);
        rRitualLink.setPassiveStarlightRequirement(2600);

        rArchitectWand = registerAttenuationRecipe(
            new ShapedRecipe(ItemsAS.architectWand)
                .addPart(OreDictAlias.ITEM_DYE_PURPLE, ShapedRecipeSlot.LEFT, ShapedRecipeSlot.UPPER_RIGHT)
                .addPart(
                    ItemCraftingComponent.MetaType.STARDUST.asStack(),
                    ShapedRecipeSlot.UPPER_CENTER,
                    ShapedRecipeSlot.RIGHT)
                .addPart(
                    BlockMarble.MarbleBlockType.RUNED.asStack(),
                    ShapedRecipeSlot.CENTER,
                    ShapedRecipeSlot.LOWER_LEFT));
        rArchitectWand
            .setAttItem(BlockMarble.MarbleBlockType.RUNED.asStack(), AttunementRecipe.AttunementAltarSlot.LOWER_LEFT);
        rArchitectWand.setPassiveStarlightRequirement(1600);

        rExchangeWand = registerAttenuationRecipe(
            new ShapedRecipe(ItemsAS.exchangeWand)
                .addPart(
                    BlockMarble.MarbleBlockType.RUNED.asStack(),
                    ShapedRecipeSlot.LOWER_LEFT,
                    ShapedRecipeSlot.CENTER)
                .addPart(ItemCraftingComponent.MetaType.STARDUST.asStack(), ShapedRecipeSlot.UPPER_CENTER)
                .addPart(OreDictAlias.ITEM_DIAMOND, ShapedRecipeSlot.UPPER_RIGHT, ShapedRecipeSlot.LEFT));
        rExchangeWand
            .setAttItem(BlockMarble.MarbleBlockType.RUNED.asStack(), AttunementRecipe.AttunementAltarSlot.LOWER_LEFT);
        rExchangeWand.setPassiveStarlightRequirement(1600);

        rShiftStar = registerAttenuationRecipe(
            new ShapedRecipe(ItemsAS.shiftingStar)
                .addPart(ItemsAS.illuminationPowder, ShapedRecipeSlot.LEFT, ShapedRecipeSlot.RIGHT)
                .addPart(
                    BlockMarble.MarbleBlockType.RUNED.asStack(),
                    ShapedRecipeSlot.UPPER_RIGHT,
                    ShapedRecipeSlot.LOWER_RIGHT,
                    ShapedRecipeSlot.UPPER_LEFT,
                    ShapedRecipeSlot.LOWER_LEFT)
                .addPart(BlocksAS.fluidLiquidStarlight, ShapedRecipeSlot.CENTER)
                .addPart(
                    ItemCraftingComponent.MetaType.STARDUST.asStack(),
                    ShapedRecipeSlot.UPPER_CENTER,
                    ShapedRecipeSlot.LOWER_CENTER));
        rShiftStar.setAttItem(
            ItemCraftingComponent.MetaType.AQUAMARINE.asStack(),
            AttunementRecipe.AttunementAltarSlot.values());

        rIlluminationWand = registerConstellationRecipe(
            new ShapedRecipe(ItemsAS.illuminationWand)
                .addPart(ItemCraftingComponent.MetaType.RESO_GEM.asStack(), ShapedRecipeSlot.UPPER_RIGHT)
                .addPart(ItemCraftingComponent.MetaType.STARDUST.asStack(), ShapedRecipeSlot.UPPER_CENTER)
                .addPart(ItemHandle.getCrystalVariant(false, false), ShapedRecipeSlot.RIGHT)
                .addPart(
                    BlockMarble.MarbleBlockType.RUNED.asStack(),
                    ShapedRecipeSlot.CENTER,
                    ShapedRecipeSlot.LOWER_LEFT));
        rIlluminationWand.setCstItem(
            ItemHandle.getCrystalVariant(false, false),
            ConstellationRecipe.ConstellationAtlarSlot.UP_UP_RIGHT);
        rIlluminationWand.setCstItem(
            ItemCraftingComponent.MetaType.STARDUST.asStack(),
            ConstellationRecipe.ConstellationAtlarSlot.UP_RIGHT_RIGHT);
        rIlluminationWand.setAttItem(ItemsAS.illuminationPowder, AttunementRecipe.AttunementAltarSlot.LOWER_LEFT);

        rSkyResonator = registerDiscoveryRecipe(
            new ShapedRecipe(ItemsAS.skyResonator)
                .addPart(ItemCraftingComponent.MetaType.AQUAMARINE.asStack(), ShapedRecipeSlot.UPPER_CENTER)
                .addPart(BlockMarble.MarbleBlockType.RAW.asStack(), ShapedRecipeSlot.LEFT, ShapedRecipeSlot.RIGHT)
                .addPart(BlocksAS.fluidLiquidStarlight, ShapedRecipeSlot.CENTER)
                .addPart(OreDictAlias.ITEM_GOLD_INGOT, ShapedRecipeSlot.LOWER_CENTER));
        rSkyResonator.setPassiveStarlightRequirement(100);

        rTreeBeacon = registerConstellationRecipe(
            new ShapedRecipe(BlocksAS.treeBeacon)
                .addPart(
                    OreDictAlias.BLOCK_LEAVES,
                    ShapedRecipeSlot.LEFT,
                    ShapedRecipeSlot.RIGHT,
                    ShapedRecipeSlot.UPPER_LEFT,
                    ShapedRecipeSlot.UPPER_RIGHT,
                    ShapedRecipeSlot.LOWER_LEFT,
                    ShapedRecipeSlot.LOWER_RIGHT)
                .addPart(OreDictAlias.BLOCK_SAPLING, ShapedRecipeSlot.CENTER)
                .addPart(BlocksAS.fluidLiquidStarlight, ShapedRecipeSlot.LOWER_CENTER)
                .addPart(ItemCraftingComponent.MetaType.RESO_GEM.asStack(), ShapedRecipeSlot.UPPER_CENTER));
        rTreeBeacon.setAttItem(
            BlockMarble.MarbleBlockType.RUNED.asStack(),
            AttunementRecipe.AttunementAltarSlot.LOWER_LEFT,
            AttunementRecipe.AttunementAltarSlot.LOWER_RIGHT);
        rTreeBeacon.setCstItem(
            BlockMarble.MarbleBlockType.RUNED.asStack(),
            ConstellationRecipe.ConstellationAtlarSlot.DOWN_DOWN_LEFT,
            ConstellationRecipe.ConstellationAtlarSlot.DOWN_DOWN_RIGHT);
        rTreeBeacon.setPassiveStarlightRequirement(2000);

        rStarlightInfuser = registerConstellationRecipe(
            new ShapedRecipe(BlocksAS.starlightInfuser)
                .addPart(
                    ItemCraftingComponent.MetaType.AQUAMARINE.asStack(),
                    ShapedRecipeSlot.LEFT,
                    ShapedRecipeSlot.RIGHT)
                .addPart(OreDictAlias.ITEM_GOLD_INGOT, ShapedRecipeSlot.UPPER_LEFT, ShapedRecipeSlot.UPPER_RIGHT)
                .addPart(ItemCraftingComponent.MetaType.STARMETAL_INGOT.asStack(), ShapedRecipeSlot.UPPER_CENTER)
                .addPart(BlockMarble.MarbleBlockType.RUNED.asStack(), ShapedRecipeSlot.LOWER_CENTER)
                .addPart(
                    BlockMarble.MarbleBlockType.CHISELED.asStack(),
                    ShapedRecipeSlot.LOWER_LEFT,
                    ShapedRecipeSlot.LOWER_RIGHT)
                .addPart(BlocksAS.fluidLiquidStarlight, ShapedRecipeSlot.CENTER));
        rStarlightInfuser.setCstItem(
            BlockMarble.MarbleBlockType.ENGRAVED.asStack(),
            ConstellationRecipe.ConstellationAtlarSlot.UP_RIGHT_RIGHT,
            ConstellationRecipe.ConstellationAtlarSlot.UP_LEFT_LEFT);
        rStarlightInfuser.setCstItem(
            BlockMarble.MarbleBlockType.PILLAR.asStack(),
            ConstellationRecipe.ConstellationAtlarSlot.DOWN_RIGHT_RIGHT,
            ConstellationRecipe.ConstellationAtlarSlot.DOWN_LEFT_LEFT,
            ConstellationRecipe.ConstellationAtlarSlot.DOWN_DOWN_RIGHT,
            ConstellationRecipe.ConstellationAtlarSlot.DOWN_DOWN_LEFT);
        rStarlightInfuser.setAttItem(
            BlockMarble.MarbleBlockType.PILLAR.asStack(),
            AttunementRecipe.AttunementAltarSlot.LOWER_LEFT,
            AttunementRecipe.AttunementAltarSlot.LOWER_RIGHT);

        rHandTelescope = registerDiscoveryRecipe(
            new ShapedRecipe(ItemsAS.handTelescope)
                .addPart(ItemCraftingComponent.MetaType.GLASS_LENS.asStack(), ShapedRecipeSlot.UPPER_RIGHT)
                .addPart(
                    OreDictAlias.ITEM_STICKS,
                    ShapedRecipeSlot.RIGHT,
                    ShapedRecipeSlot.LEFT,
                    ShapedRecipeSlot.UPPER_CENTER,
                    ShapedRecipeSlot.LOWER_CENTER)
                .addPart(OreDictAlias.ITEM_GOLD_INGOT, ShapedRecipeSlot.CENTER)
                .addPart(OreDictAlias.BLOCK_WOOD_PLANKS, ShapedRecipeSlot.LOWER_LEFT));

        rGlassLensFire = registerConstellationRecipe(
            new ShapedRecipe(ItemColoredLens.ColorType.FIRE.asStack())
                .addPart(ItemCraftingComponent.MetaType.GLASS_LENS.asStack(), ShapedRecipeSlot.CENTER)
                .addPart(
                    ItemCraftingComponent.MetaType.AQUAMARINE.asStack(),
                    ShapedRecipeSlot.UPPER_CENTER,
                    ShapedRecipeSlot.LOWER_CENTER));
        rGlassLensFire.setAttItem(Items.blaze_powder, AttunementRecipe.AttunementAltarSlot.values());
        rGlassLensFire.setCstItem(
            Items.blaze_powder,
            ConstellationRecipe.ConstellationAtlarSlot.UP_LEFT_LEFT,
            ConstellationRecipe.ConstellationAtlarSlot.UP_RIGHT_RIGHT,
            ConstellationRecipe.ConstellationAtlarSlot.DOWN_LEFT_LEFT,
            ConstellationRecipe.ConstellationAtlarSlot.DOWN_RIGHT_RIGHT);

        rGlassLensBreak = registerConstellationRecipe(
            new ShapedRecipe(ItemColoredLens.ColorType.BREAK.asStack())
                .addPart(ItemCraftingComponent.MetaType.GLASS_LENS.asStack(), ShapedRecipeSlot.CENTER)
                .addPart(OreDictAlias.ITEM_DIAMOND, ShapedRecipeSlot.UPPER_CENTER)
                .addPart(Items.iron_pickaxe, ShapedRecipeSlot.LOWER_CENTER));
        rGlassLensBreak.setAttItem(
            ItemCraftingComponent.MetaType.AQUAMARINE.asStack(),
            AttunementRecipe.AttunementAltarSlot.UPPER_RIGHT,
            AttunementRecipe.AttunementAltarSlot.UPPER_LEFT);
        rGlassLensBreak.setCstItem(
            OreDictAlias.ITEM_GOLD_INGOT,
            ConstellationRecipe.ConstellationAtlarSlot.DOWN_RIGHT_RIGHT,
            ConstellationRecipe.ConstellationAtlarSlot.DOWN_LEFT_LEFT);

        rGlassLensDamage = registerConstellationRecipe(
            new ShapedRecipe(ItemColoredLens.ColorType.DAMAGE.asStack())
                .addPart(ItemCraftingComponent.MetaType.GLASS_LENS.asStack(), ShapedRecipeSlot.CENTER)
                .addPart(Items.flint, ShapedRecipeSlot.LOWER_LEFT, ShapedRecipeSlot.LOWER_RIGHT)
                .addPart(OreDictAlias.ITEM_DIAMOND, ShapedRecipeSlot.UPPER_CENTER)
                .addPart(OreDictAlias.ITEM_IRON_INGOT, ShapedRecipeSlot.LEFT, ShapedRecipeSlot.RIGHT));
        rGlassLensDamage.setAttItem(
            ItemCraftingComponent.MetaType.AQUAMARINE.asStack(),
            AttunementRecipe.AttunementAltarSlot.LOWER_LEFT,
            AttunementRecipe.AttunementAltarSlot.LOWER_RIGHT);
        rGlassLensDamage.setCstItem(
            OreDictAlias.ITEM_IRON_INGOT,
            ConstellationRecipe.ConstellationAtlarSlot.UP_LEFT_LEFT,
            ConstellationRecipe.ConstellationAtlarSlot.UP_RIGHT_RIGHT);

        rGlassLensGrowth = registerConstellationRecipe(
            new ShapedRecipe(ItemColoredLens.ColorType.GROW.asStack())
                .addPart(ItemCraftingComponent.MetaType.GLASS_LENS.asStack(), ShapedRecipeSlot.CENTER)
                .addPart(OreDictAlias.ITEM_CARROT, ShapedRecipeSlot.LEFT, ShapedRecipeSlot.RIGHT)
                .addPart(ItemCraftingComponent.MetaType.AQUAMARINE.asStack(), ShapedRecipeSlot.UPPER_CENTER));
        rGlassLensGrowth.setAttItem(
            ItemCraftingComponent.MetaType.AQUAMARINE.asStack(),
            AttunementRecipe.AttunementAltarSlot.values());
        rGlassLensGrowth.setCstItem(
            OreDictAlias.ITEM_SUGARCANE,
            ConstellationRecipe.ConstellationAtlarSlot.UP_UP_RIGHT,
            ConstellationRecipe.ConstellationAtlarSlot.UP_UP_LEFT);
        rGlassLensGrowth.setCstItem(
            Items.wheat_seeds,
            ConstellationRecipe.ConstellationAtlarSlot.DOWN_DOWN_RIGHT,
            ConstellationRecipe.ConstellationAtlarSlot.DOWN_DOWN_LEFT);

        rGlassLensRegeneration = registerConstellationRecipe(
            new ShapedRecipe(ItemColoredLens.ColorType.REGEN.asStack())
                .addPart(ItemCraftingComponent.MetaType.GLASS_LENS.asStack(), ShapedRecipeSlot.CENTER)
                .addPart(Items.ghast_tear, ShapedRecipeSlot.UPPER_CENTER)
                .addPart(OreDictAlias.ITEM_DIAMOND, ShapedRecipeSlot.LOWER_CENTER));
        rGlassLensRegeneration.setAttItem(
            ItemCraftingComponent.MetaType.AQUAMARINE.asStack(),
            AttunementRecipe.AttunementAltarSlot.UPPER_LEFT,
            AttunementRecipe.AttunementAltarSlot.UPPER_RIGHT);

        rGlassLensPush = registerConstellationRecipe(
            new ShapedRecipe(ItemColoredLens.ColorType.PUSH.asStack())
                .addPart(ItemCraftingComponent.MetaType.GLASS_LENS.asStack(), ShapedRecipeSlot.CENTER)
                .addPart(Blocks.piston, ShapedRecipeSlot.UPPER_LEFT, ShapedRecipeSlot.UPPER_RIGHT));
        rGlassLensPush.setAttItem(OreDictAlias.ITEM_GLOWSTONE_DUST, AttunementRecipe.AttunementAltarSlot.values());
        rGlassLensPush.setCstItem(
            ItemCraftingComponent.MetaType.AQUAMARINE.asStack(),
            ConstellationRecipe.ConstellationAtlarSlot.UP_RIGHT_RIGHT,
            ConstellationRecipe.ConstellationAtlarSlot.UP_LEFT_LEFT);

        rAttenuationAltarRelay = registerDiscoveryRecipe(
            new ShapedRecipe(BlocksAS.attunementRelay)
                .addPart(OreDictAlias.ITEM_GOLD_NUGGET, ShapedRecipeSlot.LEFT, ShapedRecipeSlot.RIGHT)
                .addPart(OreDictAlias.BLOCK_WOOD_PLANKS, ShapedRecipeSlot.LOWER_LEFT, ShapedRecipeSlot.LOWER_RIGHT)
                .addPart(OreDictAlias.BLOCK_MARBLE, ShapedRecipeSlot.LOWER_CENTER)
                .addPart(ItemCraftingComponent.MetaType.GLASS_LENS.asStack(), ShapedRecipeSlot.CENTER));
        rAttenuationAltarRelay.setPassiveStarlightRequirement(250);

        rLinkTool = registerAttenuationRecipe(
            new ShapedRecipe(ItemsAS.linkingTool).addPart(OreDictAlias.BLOCK_WOOD_LOGS, ShapedRecipeSlot.LOWER_LEFT)
                .addPart(
                    ItemCraftingComponent.MetaType.AQUAMARINE.asStack(),
                    ShapedRecipeSlot.UPPER_CENTER,
                    ShapedRecipeSlot.RIGHT)
                .addPart(
                    OreDictAlias.ITEM_STICKS,
                    ShapedRecipeSlot.UPPER_LEFT,
                    ShapedRecipeSlot.LEFT,
                    ShapedRecipeSlot.LOWER_CENTER,
                    ShapedRecipeSlot.LOWER_RIGHT)
                .addPart(ItemHandle.getCrystalVariant(false, false), ShapedRecipeSlot.CENTER))
                    .setAttItem(OreDictAlias.BLOCK_WOOD_LOGS, AttunementRecipe.AttunementAltarSlot.LOWER_LEFT);
        rLinkTool.setPassiveStarlightRequirement(1000);

        rLightwell = registerDiscoveryRecipe(
            new ShapedRecipe(BlocksAS.blockWell)
                .addPart(
                    BlockMarble.MarbleBlockType.RUNED.asStack(),
                    ShapedRecipeSlot.UPPER_LEFT,
                    ShapedRecipeSlot.UPPER_RIGHT,
                    ShapedRecipeSlot.LOWER_CENTER)
                .addPart(BlockMarble.MarbleBlockType.CHISELED.asStack(), ShapedRecipeSlot.LEFT, ShapedRecipeSlot.RIGHT)
                .addPart(
                    ItemCraftingComponent.MetaType.AQUAMARINE.asStack(),
                    ShapedRecipeSlot.LOWER_LEFT,
                    ShapedRecipeSlot.LOWER_RIGHT)
                .addPart(ItemHandle.getCrystalVariant(false, false), ShapedRecipeSlot.CENTER));
        rLightwell.setPassiveStarlightRequirement(200);

        rIlluminator = registerAttenuationRecipe(
            new ShapedRecipe(BlocksAS.blockIlluminator)
                .addPart(
                    BlockMarble.MarbleBlockType.RUNED.asStack(),
                    ShapedRecipeSlot.UPPER_LEFT,
                    ShapedRecipeSlot.UPPER_RIGHT,
                    ShapedRecipeSlot.LOWER_LEFT,
                    ShapedRecipeSlot.LOWER_RIGHT)
                .addPart(ItemHandle.getCrystalVariant(false, false), ShapedRecipeSlot.LEFT, ShapedRecipeSlot.RIGHT)
                .addPart(
                    ItemCraftingComponent.MetaType.AQUAMARINE.asStack(),
                    ShapedRecipeSlot.UPPER_CENTER,
                    ShapedRecipeSlot.LOWER_CENTER))
                        .setAttItem(ItemsAS.illuminationPowder, AttunementRecipe.AttunementAltarSlot.values());
        rIlluminator.setPassiveStarlightRequirement(1500);

        rWand = registerAltarRecipe(
            new DiscoveryRecipe(
                new ShapedRecipe(ItemsAS.wand)
                    .addPart(
                        ItemCraftingComponent.MetaType.AQUAMARINE.asStack(),
                        ShapedRecipeSlot.RIGHT,
                        ShapedRecipeSlot.UPPER_CENTER)
                    .addPart(OreDictAlias.ITEM_ENDERPEARL, ShapedRecipeSlot.UPPER_RIGHT)
                    .addPart(OreDictAlias.BLOCK_MARBLE, ShapedRecipeSlot.CENTER, ShapedRecipeSlot.LOWER_LEFT)));

        rWand.setPassiveStarlightRequirement(200);

        rJournal = registerDiscoveryRecipe(
            new ShapedRecipe(ItemsAS.journal)
                .addPart(
                    ItemCraftingComponent.MetaType.AQUAMARINE.asStack(),
                    ShapedRecipeSlot.LEFT,
                    ShapedRecipeSlot.RIGHT,
                    ShapedRecipeSlot.LOWER_CENTER)
                .addPart(Items.book, ShapedRecipeSlot.CENTER)
                .addPart(ItemCraftingComponent.MetaType.PARCHMENT.asStack(), ShapedRecipeSlot.UPPER_CENTER));
        rJournal.setPassiveStarlightRequirement(20);

        registerDiscoveryRecipe(
            new ShapedRecipe(
                new ItemStack(BlocksAS.blockBlackMarble, 8, BlockBlackMarble.BlackMarbleBlockType.RAW.ordinal()))
                    .addPart(OreDictAlias.BLOCK_MARBLE, ShapedRecipeSlot.values())
                    .addPart(Items.coal, ShapedRecipeSlot.CENTER)).setPassiveStarlightRequirement(20);

        registerAltarRecipe(
            new DiscoveryRecipe(
                new ShapedRecipe(new ItemStack(BlocksAS.blockMarble, 3, BlockMarble.MarbleBlockType.RUNED.ordinal()))
                    .addPart(OreDictAlias.BLOCK_MARBLE, ShapedRecipeSlot.UPPER_LEFT, ShapedRecipeSlot.UPPER_RIGHT)
                    .addPart(BlockMarble.MarbleBlockType.CHISELED.asStack(), ShapedRecipeSlot.UPPER_CENTER)))
                        .setPassiveStarlightRequirement(20);

        registerAltarRecipe(new DiscoveryRecipe(rMarbleStairs)).setPassiveStarlightRequirement(20);
        for (ShapedRecipe r : buildBlackMarbleRecipes()) {
            registerAltarRecipe(new DiscoveryRecipe(r)).setPassiveStarlightRequirement(20);
        }

        registerAltarRecipe(
            new DiscoveryRecipe(
                new ShapedRecipe(new ItemStack(BlocksAS.blockMarble, 5, BlockMarble.MarbleBlockType.ENGRAVED.ordinal()))
                    .addPart(
                        OreDictAlias.BLOCK_MARBLE,
                        ShapedRecipeSlot.UPPER_CENTER,
                        ShapedRecipeSlot.LEFT,
                        ShapedRecipeSlot.RIGHT,
                        ShapedRecipeSlot.LOWER_CENTER)
                    .addPart(BlockMarble.MarbleBlockType.CHISELED.asStack(), ShapedRecipeSlot.CENTER)))
                        .setPassiveStarlightRequirement(20);

        registerAltarRecipe(
            new DiscoveryRecipe(
                new ShapedRecipe(new ItemStack(BlocksAS.blockMarble, 4, BlockMarble.MarbleBlockType.CHISELED.ordinal()))
                    .addPart(
                        OreDictAlias.BLOCK_MARBLE,
                        ShapedRecipeSlot.UPPER_CENTER,
                        ShapedRecipeSlot.LEFT,
                        ShapedRecipeSlot.RIGHT,
                        ShapedRecipeSlot.LOWER_CENTER))).setPassiveStarlightRequirement(20);

        registerAltarRecipe(
            new DiscoveryRecipe(
                new ShapedRecipe(new ItemStack(BlocksAS.blockMarble, 3, BlockMarble.MarbleBlockType.ARCH.ordinal()))
                    .addPart(
                        OreDictAlias.BLOCK_MARBLE,
                        ShapedRecipeSlot.UPPER_LEFT,
                        ShapedRecipeSlot.UPPER_CENTER,
                        ShapedRecipeSlot.UPPER_RIGHT))).setPassiveStarlightRequirement(20);

        registerAltarRecipe(
            new DiscoveryRecipe(
                new ShapedRecipe(new ItemStack(BlocksAS.blockMarble, 2, BlockMarble.MarbleBlockType.PILLAR.ordinal()))
                    .addPart(OreDictAlias.BLOCK_MARBLE, ShapedRecipeSlot.UPPER_LEFT, ShapedRecipeSlot.LEFT)))
                        .setPassiveStarlightRequirement(20);

        registerAltarRecipe(
            new DiscoveryRecipe(
                new ShapedRecipe(new ItemStack(BlocksAS.blockMarble, 4, BlockMarble.MarbleBlockType.BRICKS.ordinal()))
                    .addPart(
                        OreDictAlias.BLOCK_MARBLE,
                        ShapedRecipeSlot.UPPER_LEFT,
                        ShapedRecipeSlot.UPPER_CENTER,
                        ShapedRecipeSlot.LEFT,
                        ShapedRecipeSlot.CENTER))).setPassiveStarlightRequirement(20);

        rCCGlassLens = registerDiscoveryRecipe(
            new ShapedRecipe(ItemCraftingComponent.MetaType.GLASS_LENS.asStack())
                .addPart(
                    OreDictAlias.BLOCK_GLASS_PANE_NOCOLOR,
                    ShapedRecipeSlot.UPPER_CENTER,
                    ShapedRecipeSlot.LEFT,
                    ShapedRecipeSlot.RIGHT,
                    ShapedRecipeSlot.LOWER_CENTER)
                .addPart(ItemCraftingComponent.MetaType.AQUAMARINE.asStack(), ShapedRecipeSlot.CENTER));
        rCCGlassLens.setPassiveStarlightRequirement(100);

        rCToolSword = registerAltarRecipe(
            new CrystalToolRecipe(
                new ShapedRecipe(ItemsAS.crystalSword).addPart(OreDictAlias.ITEM_STICKS, ShapedRecipeSlot.LOWER_CENTER)
                    .addPart(
                        ItemHandle.getCrystalVariant(false, false),
                        ShapedRecipeSlot.CENTER,
                        ShapedRecipeSlot.UPPER_CENTER),

                ShapedRecipeSlot.CENTER,
                ShapedRecipeSlot.UPPER_CENTER));

        rCToolShovel = registerAltarRecipe(
            new CrystalToolRecipe(
                new ShapedRecipe(ItemsAS.crystalShovel)
                    .addPart(OreDictAlias.ITEM_STICKS, ShapedRecipeSlot.LOWER_CENTER, ShapedRecipeSlot.CENTER)
                    .addPart(ItemHandle.getCrystalVariant(false, false), ShapedRecipeSlot.UPPER_CENTER),

                ShapedRecipeSlot.UPPER_CENTER));

        rCToolPick = registerAltarRecipe(
            new CrystalToolRecipe(
                new ShapedRecipe(ItemsAS.crystalPickaxe)
                    .addPart(OreDictAlias.ITEM_STICKS, ShapedRecipeSlot.LOWER_CENTER, ShapedRecipeSlot.CENTER)
                    .addPart(
                        ItemHandle.getCrystalVariant(false, false),
                        ShapedRecipeSlot.UPPER_LEFT,
                        ShapedRecipeSlot.UPPER_CENTER,
                        ShapedRecipeSlot.UPPER_RIGHT),

                ShapedRecipeSlot.UPPER_LEFT,
                ShapedRecipeSlot.UPPER_CENTER,
                ShapedRecipeSlot.UPPER_RIGHT));

        rCToolAxe = registerAltarRecipe(
            new CrystalToolRecipe(
                new ShapedRecipe(ItemsAS.crystalAxe)
                    .addPart(OreDictAlias.ITEM_STICKS, ShapedRecipeSlot.LOWER_CENTER, ShapedRecipeSlot.CENTER)
                    .addPart(
                        ItemHandle.getCrystalVariant(false, false),
                        ShapedRecipeSlot.UPPER_LEFT,
                        ShapedRecipeSlot.UPPER_CENTER,
                        ShapedRecipeSlot.LEFT),

                ShapedRecipeSlot.UPPER_LEFT,
                ShapedRecipeSlot.UPPER_CENTER,
                ShapedRecipeSlot.LEFT));
    }

}
