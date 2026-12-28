# Project direction: Nightshade Client

This repository is the working home for Nightshade Client for Minecraft Java 1.21.11 (Fabric).

## Current repository state
The repository currently contains an unrelated Violet Totem resource-pack/client-effect prototype under `pack/` and `mod/`. Preserve it for now; do not silently delete or overwrite it. Nightshade must be added as a separate, clearly named project area.

## Target
Build a standalone, original Fabric client mod named **Nightshade** for Minecraft Java 1.21.11, Java 21, Fabric Loader 0.18.4+. It may offer feature parity with common client utilities, but must use original implementation and branding. Do not copy Meteor source or assets. No claim that a feature works until implemented and tested.

## Architecture requirements
- Keep Nightshade in its own top-level `nightshade/` Gradle project (or migrate root deliberately in a separate reviewed PR); do not mix it into `mod/` or `pack/`.
- Use Fabric Loom compatible with Gradle 9.2.1 and Minecraft 1.21.11/Yarn mappings.
- Establish a minimal client entrypoint, module registry/lifecycle, typed settings, keybind handling, config persistence, and a lightweight overlay ClickGUI.
- UI style: dark graphite background, restrained violet accents, adjustable opacity, draggable non-fullscreen window, categories and searchable modules.
- All modules must have real lifecycle implementations. Do not add fake toggles/placeholders represented as completed functionality.
- Start with a vertical slice: bootstrap + module framework + keybind + ClickGUI + config save/load + one genuinely working safe render module (e.g. Fullbright or block outline/highlight). Then incrementally add ESP/tracers/storage ESP, movement/player/world modules after each is independently validated.
- Avoid malicious code, credential collection, hidden telemetry, or server-side bypass claims.

## Feature roadmap
1. Foundation: Fabric entrypoint, event/tick/render lifecycle, module metadata/categories, settings, keybinds, JSON config, ClickGUI/HUD.
2. Render: Fullbright, block highlight with selectable block IDs/colors, player/entity ESP, tracers, storage ESP, nametags.
3. Player: Auto Eat, inventory helpers, Auto Totem, Auto Armor, Anti Hunger.
4. Movement: Sprint, Step, Speed, Freecam, Fly, NoClip, Jesus. Clearly document multiplayer/server compatibility and limitations.
5. World/misc: Search, Scaffold, Nuker, macros, profiles.
6. Packaging: reproducible Gradle build, artifact upload, version metadata and installation instructions.

## Build and validation
- Add a dedicated `nightshade` CI workflow that runs on pushes/PRs affecting `nightshade/**`.
- Run `gradle -p nightshade clean build` and structural JAR checks.
- Add unit tests for settings/config serialization and module lifecycle where practical.
- Report compilation, automated tests, and in-game testing separately. CI green is not proof of in-game behavior.
- Keep commits scoped; never force-push or rewrite main history.

## Legal/provenance
Implement independently. Do not copy Meteor's source/assets. If any GPL-licensed source is ever incorporated, stop and document the exact provenance and comply with all applicable license obligations before distribution.

## Immediate task for Codex
Inspect repository and create the initial `nightshade/` Fabric project for 1.21.11. Implement only the foundation vertical slice described above, with working module toggles, keybind, settings/config persistence and usable non-fullscreen translucent violet ClickGUI. Add CI. Do not touch `mod/` or `pack/`. Build and fix until CI succeeds. Include an honest README describing exactly what works and what's still roadmap.