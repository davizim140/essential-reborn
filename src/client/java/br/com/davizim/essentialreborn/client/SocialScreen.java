package br.com.davizim.essentialreborn.client;

import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/**
 * First local UI milestone. Tabs navigate correctly; online data is intentionally
 * marked unavailable until the independent Essential Reborn service is implemented.
 */
public final class SocialScreen extends Screen {
    public enum Tab {
        FRIENDS("Amigos"),
        INVITES("Convites"),
        CHAT("Chat"),
        COSMETICS("Cosméticos");

        private final String label;

        Tab(String label) {
            this.label = label;
        }
    }

    private final Screen parent;
    private final Tab activeTab;

    public SocialScreen(Screen parent, Tab activeTab) {
        super(Component.literal("Essential Reborn"));
        this.parent = parent;
        this.activeTab = activeTab;
    }

    @Override
    protected void init() {
        int center = this.width / 2;
        int top = Math.max(34, this.height / 2 - 92);
        int panelWidth = Math.min(360, this.width - 24);
        int left = center - panelWidth / 2;
        int tabWidth = (panelWidth - 18) / 4;

        for (int i = 0; i < Tab.values().length; i++) {
            Tab tab = Tab.values()[i];
            int x = left + i * (tabWidth + 6);
            this.addRenderableWidget(Button.builder(
                Component.literal((tab == activeTab ? "» " : "") + tab.label),
                button -> this.minecraft.setScreenAndShow(new SocialScreen(parent, tab))
            ).bounds(x, top, tabWidth, 20).build());
        }

        this.addRenderableWidget(Button.builder(
            Component.literal("Essential Reborn • " + activeTab.label), button -> {}
        ).bounds(left, top + 34, panelWidth, 24).build());

        String description = switch (activeTab) {
            case FRIENDS -> "Sua lista de amigos aparecerá aqui.";
            case INVITES -> "Convites para mundos aparecerão aqui.";
            case CHAT -> "Suas conversas privadas aparecerão aqui.";
            case COSMETICS -> "Seus cosméticos e emotes aparecerão aqui.";
        };
        this.addRenderableWidget(Button.builder(
            Component.literal(description), button -> {}
        ).bounds(left, top + 66, panelWidth, 20).build());

        this.addRenderableWidget(Button.builder(
            Component.literal("SERVIÇO ONLINE: NÃO CONECTADO"), button -> {}
        ).bounds(left, top + 96, panelWidth, 20).build());

        this.addRenderableWidget(Button.builder(
            Component.literal("Fechar"), button -> this.onClose()
        ).bounds(center - 50, top + 128, 100, 20).build());
    }

    @Override
    public void onClose() {
        this.minecraft.setScreenAndShow(this.parent);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
