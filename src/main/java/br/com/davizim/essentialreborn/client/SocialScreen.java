package br.com.davizim.essentialreborn.client;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class SocialScreen extends Screen {
    private final SocialTab activeTab;

    public SocialScreen() {
        this(SocialTab.FRIENDS);
    }

    private SocialScreen(SocialTab activeTab) {
        super(Component.literal("Essential Reborn"));
        this.activeTab = activeTab;
    }

    @Override
    protected void init() {
        int tabWidth = 88;
        int gap = 6;
        int totalWidth = tabWidth * SocialTab.values().length + gap * (SocialTab.values().length - 1);
        int left = (this.width - totalWidth) / 2;

        for (int i = 0; i < SocialTab.values().length; i++) {
            SocialTab tab = SocialTab.values()[i];
            int x = left + i * (tabWidth + gap);
            Button button = Button.builder(
                Component.literal((tab == this.activeTab ? "» " : "") + tab.label),
                ignored -> this.minecraft.setScreenAndShow(new SocialScreen(tab))
            ).bounds(x, 68, tabWidth, 20).build();
            this.addRenderableWidget(button);
        }

        this.addRenderableWidget(
            Button.builder(Component.literal("Fechar"), ignored -> this.onClose())
                .bounds(this.width / 2 - 50, this.height - 42, 100, 20)
                .build()
        );
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics) {
        super.extractRenderState(graphics);

        graphics.centeredText(this.font, this.title, this.width / 2, 30, 0xFFFFFFFF);
        graphics.centeredText(
            this.font,
            Component.literal(this.activeTab.heading),
            this.width / 2,
            118,
            0xFFFFFFFF
        );
        graphics.centeredText(
            this.font,
            Component.literal(this.activeTab.description),
            this.width / 2,
            140,
            0xFFB8C2D1
        );
        graphics.centeredText(
            this.font,
            Component.literal("Status: interface local — serviço online ainda não conectado"),
            this.width / 2,
            174,
            0xFFFFD479
        );
        graphics.centeredText(
            this.font,
            Component.literal("As abas já navegam; contas, sincronização e mensagens serão implementadas nas próximas etapas."),
            this.width / 2,
            190,
            0xFFB8C2D1
        );
    }

    private enum SocialTab {
        FRIENDS(
            "Amigos",
            "Seus amigos",
            "A lista de amigos ficará disponível quando o serviço social for configurado."
        ),
        INVITES(
            "Convites",
            "Convites de jogo",
            "Aqui aparecerão convites para entrar em mundos compartilhados."
        ),
        CHAT(
            "Chat",
            "Mensagens",
            "Conversas privadas e em grupo ainda não estão conectadas."
        ),
        COSMETICS(
            "Cosméticos",
            "Seu visual",
            "Cosméticos próprios e emotes serão gerenciados nesta área."
        );

        private final String label;
        private final String heading;
        private final String description;

        SocialTab(String label, String heading, String description) {
            this.label = label;
            this.heading = heading;
            this.description = description;
        }
    }
}
