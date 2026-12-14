package br.com.davizim.essentialreborn.client;

import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Properties;
import java.util.UUID;

/**
 * Offline contact book. Entries are local placeholders until a trusted
 * Essential Reborn account service is available.
 */
public final class LocalFriendStore {
    private static final Path FILE = FabricLoader.getInstance()
        .getConfigDir().resolve("essential-reborn").resolve("friends.properties");
    private static final LocalFriendStore INSTANCE = load();

    private final List<FriendEntry> friends = new ArrayList<>();

    private LocalFriendStore() {}

    public static LocalFriendStore get() {
        return INSTANCE;
    }

    public synchronized List<FriendEntry> getFriends() {
        return Collections.unmodifiableList(new ArrayList<>(friends));
    }

    public synchronized boolean addFriend(String displayName) {
        if (displayName == null) return false;
        String name = displayName.trim();
        if (name.isEmpty() || name.length() > 24) return false;
        if (friends.stream().anyMatch(friend -> friend.displayName.equalsIgnoreCase(name))) return false;
        friends.add(new FriendEntry(UUID.randomUUID(), name, false));
        if (save()) return true;
        friends.remove(friends.size() - 1);
        return false;
    }

    public synchronized boolean removeFriend(UUID id) {
        int index = indexOf(id);
        if (index < 0) return false;
        FriendEntry removed = friends.remove(index);
        if (save()) return true;
        friends.add(index, removed);
        return false;
    }

    public synchronized boolean setBlocked(UUID id, boolean blocked) {
        int index = indexOf(id);
        if (index < 0) return false;
        FriendEntry previous = friends.get(index);
        friends.set(index, new FriendEntry(previous.id, previous.displayName, blocked));
        if (save()) return true;
        friends.set(index, previous);
        return false;
    }

    private int indexOf(UUID id) {
        for (int i = 0; i < friends.size(); i++) {
            if (friends.get(i).id.equals(id)) return i;
        }
        return -1;
    }

    private static LocalFriendStore load() {
        LocalFriendStore store = new LocalFriendStore();
        if (!Files.isRegularFile(FILE)) return store;
        Properties properties = new Properties();
        try (Reader reader = Files.newBufferedReader(FILE)) {
            properties.load(reader);
            int count = Integer.parseInt(properties.getProperty("count", "0"));
            for (int i = 0; i < Math.min(count, 500); i++) {
                String prefix = "friend." + i + ".";
                try {
                    UUID id = UUID.fromString(properties.getProperty(prefix + "id", ""));
                    String name = properties.getProperty(prefix + "name", "").trim();
                    boolean blocked = Boolean.parseBoolean(properties.getProperty(prefix + "blocked", "false"));
                    if (!name.isEmpty() && name.length() <= 24) {
                        store.friends.add(new FriendEntry(id, name, blocked));
                    }
                } catch (IllegalArgumentException ignored) {
                    // Skip a malformed entry without losing the remaining contacts.
                }
            }
        } catch (IOException | NumberFormatException exception) {
            System.err.println("[Essential Reborn] Não foi possível carregar contatos locais: " + exception.getMessage());
        }
        return store;
    }

    private synchronized boolean save() {
        try {
            Files.createDirectories(FILE.getParent());
            Properties properties = new Properties();
            properties.setProperty("count", Integer.toString(friends.size()));
            for (int i = 0; i < friends.size(); i++) {
                FriendEntry friend = friends.get(i);
                String prefix = "friend." + i + ".";
                properties.setProperty(prefix + "id", friend.id.toString());
                properties.setProperty(prefix + "name", friend.displayName);
                properties.setProperty(prefix + "blocked", Boolean.toString(friend.blocked));
            }
            try (Writer writer = Files.newBufferedWriter(FILE)) {
                properties.store(writer, "Essential Reborn local contacts");
            }
            return true;
        } catch (IOException exception) {
            System.err.println("[Essential Reborn] Não foi possível salvar contatos locais: " + exception.getMessage());
            return false;
        }
    }

    public static final class FriendEntry {
        private final UUID id;
        private final String displayName;
        private final boolean blocked;

        private FriendEntry(UUID id, String displayName, boolean blocked) {
            this.id = id;
            this.displayName = displayName;
            this.blocked = blocked;
        }

        public UUID getId() { return id; }
        public String getDisplayName() { return displayName; }
        public boolean isBlocked() { return blocked; }
    }
}
