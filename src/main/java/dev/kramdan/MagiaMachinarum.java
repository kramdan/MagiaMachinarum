package dev.kramdan;

import javax.annotation.Nonnull;

import com.hypixel.hytale.server.core.event.events.player.PlayerReadyEvent;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import com.hypixel.hytale.server.core.util.Config;

import dev.kramdan.commands.ExampleCommand;
import dev.kramdan.config.ExampleConfig;
import dev.kramdan.events.ExampleEvent;

public class MagiaMachinarum extends JavaPlugin {

    private static Config<ExampleConfig> config = null;

    public MagiaMachinarum(@Nonnull JavaPluginInit init) {
        super(init);
        config = this.withConfig("magia_machinarum_config", ExampleConfig.CODEC);
    }

    @Override
    protected void setup() {
        config.save();
        this.getCommandRegistry().registerCommand(new ExampleCommand("example", "An example command"));
        if (getConfig().get().isEnabledWelcomeMessage()) {
            this.getEventRegistry().registerGlobal(PlayerReadyEvent.class, ExampleEvent::onPlayerReady);
        }
    }

    public static Config<ExampleConfig> getConfig() {
        return config;
    }
}