package com.birdflop.dolphinswithgills;

import org.bstats.bukkit.Metrics;
import org.bukkit.plugin.java.JavaPlugin;

public final class DolphinsWithGills extends JavaPlugin {

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(new OnEntityDamage(), this);

        new Metrics(this, 36390);
        UpdateChecker.run(this, "dolphinswithgills");
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
