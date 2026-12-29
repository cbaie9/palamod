# AGENTS.md

## Project overview
- Minecraft NeoForge mod `palamod` (Palamod Renew), mod ID `palamod`. Entry point is `src/main/java/palamod/PalamodMod.java`, which wires all registries in `palamod.init`.
- Targets NeoForge `26.3.0.99` / Minecraft `26.3` with Java 25 (`build.gradle`). Branch names can lag the target (`Neoforge-26.1` currently builds against 26.3).
- Single source set (`src/main/java`); client-only code sits alongside common code under `palamod.client`. Mixins must be listed in `src/main/resources/palamod.mixins.json`; coremod hooks are in `src/main/resources/META-INF/accesstransformer.cfg`.
- MCreator project (`palamod.mcreator`, ~2400 `elements/*.mod.json`, `models/`). Generated Java and resources are committed under `src/main/`.

## Commands
- Compile check on Windows: `.\gradlew.bat compileJava`. First run downloads/decompiles Minecraft (~2 min, network required).
- Full jar: `.\gradlew.bat build` (output under `build/libs/`).
- Run dev game: `.\gradlew.bat runClient` or `.\gradlew.bat runServer`; game dir is `run/` (gitignored).
- Java toolchain 25 is auto-provisioned via foojay; local Java may be 21. Leave `java.toolchain` as 25.
- No tests, linter, formatter, or CI exist. `test` task exists but there are no test sources; verify with `compileJava`/`build` and in-game runs.

## MCreator / codebase quirks
- MCreator regeneration is not a Gradle task (`mcreator.gradle` is empty). Editing `elements/*.mod.json` alone does not change a `gradlew` build; `src/` must be regenerated from MCreator.
- Editing generated files directly risks losing changes on regeneration. Custom code belongs in separate elements or inside `// Start of user code block ...` markers (only present in a few files such as `PalamodMod.java`, registry init classes, `neoforge.mods.toml`, `accesstransformer.cfg`).
- `palamod.mcreator` maps elements to their generated files. Hand-written custom elements use `"type": "code"` with `"locked_code": true` (e.g. `CraftEventHandler`, `SmeltXpHandler`) and are safe to edit.
- Most gameplay logic lives in ~1080 generated procedures under `src/main/java/palamod/procedures/`. Generated code is verbose and often uses inline `new Object() { ... }` helpers; match surrounding style instead of broad refactors.
- 1.21+/26.x resource paths are singular: `data/palamod/recipe/`, `loot_table/`, `advancement/`, `tags/`, and item definitions in `assets/palamod/items/`. `assets/palamod/recipes/` is obsolete 1.12-style data (contains `"data":` keys) and unused; do not edit it.
- Player/server state (money, jobs, homes, clicker, backpacks) is persisted as plain JSON files under `FMLPaths.GAMEDIR` (`serverconfig/palamod/...`, `saves/<world>/...`), not NBT or capabilities. Preserve existing paths/formats.
- User-facing text is French-first, with translations in `assets/palamod/lang/{en_us,fr_fr,fr_be}.json`; keep them in sync.
- The worktree commonly carries large in-progress port diffs across `elements/` and generated `src/`; inspect `git status`/`git diff` before cleanup and do not revert broad changes blindly.
