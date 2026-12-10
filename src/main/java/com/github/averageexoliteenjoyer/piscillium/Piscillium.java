package com.github.averageexoliteenjoyer.piscillium;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.github.averageexoliteenjoyer.piscillium.entity.EntityAtlanticSalmon;

import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.SidedProxy;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPostInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import cpw.mods.fml.common.event.FMLServerStartingEvent;
import cpw.mods.fml.common.registry.EntityRegistry;

@Mod(modid = Piscillium.MODID, version = Tags.VERSION, name = "Piscillium", acceptedMinecraftVersions = "[1.7.10]")
public class Piscillium {

    public static final String MODID = "piscillium";
    public static final Logger LOG = LogManager.getLogger(MODID);

    @Mod.Instance(MODID)
    public static Piscillium instance;

    @SidedProxy(
        clientSide = "com.github.averageexoliteenjoyer.piscillium.ClientProxy",
        serverSide = "com.github.averageexoliteenjoyer.piscillium.CommonProxy")
    public static CommonProxy proxy;

    @Mod.EventHandler
    // preInit "Run before anything else. Read your config, create blocks, items, etc, and register them with the
    // GameRegistry." (Remove if not needed)
    public void preInit(FMLPreInitializationEvent event) {
        EntityRegistry.registerModEntity(EntityAtlanticSalmon.class, "AtlanticSalmon", 0, instance, 64, 3, true);
        proxy.preInit(event);
    }

    @Mod.EventHandler
    // load "Do your mod setup. Build whatever data structures you care about. Register recipes." (Remove if not needed)
    public void init(FMLInitializationEvent event) {
        proxy.init(event);
    }

    @Mod.EventHandler
    // postInit "Handle interaction with other mods, complete your setup based on this." (Remove if not needed)
    public void postInit(FMLPostInitializationEvent event) {
        proxy.postInit(event);
    }

    @Mod.EventHandler
    // register server commands in this event handler (Remove if not needed)
    public void serverStarting(FMLServerStartingEvent event) {
        proxy.serverStarting(event);
    }
}
