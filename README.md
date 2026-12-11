# Mount UI Fix

Keeps your hunger and experience bars on screen while riding, with mount hearts and air bubbles stacked above them.

- **Hunger while riding:** vanilla hides the hunger bar whenever your mount shows its hearts. Mount UI Fix keeps it,
  and draws the mount's hearts one row higher, with the air bubbles above them.
- **Experience while riding:** on a horse, camel or other jumping mount, the experience bar and level stay on screen.
  The jump bar takes their place only while you charge a jump.
- Client-side only. Both features can be switched off in `config/mountuifix-client.toml`.
- Requires [TxniLib](https://modrinth.com/mod/txnilib) (and Fabric API on Fabric).

Built from one source tree for Fabric, NeoForge and Forge across Minecraft versions with
[Stonecutter](https://stonecutter.kikugie.dev/). See
`dev/playtest/README.md` for the automated playtests.

| Minecraft | Loaders |
|---|---|
| 26.4 | Fabric, NeoForge |
| 26.1.2 | Fabric, NeoForge |
| 1.21.1 | Fabric, NeoForge |
| 1.20.1 | Fabric, Forge |

## Building

Needs JDK 25 for Gradle (other JDKs are downloaded as needed).

```
./gradlew dist          # all jars into dist/
./gradlew :26.4-fabric:runClient
```
