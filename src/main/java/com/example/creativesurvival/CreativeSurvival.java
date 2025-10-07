package com.example.creativesurvival;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.Mod.EventHandler;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import org.apache.logging.log4j.Logger;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Mod(modid = CreativeSurvival.MODID, name = CreativeSurvival.NAME, version = CreativeSurvival.VERSION)
public class CreativeSurvival
{
    public static final String MODID = "creativesurvival";
    public static final String NAME = "Creative Survival";
    public static final String VERSION = "1.0";

    public static final Map<UUID, Boolean> creativeSurvivalPlayers = new HashMap<>();

    private static Logger logger;

    @EventHandler
    public void preInit(FMLPreInitializationEvent event)
    {
        logger = event.getModLog();
    }

    @EventHandler
    public void init(FMLInitializationEvent event)
    {
        logger.info("Creative Survival mod initialized.");
    }

    @EventHandler
    public void serverStarting(FMLServerStartingEvent event)
    {
        event.registerServerCommand(new CommandCreativeSurvival());
    }
}