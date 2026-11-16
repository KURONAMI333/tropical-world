# Tropical World

Tropical World adds a **Tropical** world type: a sunlit tropical sea, coral reefs, and scattered islands. Palm groves cover the islands, and shipwrecks, ocean ruins and buried treasure lie in the water and along the shores. It is built on Isekai API.

About 63% of the map is `minecraft:warm_ocean` and 37% is the island biome `ocean_world:tropical_island`. Palms (a curved trunk under eight drooping fronds) grow in groves set by a noise field, with a few umbrella trees where the palms thin out. Oases are `isekai_api:assembled` structures built at generation time from a pool, palms and sugar cane, so each has a different shape. Low reef shelves of stone, cobblestone and andesite lie flush with the water surface just offshore, in water up to 8 blocks deep. A pale haze starts about 80 blocks out and closes by 256.

## Requirements

- Minecraft 1.21.1 with NeoForge.
- Isekai API 3.0.0 or newer, below 4.0.0, as required by the loader metadata.

Select **Tropical World** as the world type when creating a new world. Vanilla terrain is not overwritten, so the JAR can stay installed for other worlds. Worlds made by an earlier version keep the chunks you already explored, but anything not yet generated comes out as vanilla terrain, so the boundary is a visible seam — an older save is best played on the version that created it.

## Build

Run `./gradlew build` with JDK 21. The artifact version comes from `gradle.properties`; choose a published JAR matching your Minecraft version and loader for play.

## License

[All Rights Reserved](LICENSE). Modpack inclusion is allowed without permission or credit.

## Downloads and support

Downloads: [CurseForge](https://www.curseforge.com/minecraft/mc-mods/tropical-world) · [GitHub Releases](https://github.com/KURONAMI333/tropical-world/releases/tag/v1.0.0).

For bugs and questions, comment on the [CurseForge page](https://www.curseforge.com/minecraft/mc-mods/tropical-world) or DM [@kuronami333 on X](https://x.com/kuronami333).

[Source](https://github.com/KURONAMI333/tropical-world) · [License](LICENSE)
