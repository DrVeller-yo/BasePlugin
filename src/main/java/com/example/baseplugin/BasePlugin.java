package com.example.baseplugin;

import org.bukkit.plugin.java.JavaPlugin;

public class BasePlugin extends JavaPlugin {

    @Override
    public void onEnable() {
        getLogger().info("BasePlugin enabled.");
    }

    @Override
    public void onDisable() {
        getLogger().info("BasePlugin disabled.");
    }
}
