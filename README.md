# RealizmModz Minecraft Mods

## Smart Survival (NeoForge 1.21.1)

A small, server-friendly quality-of-life mod. **First implemented feature:** configurable tool durability protection: block breaking is cancelled when the held damageable tool reaches the configured remaining-durability threshold. Creative-mode players are exempt.

### Build
Requires Java 21 and Gradle 8.10.2. Run `gradle build` and find the JAR in `build/libs/`. GitHub Actions also attempts a build on every push and uploads the JAR if successful.

### Configuration
On first load, edit `config/smartsurvival-common.toml`: `protectTools` and `minimumDurability`.

### Status
Initial development snapshot, **not yet verified in Minecraft**. Inventory sorting, vein mining, and tree felling are planned, not implemented. Please test on a backed-up world before using on a server.

### Distribution
Public source and mod builds; Patreon may support development but access to Minecraft mods must comply with Minecraft's current commercial rules.
