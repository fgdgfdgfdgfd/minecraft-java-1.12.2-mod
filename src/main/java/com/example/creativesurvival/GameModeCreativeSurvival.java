package com.example.creativesurvival;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

/**
 * This class handles the logic for the Creative+Survival game mode.
 * It uses events to modify player capabilities and actions.
 */
@Mod.EventBusSubscriber(modid = CreativeSurvival.MODID)
public class GameModeCreativeSurvival {

    @SubscribeEvent
    public static void onBlockLeftClick(PlayerInteractEvent.LeftClickBlock event) {
        EntityPlayer player = event.getEntityPlayer();
        boolean isInMode = CreativeSurvival.creativeSurvivalPlayers.getOrDefault(player.getUniqueID(), false);

        if (isInMode) {
            // Implement instant block breaking.
            if (!player.world.isRemote) {
                // Drop block items, similar to creative.
                event.getWorld().destroyBlock(event.getPos(), true);
            }
            // Cancel the normal (slow) breaking process.
            event.setCanceled(true);
        }
    }
}