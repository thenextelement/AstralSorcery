/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2017
 *
 * This project is licensed under GNU GENERAL PUBLIC LICENSE Version 3.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery;

import java.io.File;

import net.minecraft.launchwrapper.Launch;
import net.minecraftforge.common.MinecraftForge;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.SidedProxy;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPostInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import cpw.mods.fml.common.event.FMLServerStartedEvent;
import cpw.mods.fml.common.event.FMLServerStartingEvent;
import cpw.mods.fml.common.event.FMLServerStoppedEvent;
import cpw.mods.fml.common.event.FMLServerStoppingEvent;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import hellfirepvp.astralsorcery.common.CommonProxy;
import hellfirepvp.astralsorcery.common.base.CelestialGatewaySystem;
import hellfirepvp.astralsorcery.common.cmd.CommandAstralSorcery;
import hellfirepvp.astralsorcery.common.data.config.Config;
import hellfirepvp.astralsorcery.common.data.research.ResearchManager;
import hellfirepvp.astralsorcery.common.data.world.WorldCacheManager;
import hellfirepvp.astralsorcery.common.event.ClientInitializedEvent;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: AstralSorcery
 * Created by HellFirePvP
 * Date: 07.05.2016 / 00:20
 */
@Mod(
    modid = AstralSorcery.MODID,
    name = AstralSorcery.NAME,
    version = Tags.VERSION,
    acceptedMinecraftVersions = "[1.7.10]",
    dependencies = "after:structurelib;after:NotEnoughItems;after:MineTweaker3",
    guiFactory = "hellfirepvp.astralsorcery.client.gui.GuiFactory")
public class AstralSorcery {

    public static final String MODID = "astralsorcery";
    public static final String NAME = "Astral Sorcery";
    public static final String CLIENT_PROXY = "hellfirepvp.astralsorcery.client.ClientProxy";
    public static final String COMMON_PROXY = "hellfirepvp.astralsorcery.common.CommonProxy";

    private static boolean devEnvChache = false;
    public static File confFile;
    public static boolean DEBUG_MODE;

    @Mod.Instance(MODID)
    public static AstralSorcery instance;

    public static Logger log = LogManager.getLogger(NAME);

    @SidedProxy(clientSide = CLIENT_PROXY, serverSide = COMMON_PROXY)
    public static CommonProxy proxy;

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        event.getModMetadata().version = Tags.VERSION;
        devEnvChache = (Boolean) Launch.blackboard.get("fml.deobfuscatedEnvironment");

        DEBUG_MODE = System.getenv("MCMODDING_DEBUG_MODE") != null;
        AstralSorcery.log.info("Debug mode: {}", DEBUG_MODE);

        proxy.preLoadConfigEntries();

        confFile = event.getSuggestedConfigurationFile();
        Config.load(confFile);

        proxy.registerConfigDataRegistries();
        Config.loadDataRegistries(event.getModConfigurationDirectory());

        proxy.preInit();
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        MinecraftForge.EVENT_BUS.register(this);

        proxy.init();
    }

    /**
     * {@code /locate structure astralsorcery:small_shrine|ancient_shrine|desert_shrine} through Et Futurum's locate
     * command (reached by reflection, so Et Futurum stays optional). Finds the nearest shrine that has generated.
     */
    private static void registerLocate() {
        try {
            java.lang.reflect.Method reg = Class.forName("ganymedes01.etfuturum.command.CommandLocate")
                .getMethod("registerStructure", String.class, java.util.function.BiFunction.class);
            String[][] ids = { { "small_shrine", "SMALL" }, { "ancient_shrine", "MOUNTAIN" },
                { "desert_shrine", "DESERT" } };
            for (String[] id : ids) {
                hellfirepvp.astralsorcery.common.data.world.data.StructureGenBuffer.StructureType type = hellfirepvp.astralsorcery.common.data.world.data.StructureGenBuffer.StructureType
                    .valueOf(id[1]);
                java.util.function.BiFunction<net.minecraft.world.World, int[], int[]> finder = (world, xz) -> {
                    hellfirepvp.astralsorcery.common.data.world.data.StructureGenBuffer buf = hellfirepvp.astralsorcery.common.data.world.WorldCacheManager
                        .getOrLoadData(
                            world,
                            hellfirepvp.astralsorcery.common.data.world.WorldCacheManager.SaveKey.STRUCTURE_GEN);
                    hellfirepvp.astralsorcery.common.util.BlockPos p = buf.getClosest(type, xz[0], xz[1]);
                    return p == null ? null : new int[] { p.getX(), p.getY(), p.getZ() };
                };
                reg.invoke(null, "astralsorcery:" + id[0], finder);
            }
        } catch (ClassNotFoundException e) {
            // Et Futurum not installed
        } catch (ReflectiveOperationException | RuntimeException e) {
            log.warn("Couldn't register shrines with /locate", e);
        }
    }

    @Mod.EventHandler
    public void postInit(FMLPostInitializationEvent event) {
        proxy.postInit();
        registerLocate();
    }

    @Mod.EventHandler
    public void onServerStart(FMLServerStartingEvent event) {
        event.registerServerCommand(new CommandAstralSorcery());
    }

    @Mod.EventHandler
    public void onServerStarted(FMLServerStartedEvent event) {
        if (hellfirepvp.astralsorcery.common.base.Mods.MINETWEAKER.isPresent()) {
            hellfirepvp.astralsorcery.common.integrations.ModIntegrationCrafttweaker.applyInitialModifications();
        }
        CelestialGatewaySystem.instance.onServerStart();
    }

    @SubscribeEvent
    public void onClientFinish(ClientInitializedEvent event) {
        proxy.clientFinishedLoading();
    }

    @Mod.EventHandler
    public void onServerStopping(FMLServerStoppingEvent event) {
        ResearchManager.saveAndClearServerCache();

        hellfirepvp.astralsorcery.common.data.server.ServerData.writeData();
        hellfirepvp.astralsorcery.common.event.listener.EventHandlerServer.isDataInitialized = false; // Fix for SP
                                                                                                      // stuffs
    }

    @Mod.EventHandler
    public void onServerStop(FMLServerStoppedEvent event) {
        WorldCacheManager.wipeCache();
    }

    public static boolean isRunningInDevEnvironment() {
        return devEnvChache;
    }

    /* We need this helper function, because log.debug is not printed in the Minecraft console. */
    public static void debug(String message) {
        if (DEBUG_MODE || Config.debugMode) {
            log.info("DEBUG: {}", message);
        }
    }
}
