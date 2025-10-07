package com.example.creativesurvival;

import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.GameType;

import java.util.Collections;
import java.util.List;
import java.util.UUID;

public class CommandCreativeSurvival extends CommandBase {

    @Override
    public String getName() {
        return "creativesurvival";
    }

    @Override
    public List<String> getAliases() {
        return Collections.singletonList("cs");
    }

    @Override
    public String getUsage(ICommandSender sender) {
        return "/creativesurvival";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2; // Requires op
    }

    @Override
    public void execute(MinecraftServer server, ICommandSender sender, String[] args) throws CommandException {
        if (sender instanceof EntityPlayer) {
            EntityPlayer player = (EntityPlayer) sender;
            UUID playerUUID = player.getUniqueID();

            // Toggle the mode
            boolean isInMode = CreativeSurvival.creativeSurvivalPlayers.getOrDefault(playerUUID, false);
            if (isInMode) {
                // Turn off
                CreativeSurvival.creativeSurvivalPlayers.put(playerUUID, false);
                player.sendMessage(new TextComponentString("Creative+Survival mode disabled."));
                // Reset capabilities if they are not in creative mode
                if(player.interactionManager.getGameType() != GameType.CREATIVE) {
                    player.capabilities.allowFlying = false;
                    player.capabilities.isFlying = false;
                }
                player.sendPlayerAbilities();
            } else {
                // Turn on
                if (player.interactionManager.getGameType() != GameType.SURVIVAL) {
                    throw new CommandException("You must be in Survival mode to enable Creative+Survival.");
                }
                CreativeSurvival.creativeSurvivalPlayers.put(playerUUID, true);
                player.sendMessage(new TextComponentString("Creative+Survival mode enabled."));
                // Set capabilities
                player.capabilities.allowFlying = true;
                player.sendPlayerAbilities();
            }
        } else {
            throw new CommandException("This command can only be run by a player.");
        }
    }
}