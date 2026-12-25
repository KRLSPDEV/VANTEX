# VANTEX Performance Client

**A custom Minecraft Java client focused on efficient rendering, genuine FPS improvements, and smooth gameplay.**

VANTEX targets **Minecraft Java Edition 1.21.11**, Java 21, and Fabric. The project is building its own performance systems and interface rather than simply bundling a collection of existing optimization mods.

## Implemented

### Particle distance culling

- Skips drawing billboard particles beyond a configurable camera distance.
- Particles continue ticking normally; only their rendering is skipped.
- Default maximum distance: **96 blocks**.
- Set `particleDistanceCulling=false` or `maxParticleDistance=0` in `config/vantex.properties` to disable the feature.
- The setting is loaded at startup; restart Minecraft after editing the file.

This is a configurable visibility/performance trade-off, not a guaranteed FPS increase. The actual effect depends on the world, particle count, graphics hardware, and other installed mods.

## Project goals

- Genuine performance improvements; no fake FPS reporting.
- Preserve the user's chosen render distance.
- Avoid unnecessary visual-quality reductions.
- Keep background work lightweight.
- Support desktop controls and investigate touchscreen-friendly layouts.

## Roadmap

1. **Foundation** — Fabric client entrypoint and automated builds.
2. **Particle culling** — configurable render-distance culling (first implementation).
3. **Entity visibility** — profile and optimize entity rendering.
4. **Chunk and render pipeline** — measure bottlenecks before optimizing.
5. **VANTEX interface** — performance dashboard and in-game settings.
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

The initial Fabric scaffold and first particle culling implementation are committed. The GitHub Actions build must pass and the feature still needs in-game testing before it can be considered verified.

## License

MIT. See [LICENSE](LICENSE).
