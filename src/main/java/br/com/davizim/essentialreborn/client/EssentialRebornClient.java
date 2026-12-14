package br.com.davizim.essentialreborn.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.resources.Identifier;

public final class EssentialRebornClient implements ClientModInitializer {
    private static KeyMapping openSocial;

    @Override
    public void onInitializeClient() {
        KeyMapping.Category category = KeyMapping.Category.register(
            Identifier.fromNamespaceAndPath("essential_reborn", "social")
        );

        openSocial = KeyMappingHelper.registerKeyMapping(
            new KeyMapping(
                "key.essential_reborn.open_social",
                InputConstants.Type.KEYBOARD,
                InputConstants.KEY_O,
                category
            )
        );

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openSocial.consumeClick()) {
                if (client.gui.screen() == null || client.gui.screen() instanceof TitleScreen) {
                    client.setScreenAndShow(new SocialScreen());
                }
            }
        });
    }
}
