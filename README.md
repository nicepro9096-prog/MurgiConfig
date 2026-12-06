# MurgiConfig

MurgiConfig is the configuration library for **Murgi Client**. It is a fork of [OneConfig](https://github.com/Polyfrost/OneConfig) that keeps the original Java packages (`org.polyfrost.oneconfig`) so existing Fabric/Forge mods that depend on OneConfig never crash.

Players get one screen for every compatible mod's settings. Developers keep the OneConfig config API.

## What players get

- A settings screen with one card per mod, search, and a keybinds page. Right Shift opens it.
- A HUD editor for moving, scaling and restyling the HUD elements of your mods.
- Profiles, which each keep a separate copy of your mod settings.
- Murgi Client theming: dark surfaces `#121216` / `#18181F`, Murgi Red `#E61919`, crisp text `#F2F4F8`.

## Which versions does it support?

- Minecraft 1.8.9 on Ornithe.
- Minecraft 1.21.1–26.3 on Fabric.

MurgiConfig needs [PolyCompose](https://modrinth.com/mod/polycompose) and Fabric Language Kotlin. It also needs Fabric API on Fabric and OSL on Ornithe.

## Building

GitHub Actions compiles every supported Minecraft node on push to `main` (and `v1`) and uploads the jars as artifacts named like `MurgiConfig-1.21.11-fabric.jar`.

To build locally, run the command below with JDK 25 installed. Replace `1.21.11-fabric` with any supported version, such as `1.8.9-ornithe`.

```sh
./gradlew ":minecraft:1.21.11-fabric:build"
```

The mod jar ends up in `minecraft/versions/1.21.11-fabric/build/dist`.

## Licenses

MurgiConfig remains free and open-source under the same terms as upstream OneConfig (LGPLv3 and the Additional Terms Applicable to OneConfig). See [LICENSE](LICENSE).
