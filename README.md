# RealizmModz — Smart Survival

Minecraft Java 1.21.1 / NeoForge 21.1 / Java 21

## Features (development)

- **Tool protection:** Cancels block breaks with damageable tools at or below the configured remaining durability. Includes a localized action-bar warning.
- **Sneak vein mining (new, experimental):** Sneak while breaking a vanilla ore to mine adjacent blocks of the *same* ore type, including diagonals, with a configurable cap (default 16 blocks). Uses player break logic for drops and tool wear; does not intentionally load distant chunks.
- **Server-side configuration:** `config/smartsurvival-common.toml`.

Vein mining is **not yet gameplay-tested**. Do not use on important worlds without a backup.

## Build

Install Java 21 and Gradle 8.10.2, then run `gradle build`. The JAR will appear in `build/libs/`. GitHub Actions builds on pushes and provides a downloadable workflow artifact when successful.

## Roadmap

- Verify vein mining in single-player and on dedicated servers.
- Add configurable tree felling with safeguards.
- Add inventory organization.
- Add automated test coverage and release packaging.

## Distribution

Public mod and source; Patreon support should follow Minecraft's commercial usage guidelines. No paid mod access is promised.
