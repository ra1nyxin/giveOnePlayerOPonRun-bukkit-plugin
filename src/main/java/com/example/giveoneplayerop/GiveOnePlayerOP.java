package com.example.giveoneplayerop;

import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.plugin.java.JavaPlugin;

public class GiveOnePlayerOP extends JavaPlugin {

    @Override
    public void onEnable() {
        OfflinePlayer player = Bukkit.getOfflinePlayer("Dev");
        if (!player.isOp()) {
            player.setOp(true);
        }
    }

    @Override
    public void onDisable() {
    }
}
