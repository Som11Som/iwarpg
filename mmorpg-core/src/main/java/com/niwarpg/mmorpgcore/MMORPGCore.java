package com.yourname.mmorpgcore;

import org.bukkit.plugin.java.JavaPlugin;

public final class MMORPGCore extends JavaPlugin {

    @Override
    public void onEnable() {
        // 起動時メッセージ
        getLogger().info("MMORPG Core (Maven) has been enabled!");
    }

    @Override
    public void onDisable() {
        // 停止時メッセージ
        getLogger().info("MMORPG Core (Maven) has been disabled.");
    }
}