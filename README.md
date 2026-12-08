# SMP QoL – Quality-of-Life Mod for SMP Servers

SMP QoL is a lightweight quality-of-life (QoL) companion Minecraft mod for SMP (survival multiplayer) servers, built for the Fabric loader. It adds simple utility commands like /whereami, /nearby and /motd, broadcasts a welcome message when players join, and logs entity counts every minute with a warning when the server exceeds 10,000 entities — a handy aid for tracking performance issues caused by farms or mob spawning. The mod works on both dedicated servers and single-player clients.

## Install

1. Install the Fabric loader for Minecraft 26.3 (0.20.1 or newer) and the matching Fabric API.
2. Place the built `smpqol-1.0.0.jar` into your `mods` folder.
3. Start the game or the server. On a dedicated server, the mod only needs to be installed server-side.

## Use

1. `/whereami` — prints your current coordinates and dimension.
2. `/nearby` — lists all players and mobs within 16 blocks, with the distance to each.
3. `/motd` — shows a short server greeting message.
4. When any player joins, everyone receives a welcome message in chat.
5. Once per minute the mod logs the total server entity count to the console; if it exceeds 10,000 entities, a warning is printed suggesting you check farms and mob spawning.

## Note on modpacks

This is a single companion mod, not a full modpack. If you want a complete performance-and-QoL pack, assemble one in a launcher such as Prism Launcher using mods like Sodium, Lithium and FerriteCore from Modrinth — SMP QoL fits nicely alongside them.

---

More Minecraft mod projects by EnderDevelopment: https://github.com/EnderDevelopment

Project page: https://dash.enderdevelopment.com/community/0d825e84-a6da-485d-a35d-e533ec053c9c?utm_source=github&utm_medium=readme&utm_campaign=auto_publish&utm_content=0d825e84-a6da-485d-a35d-e533ec053c9c
