package ru.absolute.simpleOnlineChecker;

import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.JDABuilder;
import net.dv8tion.jda.api.OnlineStatus;
import org.bukkit.Bukkit;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.ArrayList;
import java.util.Collection;

public final class SimpleOnlineChecker extends JavaPlugin {

    private FileConfiguration config = getConfig();
    private JDA jda;
    private String token = this.config.getString("token");


    @Override
    public void onEnable() {
        // Plugin startup logic
        saveDefaultConfig();
        if (token == null || token.equals("")) {
            getLogger().severe("Please check config.yml!");
            return;
        }
        jda = JDABuilder.createDefault(token)
                .setStatus(OnlineStatus.ONLINE)
                .addEventListeners(new OnlineCommand())
                .build();

        jda.updateCommands().addCommands(
                net.dv8tion.jda.api.interactions.commands.build.Commands.slash("online", "Check current online")
        ).queue();
        getLogger().info("SimpleOnlineChecker enabled!");

    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic

        getLogger().info("SimpleOnlineChecker disabled!");

    }







}
