package br.com.davizim.essentialreborn.client;

import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;
import java.util.UUID;

/**
 * Stores an Essential Reborn identity that is independent from the
 * Minecraft/Microsoft account identity.
 */
public final class LocalProfileStore {
    private static final String DEFAULT_NAME = "Jogador";
    private static final Path FILE = FabricLoader.getInstance()
        .getConfigDir()
        .resolve("essential-reborn")
        .resolve("profile.properties");

    private static final LocalProfileStore INSTANCE = load();

    private final UUID profileId;
    private String displayName;

    private LocalProfileStore(UUID profileId, String displayName) {
        this.profileId = profileId;
        this.displayName = displayName;
    }

    public static LocalProfileStore get() {
        return INSTANCE;
    }

    public UUID getProfileId() {
        return profileId;
    }

    public String getDisplayName() {
        return displayName;
    }

    public synchronized boolean setDisplayName(String displayName) {
        if (displayName == null) return false;
        String normalized = displayName.trim();
        if (normalized.isEmpty() || normalized.length() > 24) return false;

        String previous = this.displayName;
        this.displayName = normalized;
        if (save()) return true;

        this.displayName = previous;
        return false;
    }

    private static LocalProfileStore load() {
        try {
            if (Files.isRegularFile(FILE)) {
                Properties properties = new Properties();
                try (Reader reader = Files.newBufferedReader(FILE)) {
                    properties.load(reader);
                }

                UUID id;
                try {
                    id = UUID.fromString(properties.getProperty("profileId", ""));
                } catch (IllegalArgumentException exception) {
                    id = UUID.randomUUID();
                }

                String name = properties.getProperty("displayName", DEFAULT_NAME).trim();
                if (name.isEmpty() || name.length() > 24) name = DEFAULT_NAME;

                LocalProfileStore profile = new LocalProfileStore(id, name);
                if (!properties.getProperty("profileId", "").equals(id.toString())) {
                    profile.save();
                }
                return profile;
            }
        } catch (IOException exception) {
            System.err.println("[Essential Reborn] Não foi possível ler o perfil local: " + exception.getMessage());
        }

        LocalProfileStore profile = new LocalProfileStore(UUID.randomUUID(), DEFAULT_NAME);
        profile.save();
        return profile;
    }

    private synchronized boolean save() {
        try {
            Files.createDirectories(FILE.getParent());
            Properties properties = new Properties();
            properties.setProperty("profileId", profileId.toString());
            properties.setProperty("displayName", displayName);
            try (Writer writer = Files.newBufferedWriter(FILE)) {
                properties.store(writer, "Essential Reborn local profile");
            }
            return true;
        } catch (IOException exception) {
            System.err.println("[Essential Reborn] Não foi possível salvar o perfil local: " + exception.getMessage());
            return false;
        }
    }
}
