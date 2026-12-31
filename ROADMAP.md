# Dead Horizon: architecture and roadmap

## Package layout (src/main/java/com/yourname/deadhorizon)

    DeadHorizon.java      main mod class
    registry/             DeferredRegister classes (items, blocks, entities, sounds, menus)
    config/               server and client config
    network/              SimpleChannel and packets
    capability/           infection, bleeding, thirst
    entity/zombie/        zombie types
    entity/ai/            noise, light, horde, breaking and climbing goals
    entity/projectile/    bullets
    entity/vehicle/       bike, car, tank
    item/                 guns, melee, armor, medical
    block/                traps and barricades
    building/             blueprints, placement, structure health
    worldgen/             structure processors and features
    event/                moon events and game event handlers
    client/               HUD, renderers, models, keybinds, fog
    data/                 data generators

Assets go in src/main/resources/assets/deadhorizon, and data (recipes, loot, structures) in data/deadhorizon.

## Phases (each ends with something you can test in game)

1. Core: main class, registries, networking, config, creative tab, data generators.
2. Zombies and medical: noise and light attraction, hordes, block breaking, climbing, infection, bleeding, thirst, bandages, antibiotics.
3. Guns and melee: bullets, ammo, reloading, recoil, jamming, melee reach and durability.
4. Traps and armor: barbed wire, spikes, landmines, barricades, tactical gear.
5. Building: ghost preview, grid snapping, material costs, structure health.
6. World generation: Jigsaw POIs, loot tables, ruin details.
7. Atmosphere: fog, ambience, Blood Moon, Blue Moon.
8. Vehicles: bike, car, then tank with turret; fuel and storage.
9. HUD: ammo, status, moon event, build materials.

## Things you will need to supply or plan for

- Models, textures, animations (Blockbench) and sound files. Code can't replace these.
- Structure .nbt files, built in game with structure blocks.
- Curios is left out for now. Add it only if you want separate gear slots.
