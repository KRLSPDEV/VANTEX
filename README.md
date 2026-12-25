# VANTEX Performance Client

**A custom Minecraft Java client focused on efficient rendering, genuine FPS improvements, and smooth gameplay.**

VANTEX targets **Minecraft Java Edition 1.21.11**, Java 21, and Fabric. The project is building its own performance systems and interface rather than simply bundling a collection of existing optimization mods.

## Implemented features

### Particle distance culling

- Skips drawing billboard particles beyond a configurable camera distance.
- Particles continue ticking normally; only their rendering is skipped.
- Default maximum distance: **96 blocks**.

### Entity distance culling

- Adds a separate visibility limit for rendered entities.
- Uses the renderer's camera-distance measurement and leaves vanilla frustum checks intact.
- Default maximum distance: **128 blocks**.
- Does **not** change chunk render distance or world simulation distance.

Both features are configurable in `config/vantex.properties`. Set the corresponding `*DistanceCulling=false` option or set its maximum distance to `0` to disable that culling rule. Changes are loaded at game startup; restart Minecraft after editing the file.

These are configurable visibility/performance trade-offs, not guaranteed FPS increases. Their actual effect depends on the scene, entity/particle counts, graphics hardware, and other installed mods.

### Hostile Mob Hide\n\n- Optional `hostileMobHide` setting, disabled by default.\n- Uses short cached block line-of-sight checks on hostile mobs only. A hostile mob is kept visible when one of its sampled body points has a clear view.\n- The vanilla camera frustum test still runs first; this feature does not hide mobs based on distance.\n- Hostile mob AI, sounds, ticking, and world simulation are unchanged.\n\n### Live VANTEX menu and monitor

- Open the in-game VANTEX panel with **Right Shift**.
- Toggle particle and entity distance culling and adjust their configured ranges.
- View the game's current FPS and Java heap memory usage (used, allocated, and maximum).
- The monitor reads Minecraft's FPS counter and JVM memory values; it does not generate estimated or boosted FPS figures.

## Project goals

- Genuine performance improvements; no fake FPS reporting.
- Preserve the user's chosen chunk render distance.
- Avoid unnecessary visual-quality reductions.
- Keep background work lightweight.
- Support desktop controls and investigate touchscreen-friendly layouts.

## Roadmap

1. **Foundation** — Fabric client entrypoint and automated builds.
2. **Visibility systems** — configurable particle and entity distance culling.
3. **Occlusion research** — profile safe ways to skip hidden work without expensive per-frame checks.
4. **Chunk and render pipeline** — measure bottlenecks before optimizing.
5. **VANTEX interface** — Right Shift menu, culling controls, live FPS and Java heap monitor.
6. **Compatibility testing** — Sodium, Iris, MobileGlues, Android launchers, and graphics drivers.

## Build

Requirements:
- Java Development Kit 21
- Gradle 9.x
- Internet access for first-time dependency downloads

Run:

```bash
gradle build
```

The distributable remapped JAR is written to `build/libs/`.

## Current status

The particle and entity distance-culling implementations are committed. GitHub Actions is checking the latest changes; the code is not considered verified until that build passes and the mod is tested in Minecraft.

## License

MIT. See [LICENSE](LICENSE).
