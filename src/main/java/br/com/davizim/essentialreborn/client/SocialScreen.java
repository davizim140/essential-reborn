package br.com.davizim.essentialreborn.client;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class SocialScreen extends Screen {
    private final SocialTab activeTab;
    private EditBox displayNameInput;
    private String profileMessage = "";

    public SocialScreen() {
        this(SocialTab.FRIENDS);
    }

    private SocialScreen(SocialTab activeTab) {
        super(Component.literal("Essential Reborn"));
        this.activeTab = activeTab;
    }

    @Override
    protected void init() {
        int tabWidth = 82;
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

        if (this.activeTab == SocialTab.PROFILE) {
            LocalProfileStore profile = LocalProfileStore.get();
            this.displayNameInput = new EditBox(
                this.font, this.width / 2 - 100, 164, 200, 20,
                Component.literal("Nome de exibição")
            );
            this.displayNameInput.setMaxLength(24);
            this.displayNameInput.setValue(profile.getDisplayName());
            this.addRenderableWidget(this.displayNameInput);

            this.addRenderableWidget(
                Button.builder(Component.literal("Salvar nome"), ignored -> {
                    boolean saved = LocalProfileStore.get().setDisplayName(this.displayNameInput.getValue());
                    this.profileMessage = saved
                        ? "Nome salvo neste computador."
                        : "Nome inválido ou não foi possível salvar.";
                }).bounds(this.width / 2 - 60, 190, 120, 20).build()
            );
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
        if (this.activeTab == SocialTab.PROFILE) {
            LocalProfileStore profile = LocalProfileStore.get();
            graphics.centeredText(this.font, Component.literal("ID próprio: " + profile.getProfileId()),
                this.width / 2, 220, 0xFFB8C2D1);
            graphics.centeredText(this.font, Component.literal(this.profileMessage),
                this.width / 2, 240, 0xFF9FE3B0);
            graphics.centeredText(this.font,
                Component.literal("O nome e o ID ficam salvos somente neste computador."),
                this.width / 2, 258, 0xFFB8C2D1);
        } else {
            graphics.centeredText(
                this.font,
                Component.literal("As abas já navegam; contas, sincronização e mensagens serão implementadas nas próximas etapas."),
                this.width / 2,
                190,
                0xFFB8C2D1
            );
        }
        if (this.activeTab != SocialTab.PROFILE) {
            graphics.centeredText(
                this.font,
                Component.literal("Status: interface local — serviço online ainda não conectado"),
                this.width / 2,
                224,
                0xFFFFD479
            );
        }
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
        ),
        PROFILE(
            "Perfil",
            "Seu perfil Essential Reborn",
            "Identidade local independente da conta Minecraft."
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
