# Essential Reborn

Independent Fabric mod project for Minecraft Java Edition **26.4**, built with **Java 25**.

Essential Reborn is a clean-room project. It does not reuse Essential Mod code, impersonate Microsoft/Mojang accounts, forge authentication tokens, or bypass official account checks. Online features will use a separately operated service and user-created identities. Offline/local features will remain available without that service.

## Current status

**Milestone 0.1.0 — project bootstrap**

- [x] Fabric/Loom project structure
- [x] Minecraft 26.4 and Java 25 configuration
- [x] Mod metadata and main entrypoint
- [x] Initial `/essentialreborn`, `/essentialreborn help`, and `/essentialreborn status` commands
- [ ] CI build verification
- [ ] In-game social screen
- [ ] Local profile and settings
- [ ] Friends and presence service
- [ ] Private and group chat
- [ ] World invitations and connectivity
- [ ] Cosmetics and emotes
- [ ] Screenshot sharing

The current bootstrap is not feature-complete and does not yet provide online multiplayer or an account system.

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
