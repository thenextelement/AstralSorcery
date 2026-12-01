/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2017
 *
 * This project is licensed under GNU GENERAL PUBLIC LICENSE Version 3.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common;

import java.awt.Color;
import java.util.UUID;

import net.minecraft.block.Block;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.DamageSource;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraftforge.common.util.FakePlayerFactory;
import net.minecraftforge.oredict.OreDictionary;

import com.mojang.authlib.GameProfile;

import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.network.IGuiHandler;
import cpw.mods.fml.common.network.NetworkRegistry;
import cpw.mods.fml.common.registry.GameRegistry;
import hellfirepvp.astralsorcery.AstralSorcery;
import hellfirepvp.astralsorcery.common.auxiliary.link.LinkHandler;
import hellfirepvp.astralsorcery.common.auxiliary.tick.TickManager;
import hellfirepvp.astralsorcery.common.base.CelestialGatewaySystem;
import hellfirepvp.astralsorcery.common.base.HerdableAnimal;
import hellfirepvp.astralsorcery.common.base.LightOreTransmutations;
import hellfirepvp.astralsorcery.common.base.Mods;
import hellfirepvp.astralsorcery.common.base.OreTypes;
import hellfirepvp.astralsorcery.common.base.TileAccelerationBlacklist;
import hellfirepvp.astralsorcery.common.base.TreeTypes;
import hellfirepvp.astralsorcery.common.base.WellLiquefaction;
import hellfirepvp.astralsorcery.common.constellation.charge.PlayerChargeHandler;
import hellfirepvp.astralsorcery.common.constellation.distribution.ConstellationSkyHandler;
import hellfirepvp.astralsorcery.common.constellation.effect.ConstellationEffectRegistry;
import hellfirepvp.astralsorcery.common.constellation.perk.ConstellationPerkLevelManager;
import hellfirepvp.astralsorcery.common.constellation.perk.ConstellationPerks;
import hellfirepvp.astralsorcery.common.constellation.perk.PlayerPerkHandler;
import hellfirepvp.astralsorcery.common.container.ContainerAltarAttunement;
import hellfirepvp.astralsorcery.common.container.ContainerAltarConstellation;
import hellfirepvp.astralsorcery.common.container.ContainerAltarDiscovery;
import hellfirepvp.astralsorcery.common.container.ContainerAltarTrait;
import hellfirepvp.astralsorcery.common.container.ContainerJournal;
import hellfirepvp.astralsorcery.common.crafting.ItemHandle;
import hellfirepvp.astralsorcery.common.crafting.helper.CraftingAccessManager;
import hellfirepvp.astralsorcery.common.data.SyncDataHolder;
import hellfirepvp.astralsorcery.common.data.config.Config;
import hellfirepvp.astralsorcery.common.data.world.WorldCacheManager;
import hellfirepvp.astralsorcery.common.event.listener.EventHandlerAchievements;
import hellfirepvp.astralsorcery.common.event.listener.EventHandlerMisc;
import hellfirepvp.astralsorcery.common.event.listener.EventHandlerNetwork;
import hellfirepvp.astralsorcery.common.event.listener.EventHandlerServer;
import hellfirepvp.astralsorcery.common.integrations.ModIntegrationBloodMagic;
import hellfirepvp.astralsorcery.common.integrations.ModIntegrationCrafttweaker;
import hellfirepvp.astralsorcery.common.item.ItemJournal;
import hellfirepvp.astralsorcery.common.lib.BlocksAS;
import hellfirepvp.astralsorcery.common.network.PacketChannel;
import hellfirepvp.astralsorcery.common.network.packet.server.PktLightningEffect;
import hellfirepvp.astralsorcery.common.registry.RegistryAchievements;
import hellfirepvp.astralsorcery.common.registry.RegistryBlocks;
import hellfirepvp.astralsorcery.common.registry.RegistryConstellations;
import hellfirepvp.astralsorcery.common.registry.RegistryEnchantments;
import hellfirepvp.astralsorcery.common.registry.RegistryEntities;
import hellfirepvp.astralsorcery.common.registry.RegistryItems;
import hellfirepvp.astralsorcery.common.registry.RegistryPerks;
import hellfirepvp.astralsorcery.common.registry.RegistryPotions;
import hellfirepvp.astralsorcery.common.registry.RegistryRecipes;
import hellfirepvp.astralsorcery.common.registry.RegistryResearch;
import hellfirepvp.astralsorcery.common.registry.RegistrySounds;
import hellfirepvp.astralsorcery.common.registry.RegistryStructures;
import hellfirepvp.astralsorcery.common.starlight.network.StarlightNetworkRegistry;
import hellfirepvp.astralsorcery.common.starlight.network.StarlightTransmissionHandler;
import hellfirepvp.astralsorcery.common.starlight.network.StarlightUpdateHandler;
import hellfirepvp.astralsorcery.common.starlight.network.TransmissionChunkTracker;
import hellfirepvp.astralsorcery.common.starlight.transmission.registry.SourceClassRegistry;
import hellfirepvp.astralsorcery.common.starlight.transmission.registry.TransmissionClassRegistry;
import hellfirepvp.astralsorcery.common.tile.TileAltar;
import hellfirepvp.astralsorcery.common.tile.TileMapDrawingTable;
import hellfirepvp.astralsorcery.common.tile.TileTelescope;
import hellfirepvp.astralsorcery.common.tile.TileTreeBeacon;
import hellfirepvp.astralsorcery.common.util.BlockDropCaptureAssist;
import hellfirepvp.astralsorcery.common.util.BlockPos;
import hellfirepvp.astralsorcery.common.util.LootTableUtil;
import hellfirepvp.astralsorcery.common.util.MiscUtils;
import hellfirepvp.astralsorcery.common.util.OreDictAlias;
import hellfirepvp.astralsorcery.common.util.TreeCaptureHelper;
import hellfirepvp.astralsorcery.common.util.data.Vector3;
import hellfirepvp.astralsorcery.common.world.AstralWorldGenerator;
import hellfirepvp.astralsorcery.common.world.retrogen.ChunkVersionController;
import hellfirepvp.astralsorcery.common.world.retrogen.RetroGenController;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: CommonProxy
 * Created by HellFirePvP
 * Date: 07.05.2016 / 00:23
 */
public class CommonProxy implements IGuiHandler {

    public static DamageSource dmgSourceBleed = new DamageSource("as.bleed").setDamageBypassesArmor();
    public static DamageSource dmgSourceStellar = new DamageSource("as.stellar").setDamageBypassesArmor()
        .setMagicDamage();
    private static UUID fakePlayerUUID = UUID.fromString("BD4F59E2-4E26-4388-B903-B533D482C205");

    public static AstralWorldGenerator worldGenerator = new AstralWorldGenerator();
    private CommonScheduler commonScheduler = new CommonScheduler();

    public void preLoadConfigEntries() {
        worldGenerator.pushConfigEntries();
        ConstellationEffectRegistry.addDynamicConfigEntries();
        ConstellationPerks.addDynamicConfigEntries();
        hellfirepvp.astralsorcery.common.constellation.cape.CapeEffectRegistry.addDynamicConfigEntries();
        Config.addDynamicEntry(TileTreeBeacon.ConfigEntryTreeBeacon.instance);
        // MQ: treasure shrine (upstream TileOreGenerator's multi-ore entry) and rock crystal veins
        Config.addDynamicEntry(hellfirepvp.astralsorcery.common.world.OreGenerators.Config.INSTANCE);
        Config.addDynamicEntry(hellfirepvp.astralsorcery.common.world.TreasureShrines.Config.INSTANCE);
        Config.addDynamicEntry(hellfirepvp.astralsorcery.common.world.RockCrystalVeins.Settings.INSTANCE);
        // Config.addDynamicEntry(TileChalice.ConfigEntryChalice.instance);
        Config.addDynamicEntry(ConstellationPerkLevelManager.getLevelConfigurations());
    }

    public void registerConfigDataRegistries() {
        Config.addDataRegistry(OreTypes.RITUAL_MINERALIS);
        Config.addDataRegistry(OreTypes.AEVITAS_ORE_PERK);
        Config.addDataRegistry(OreTypes.TREASURE_SHRINE_GEN);
        // Config.addDataRegistry(FluidRarityRegistry.INSTANCE);
    }

    public void preInit() {
        RegistryItems.setupDefaults();

        RegistryEnchantments.init();
        RegistryConstellations.init();

        PacketChannel.init();

        RegistryBlocks.init();
        RegistryItems.init();
        registerOreDictEntries(); // before anything resolves ore names (signatures, recipes)
        RegistryConstellations.initConstellationSignatures();
        RegistryEntities.init();
        RegistryStructures.init();
        RegistryPotions.init();

        // Transmission registry
        SourceClassRegistry.setupRegistry();
        TransmissionClassRegistry.setupRegistry();

        StarlightNetworkRegistry.setupRegistry();

        RegistryBlocks.initRenderRegistry();
        RegistryRecipes.init();
        RegistryResearch.init();

        LootTableUtil.initLootTable();
        ConstellationEffectRegistry.init();
        hellfirepvp.astralsorcery.common.constellation.cape.CapeEffectRegistry.init();

        RegistryAchievements.init();
        RegistryPerks.init();

        registerCapabilities();
    }

    private void registerCapabilities() {
        // CapabilityManager.INSTANCE.register(IPlayerCapabilityPerks.class, new IPlayerCapabilityPerks.Storage(),
        // IPlayerCapabilityPerks.Impl.class);
    }

    private void registerOreDictEntries() {
        // *sigh*
        OreDictionary.registerOre(OreDictAlias.BLOCK_MARBLE, new ItemStack(BlocksAS.blockMarble, 1, 0));
        OreDictionary.registerOre("blockMarble", new ItemStack(BlocksAS.blockMarble, 1, 0));

        // Names the 1.10 recipes use that plain Forge 1.7.10 does not register (GTNH mods usually add them).
        // Without these e.g. "workbench" and "enderpearl" resolve to nothing and the luminous crafting table and
        // resonating wand recipes can never match.
        int any = OreDictionary.WILDCARD_VALUE;
        ensureOre("workbench", new ItemStack(net.minecraft.init.Blocks.crafting_table));
        ensureOre("enderpearl", new ItemStack(net.minecraft.init.Items.ender_pearl));
        ensureOre("ingotIron", new ItemStack(net.minecraft.init.Items.iron_ingot));
        ensureOre("ingotGold", new ItemStack(net.minecraft.init.Items.gold_ingot));
        ensureOre("plankWood", new ItemStack(net.minecraft.init.Blocks.planks, 1, any));
        ensureOre("logWood", new ItemStack(net.minecraft.init.Blocks.log, 1, any));
        ensureOre("logWood", new ItemStack(net.minecraft.init.Blocks.log2, 1, any));
        ensureOre("stickWood", new ItemStack(net.minecraft.init.Items.stick));
        ensureOre("sugarcane", new ItemStack(net.minecraft.init.Items.reeds));
        ensureOre("gemDiamond", new ItemStack(net.minecraft.init.Items.diamond));
        ensureOre("dustRedstone", new ItemStack(net.minecraft.init.Items.redstone));
        ensureOre("dustGlowstone", new ItemStack(net.minecraft.init.Items.glowstone_dust));
        ensureOre("nuggetGold", new ItemStack(net.minecraft.init.Items.gold_nugget));
        ensureOre("cobblestone", new ItemStack(net.minecraft.init.Blocks.cobblestone));
        ensureOre("paneGlassColorless", new ItemStack(net.minecraft.init.Blocks.glass_pane));
        ensureOre("treeSapling", new ItemStack(net.minecraft.init.Blocks.sapling, 1, any));
        ensureOre("treeLeaves", new ItemStack(net.minecraft.init.Blocks.leaves, 1, any));
        ensureOre("treeLeaves", new ItemStack(net.minecraft.init.Blocks.leaves2, 1, any));
        ensureOre("oreIron", new ItemStack(net.minecraft.init.Blocks.iron_ore));
        String[] dyeNames = { "dyeBlack", "dyeRed", "dyeGreen", "dyeBrown", "dyeBlue", "dyePurple", "dyeCyan",
            "dyeLightGray", "dyeGray", "dyePink", "dyeLime", "dyeYellow", "dyeLightBlue", "dyeMagenta", "dyeOrange",
            "dyeWhite" }; // by dye item damage
        for (int meta = 0; meta < dyeNames.length; meta++) {
            ItemStack dye = new ItemStack(net.minecraft.init.Items.dye, 1, meta);
            ensureOre(dyeNames[meta], dye);
            ensureOre("dye", dye);
        }
    }

    /** Registers the stack under the name unless an equal (or wildcard) entry is already there. */
    private static void ensureOre(String name, ItemStack stack) {
        for (ItemStack present : OreDictionary.getOres(name)) {
            if (present.getItem() == stack.getItem() && (present.getItemDamage() == stack.getItemDamage()
                || present.getItemDamage() == OreDictionary.WILDCARD_VALUE)) {
                return;
            }
        }
        OreDictionary.registerOre(name, stack);
    }

    public void init() {
        hellfirepvp.astralsorcery.common.integrations.nei.NEIHandlerInfo.sendIMC();
        if (Mods.MINETWEAKER.isPresent()) {
            AstralSorcery.log.info("Minetweaker found! Adding recipe handlers...");
            ModIntegrationCrafttweaker.instance.load();
        }

        NetworkRegistry.INSTANCE.registerGuiHandler(AstralSorcery.instance, this);

        if (cpw.mods.fml.common.Loader.isModLoaded("structurelib")) {
            // separate class so StructureLib types are only loaded when the mod is present
            hellfirepvp.astralsorcery.common.integrations.structurelib.ModIntegrationStructureLib.register();
        }

        MinecraftForge.TERRAIN_GEN_BUS.register(TreeCaptureHelper.eventInstance);

        registerEventHandler(new EventHandlerNetwork());
        registerEventHandler(new EventHandlerServer());
        registerEventHandler(new EventHandlerAchievements());
        registerEventHandler(new EventHandlerMisc());
        registerEventHandler(TransmissionChunkTracker.getInstance());
        registerEventHandler(TickManager.getInstance());
        registerEventHandler(hellfirepvp.astralsorcery.common.event.listener.EventHandlerCapeEffects.INSTANCE);
        registerEventHandler(hellfirepvp.astralsorcery.common.util.effect.time.TimeStopController.INSTANCE);
        registerEventHandler(StarlightTransmissionHandler.getInstance());
        registerEventHandler(new LootTableUtil());
        registerEventHandler(BlockDropCaptureAssist.instance);
        registerEventHandler(ChunkVersionController.instance);
        registerEventHandler(CelestialGatewaySystem.instance);

        GameRegistry.registerWorldGenerator(worldGenerator.setupAttributes(), 50);
        GameRegistry.registerWorldGenerator(new AstralWorldGenerator.LateAquamarine(), Integer.MAX_VALUE);
        if (Config.enableRetroGen) {
            registerEventHandler(new RetroGenController());
        }
        RegistrySounds.init();

        TickManager manager = TickManager.getInstance();
        registerTickHandlers(manager);

        SyncDataHolder.initialize();
        TileAccelerationBlacklist.init();
        // OreTypes.init();
        LightOreTransmutations.init();
        HerdableAnimal.init();
        WellLiquefaction.init();
        TreeTypes.init();
    }

    /**
     * 1.7.10 splits events across two buses: Forge events (world, entity, player interaction...) fire on
     * MinecraftForge.EVENT_BUS, while FML events (TickEvent, PlayerLoggedIn/Out, ItemCrafted, FMLNetworkEvent,
     * KeyInputEvent...) fire on FMLCommonHandler.bus(). 1.10 had a single bus, so handlers are registered on both.
     */
    public static void registerEventHandler(Object handler) {
        MinecraftForge.EVENT_BUS.register(handler);
        FMLCommonHandler.instance()
            .bus()
            .register(handler);
    }

    protected void registerTickHandlers(TickManager manager) {
        manager.register(ConstellationSkyHandler.getInstance());
        manager.register(StarlightTransmissionHandler.getInstance());
        manager.register(StarlightUpdateHandler.getInstance());
        manager.register(WorldCacheManager.getInstance());
        manager.register(new LinkHandler()); // Only used as instance for tick handling
        manager.register(SyncDataHolder.getTickInstance());
        manager.register(new PlayerPerkHandler());
        manager.register(commonScheduler);
        manager.register(PlayerChargeHandler.instance);
        manager.register(hellfirepvp.astralsorcery.common.event.listener.EventHandlerCapeEffects.INSTANCE);
        manager.register(hellfirepvp.astralsorcery.common.util.effect.time.TimeStopController.INSTANCE);

        // TickTokenizedMaps
        manager.register(EventHandlerServer.spawnDenyRegions);
        manager.register(EventHandlerServer.perkCooldowns);
        manager.register(EventHandlerServer.invulnerabilityCooldown);
    }

    public void postInit() {
        // MQ: treasure shrines, their ore generators and deep rock crystal veins
        hellfirepvp.astralsorcery.common.world.TreasureShrines.register();
        hellfirepvp.astralsorcery.common.world.RockCrystalVeins.register();
        registerEventHandler(hellfirepvp.astralsorcery.common.world.OreGenerators.HANDLER);

        ModIntegrationBloodMagic.sendIMC();

        // ore -> dust grindstone recipes need every mod's ore dictionary entries
        hellfirepvp.astralsorcery.common.registry.RegistryRecipes.initGrindstoneOreRecipes();

        AstralSorcery.log.info("[AstralSorcery] Post compile recipes");

        CraftingAccessManager.compile();
    }

    public void clientFinishedLoading() {
        ItemHandle.ignoreGatingRequirement = false;
    }

    public FakePlayer getASFakePlayerServer(WorldServer world) {
        return FakePlayerFactory.get(world, new GameProfile(UUID.randomUUID(), "AS-FakePlayer"));
    }

    public void registerVariantName(Item item, String name) {}

    public void registerBlockRender(Block block, int metadata, String name) {}

    public void registerItemRender(Item item, int metadata, String name) {}

    public <T extends Item> void registerItemRender(T item, int metadata, String name, boolean variant) {}

    public void registerFromSubItems(Item item, String name) {}

    public void scheduleClientside(Runnable r, int tickDelay) {}

    public void scheduleClientside(Runnable r) {
        scheduleClientside(r, 0);
    }

    /** Client-only: send a block right-click to the server after the client-side event was cancelled. */
    public void forwardBlockInteractToServer(int x, int y, int z, int side) {}

    public void scheduleDelayed(Runnable r, int tickDelay) {
        commonScheduler.addRunnable(r, tickDelay);
    }

    public void scheduleDelayed(Runnable r) {
        scheduleDelayed(r, 0);
    }

    public void fireLightning(World world, Vector3 from, Vector3 to) {
        fireLightning(world, from, to, null);
    }

    public void fireLightning(World world, Vector3 from, Vector3 to, Color overlay) {
        PktLightningEffect effect = new PktLightningEffect(from, to);
        if (overlay != null) {
            effect.setColorOverlay(overlay);
        }
        PacketChannel.CHANNEL.sendToAllAround(effect, PacketChannel.pointFromPos(world, from.toBlockPos(), 40));
    }

    @Override
    public Object getServerGuiElement(int id, EntityPlayer player, World world, int x, int y, int z) {
        if (id < 0 || id >= EnumGuiId.values().length) return null; // Out of range.
        EnumGuiId guiType = EnumGuiId.values()[id];

        TileEntity t = null;
        if (guiType.getTileClass() != null) {
            t = MiscUtils.getTileAt(world, new BlockPos(x, y, z), guiType.getTileClass(), true);
            if (t == null) {
                return null;
            }
        }

        switch (guiType) {
            case ALTAR_DISCOVERY:
                return new ContainerAltarDiscovery(player.inventory, (TileAltar) t);
            case ALTAR_ATTUNEMENT:
                return new ContainerAltarAttunement(player.inventory, (TileAltar) t);
            case ALTAR_CONSTELLATION:
                return new ContainerAltarConstellation(player.inventory, (TileAltar) t);
            case ALTAR_TRAIT:
                return new ContainerAltarTrait(player.inventory, (TileAltar) t);
            case JOURNAL_STORAGE: {
                ItemStack held = player.getHeldItem();
                if (held != null) {
                    if (held.getItem() != null && held.getItem() instanceof ItemJournal) {
                        return new ContainerJournal(player.inventory, held, player.inventory.currentItem);
                    }
                }
            }
        }
        return null;
    }

    @Override
    public Object getClientGuiElement(int ID, EntityPlayer player, World world, int x, int y, int z) {
        return null;
    }

    public void openGui(EnumGuiId guiId, EntityPlayer player, World world, int x, int y, int z) {
        player.openGui(AstralSorcery.instance, guiId.ordinal(), world, x, y, z);
    }

    public static enum EnumGuiId {

        TELESCOPE(TileTelescope.class),
        HAND_TELESCOPE,
        CONSTELLATION_PAPER,
        ALTAR_DISCOVERY(TileAltar.class),
        ALTAR_ATTUNEMENT(TileAltar.class),
        ALTAR_CONSTELLATION(TileAltar.class),
        ALTAR_TRAIT(TileAltar.class),
        MAP_DRAWING(TileMapDrawingTable.class),
        JOURNAL,
        JOURNAL_STORAGE;

        private final Class<? extends TileEntity> tileClass;

        private EnumGuiId() {
            this(null);
        }

        private EnumGuiId(Class<? extends TileEntity> tileClass) {
            this.tileClass = tileClass;
        }

        public Class<? extends TileEntity> getTileClass() {
            return tileClass;
        }

    }

}
