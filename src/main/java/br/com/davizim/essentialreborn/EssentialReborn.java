package br.com.davizim.essentialreborn;

import com.mojang.brigadier.Command;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.server.command.CommandManager;
import net.minecraft.text.Text;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Main entrypoint for Essential Reborn.
 *
 * The first milestone deliberately keeps social features local and transparent.
 * Online accounts, friends and world invitations will use the project's own
 * backend and will not impersonate Mojang/Microsoft authentication.
 */
public final class EssentialReborn implements ModInitializer {
    public static final String MOD_ID = "essential_reborn";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Essential Reborn {} initialized", "0.1.0");
        registerCommands();
    }

    private void registerCommands() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
            dispatcher.register(
                CommandManager.literal("essentialreborn")
                    .executes(context -> {
                        context.getSource().sendFeedback(
                            () -> Text.literal("Essential Reborn 0.1.0 — use /essentialreborn help"),
                            false
                        );
                        return Command.SINGLE_SUCCESS;
                    })
                    .then(CommandManager.literal("help")
                        .executes(context -> {
                            context.getSource().sendFeedback(
                                () -> Text.literal(
                                    "Essential Reborn commands: /essentialreborn, "
                                    + "/essentialreborn status. Social features are being built."
                                ),
                                false
                            );
                            return Command.SINGLE_SUCCESS;
                        })
                    )
                    .then(CommandManager.literal("status")
                        .executes(context -> {
                            context.getSource().sendFeedback(
                                () -> Text.literal(
                                    "Essential Reborn is loaded. Social backend: not configured."
                                ),
                                false
                            );
                            return Command.SINGLE_SUCCESS;
                        })
                    )
            )
        );
    }
}
