# Create New Age: Reactor Monitor

Shows Create: New Age reactor rod heat and fuel on Create displays, and reads
reactor heat with a handheld Geiger Counter.

Requires Create 6.x and Create: New Age 1.2.0+ on Minecraft 1.21.1 / NeoForge.
Bugs and questions: comment on the [CurseForge page](https://www.curseforge.com/minecraft/mc-mods/create-new-age-reactor-monitor),
or DM [@kuronami333 on X](https://x.com/kuronami333).

## What it does

A Create: New Age reactor rod keeps its heat and fuel inside its block entity.
Without this mod, the only place to see them is the rod's own tooltip, and no
redstone component can react to heat.

- **Display sources.** A Create Display Link attached to a reactor rod offers
  two extra sources: *Reactor Heat* (temperature value plus percent of the
  meltdown point) and *Reactor Fuel* (fuel percent, as a number or a bar).
  Both follow the rod's live values, so a display board updates while the
  reactor runs. Heat is coloured by the same ladder the rod's tooltip uses
  (aqua below 65%, then yellow, gold, red, dark red).
- **Threshold Switch.** A Threshold Switch placed against a reactor rod reads
  its heat between 0 and the meltdown point, so redstone can trip at a chosen
  temperature.
- **Geiger Counter.** Held in either hand, it reads the nearest reactor rod
  within 16 blocks and shows its heat and percent on the action bar every half
  second, or a short "no reactor" line when none is near.

Meltdown point is the rod's own maximum heat times New Age's
`overheatingMultiplier` server config, so changing that config moves the
percent and the colour thresholds with it.

## Crafting

Geiger Counter: brass sheet, two copper circuits, electron tube, redstone.

## Build

```bash
_tools/gw mod-146-newage-reactor-monitor build      # from the root of minecraft-mod-dev
```

Output: `build/libs/newage_reactor_monitor-0.1.0.jar`.

## License

[All Rights Reserved](LICENSE) — modpack inclusion welcome, no credit required.
Create is made by simibubi and contributors; Create: New Age by Antarctic Gardens.
