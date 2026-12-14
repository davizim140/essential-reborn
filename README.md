# Essential Reborn

Independent Fabric mod project for Minecraft Java Edition **26.4**, built with **Java 25**.

Essential Reborn is a clean-room project. It does not reuse Essential Mod code, impersonate Microsoft/Mojang accounts, forge authentication tokens, or bypass official account checks. Online features will use a separately operated service and user-created identities. Offline/local features will remain available without that service.

## Current status

**Milestone 0.2.0 — first social interface**

- [x] Fabric/Loom project structure
- [x] Minecraft 26.4 and Java 25 configuration
- [x] Mod metadata and main entrypoint
- [x] Initial `/essentialreborn`, `/essentialreborn help`, and `/essentialreborn status` commands
- [ ] CI build verification for the social interface
- [x] In-game social screen with Friends, Invites, Chat and Cosmetics tabs
- [ ] Local profile and settings
- [ ] Friends and presence service
- [ ] Private and group chat
- [ ] World invitations and connectivity
- [ ] Cosmetics and emotes
- [ ] Screenshot sharing

The current build includes a navigable local social interface (press **O** in a world). Its tabs are UI foundations only: friends, invitations, chat, accounts, synchronization and cosmetics are not connected to an online service yet.

## Requirements

- Minecraft Java Edition 26.4
- Java 25
- Fabric Loader 0.20.1 or newer
- Fabric API 0.169.4+26.4

## Build

With Gradle 9.8 and JDK 25 installed:

```bash
gradle build
```

The remapped mod JAR is produced in `build/libs/`.

## Install

Copy the remapped JAR and the matching Fabric API JAR into the Minecraft instance's `mods` folder.

## Commands

- `/essentialreborn`
- `/essentialreborn help`
- `/essentialreborn status`

## Development principles

- Independent implementation; no copied Essential source or assets.
- No fake Microsoft/Mojang login or token handling.
- Explicit consent for world sharing and network connections.
- Secure-by-default privacy and block/report controls.
- Backend is optional for local-only functionality.

## License

MIT. See [LICENSE](LICENSE).
