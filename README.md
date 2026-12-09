# Revamped Warp Menu

A 3D map of the SkyBlock islands (and the Rift) that opens instead of Hypixel's Fast Travel menu.

![The warp map](screenshots/warp-map.webp)
![The Rift map](screenshots/rift-map.webp)

- Animated portals and islands that grow when you hover them, with a white outline.
- Warps always visible, or hide the ones you haven't unlocked.
- Learns which warps you have unlocked, per profile.
- A map of the Rift too, in place of Porhtal's menu.
- Nebula background or a plain dark color.

Options: the "⚙ Settings" button of the map, or `config/revamped_warp_menu.json`.

## Part of Kai

This is the warp menu of **[Kai](https://modrinth.com/project/kai-skyblock)**, my Hypixel SkyBlock mod, on its own for
anyone who only wants the map. The full mod, with trackers, Diana, slayer, fishing, auction house and many more
quality of life features, is on Modrinth: **https://modrinth.com/project/kai-skyblock**
(source: [JsKaito/kai](https://github.com/JsKaito/kai)).

## Requirements

Minecraft 26.3, Fabric Loader, Fabric API and Fabric Language Kotlin. Don't install it together with Kai: Kai
already includes this menu.

## Build

JDK 25: `./gradlew build`. The jar is in `build/libs`.

License: LGPL-2.1. See [CREDITS.md](CREDITS.md) for the images.
