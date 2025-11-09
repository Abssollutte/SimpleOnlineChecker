package ru.absolute.simpleOnlineChecker;

import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.Collection;

public class OnlineCommand extends ListenerAdapter {
    @Override
    public void onSlashCommandInteraction(@NotNull SlashCommandInteractionEvent event) {
        if (event.getName().equals("online")) {
            Collection<? extends Player> onlinePlayers = Bukkit.getOnlinePlayers();
            event.reply("Online: `" + onlinePlayers.size() + "`" + "\n" + playersToString()).setEphemeral(true)
                    .queue();
        }

    }

    private static String playersToString() {
        Collection<? extends Player> onlinePlayers = Bukkit.getOnlinePlayers();
        StringBuilder result = new StringBuilder();
        for (Player onlinePlayer : onlinePlayers) {
            result.append("`" + onlinePlayer.getName() + "` ");
        }
        if (result.isEmpty()) {
            return "";
        }
        result.deleteCharAt(result.length() - 1);
        return result.toString();
    }
}
