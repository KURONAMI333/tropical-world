# Changelog

## [3.0.0] — 2026-10-30

Requires Isekai API 3.0.0. World generation and atmosphere colors are unchanged;
the world is now selected as a world type instead of overriding vanilla.

### Changed
- The overworld is no longer replaced through `data/minecraft/**`. The pack
  defines `ocean_world:tropical` (world preset, noise settings, dimension type,
  worldshape) and adds it to the `minecraft:normal` world preset tag, so
  `Tropical` appears in the world type list.
- The worldshape moved from the inline `apply_worldshape` biome modifier to
  `data/ocean_world/isekai/worldshape/tropical.json`, referenced by
  `isekai_api:apply_worldshape_ref`.
- Worlds made by an earlier version keep their explored chunks, but unvisited
  areas now generate vanilla terrain, so the boundary is a visible seam. Play an
  old save on the version that created it.

### Removed
- `data/minecraft/worldgen/noise_settings/overworld.json`
- `data/minecraft/worldgen/world_preset/normal.json`

## [1.1.0] — 2026-08-05

Requires Isekai API 2.x. No world-generation change: `noise_settings` is
untouched (this MOD's overworld document is already its own minified,
non-vanilla shape, so there is nothing to delegate).

### Changed
- Worldshape and biome-source `"type"` ids use the canonical `isekai_api:`
  prefix (the bare `isekai:` prefix is deprecated in Isekai API 2.x).
- The build resolves Isekai API from its raw-URL maven repo, so this repo
  builds without a sibling checkout.

## [1.0.0] — 2026-05-28

First public release. Datapack-only fully-submerged overworld built on Isekai API.

### World transformation
- `data/minecraft/worldgen/noise_settings/overworld.json` — overlay wrapping
  vanilla `final_density` in `min(vanilla, mask_y_range(-64, 30, +1, -1))`.
  Terrain only exists Y=-64..30; above Y=30 is void, water fills up to sea
  level Y=63.
- `data/deep_sea_world/neoforge/biome_modifier/apply_deep_sea.json`:
  - `playable_range` Y=-50..30
  - `surface_anchor: below_fluid` (water)
  - `ore_strategy: linear` — ore Y bands compressed into seabed
  - `default_structure_predicate`: y_in_range(-50,30) AND in_fluid(water)
  - per-structure: ocean_monument / shipwreck / ocean_ruin use in_fluid;
    villages / ancient_city / shipwreck_beached / buried_treasure → never
  - 21 oceanic + adjacent biomes in `applies_to`
- `data/deep_sea_world/neoforge/structure_modifier/apply_deep_sea.json` —
  clears biome filters for excluded land structures.

### Demonstrates
- `isekai_api:mask_y_range` for Y cap
- `isekai:in_fluid` SpatialPredicate
- `isekai:below_fluid` SurfaceAnchor
- `isekai:linear` RemapStrategy

### Known limitations
- "Rare island peaks above sea level" not yet implemented — the hard mask
  forbids terrain above Y=30. A future version could add `step(noise, low=mask, high=full_density)` to allow rare island chunks.
- Player spawn may land in water; bring breathing gear.
