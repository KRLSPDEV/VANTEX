# VANTEX Performance Client

**A custom Minecraft Java client focused on efficient rendering, genuine FPS improvements, and smooth gameplay.**

VANTEX is being developed for **Minecraft Java Edition 1.21.11** using Java 21 and the Fabric toolchain as its client integration layer. The goal is to build VANTEX-owned performance systems and a custom in-game interface rather than simply bundle a collection of existing optimization mods.

## Project goals

- Genuine performance improvements; no fake FPS reporting.
- Preserve the user's chosen render distance.
- Avoid unnecessary visual-quality reductions.
- Keep background work lightweight.
- Support desktop controls and investigate touchscreen-friendly layouts.

## Planned development milestones

1. **Foundation** — client entrypoint, build system, and automated build.
2. **Particle visibility** — profile particle rendering and implement safe, configurable culling.
3. **Entity visibility** — skip work for entities that cannot contribute to the frame.
4. **Chunk and render pipeline** — measure bottlenecks before optimizing.
5. **VANTEX interface** — performance dashboard and focused settings.
6. **Compatibility and testing** — verify supported launchers, graphics backends, and mod combinations.

## Build

Requirements:
- Java Development Kit 21
- Gradle 9.2.1 or compatible
- Internet access for first-time dependency downloads

Run:

```bash
gradle build
```

The distributable JAR is written to `build/libs/`.

## Current status

The repository currently contains the initial Fabric client scaffold and a GitHub Actions build workflow. The performance features are planned and are **not yet implemented**. VANTEX will only claim a feature once it is implemented and tested.

## Compatibility notes

VANTEX is a client-side project. Compatibility with Sodium, Iris, MobileGlues, Android launchers, and specific graphics drivers must be tested feature by feature; it is not guaranteed by the initial scaffold.

## License

MIT. See [LICENSE](LICENSE).
