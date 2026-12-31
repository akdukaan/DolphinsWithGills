package com.birdflop.dolphinswithgills;

import org.bukkit.plugin.java.JavaPlugin;

public final class DolphinsWithGills extends JavaPlugin {

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(new OnEntityDamage(), this);

    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
