![Bread](docs/img/page/title.png)

<p align="center">
  <a href="https://www.curseforge.com/minecraft/mc-mods/bread-fps"><img src="https://img.shields.io/curseforge/dt/1787829?style=flat-square&logo=curseforge&logoColor=white&label=downloads&color=F16436" alt="CurseForge downloads"></a>
  <a href="https://www.curseforge.com/minecraft/mc-mods/bread-fps/files"><img src="https://img.shields.io/badge/Minecraft-26.1%20--%2026.4-62B47A?style=flat-square" alt="Minecraft 26.1 to 26.4"></a>
  <img src="https://img.shields.io/badge/loaders-Fabric%2C%20Forge%2C%20NeoForge-1E88E5?style=flat-square" alt="Fabric, Forge, NeoForge">
  <img src="https://img.shields.io/badge/side-client%20%2B%20server-8E44AD?style=flat-square" alt="Client, plus server for the tweaks">
  <img src="https://img.shields.io/badge/Java-25-E76F00?style=flat-square&logo=openjdk&logoColor=white" alt="Java 25">
  <a href="https://www.curseforge.com/minecraft/mc-mods/mycel"><img src="https://img.shields.io/badge/requires-Mycel-F16436?style=flat-square&logo=curseforge&logoColor=white" alt="Requires Mycel"></a>
  <a href="https://wiki.mycelium-gg.org/bread/"><img src="https://img.shields.io/badge/docs-wiki-0A7BBB?style=flat-square" alt="Docs on the wiki"></a>
  <a href="https://github.com/MyCelium-GG/Bread/blob/main/LICENSE"><img src="https://img.shields.io/github/license/MyCelium-GG/Bread?style=flat-square&color=F2C14E" alt="MIT license"></a>
</p>

<p align="center">
  <a href="https://wiki.mycelium-gg.org/bread/"><img src="docs/img/page/b-wiki.png" alt="Wiki" height="45"></a>
  <a href="https://www.curseforge.com/minecraft/mc-mods/mycel"><img src="docs/img/page/b-mycel.png" alt="Get Mycel" height="45"></a>
</p>

![Bread off: 19 FPS, Bread on: 67 FPS, in a base with 1,332 item frames, 300 armored mobs and 1,500 dropped stacks](docs/img/page/compare-base.png)

![What it does](docs/img/page/h-what-it-does.png)

Your game runs fine in the wild, but in your base with all its chests, item frames and animals the FPS drop. Bread fixes exactly that. It stops drawing things you can't see or wouldn't notice, and in our test base that gave about 3 times the FPS.

It also adds a zoom, an FPS counter and a few small things that Minecraft should do by itself. Every feature can be turned off.

![Where the FPS come from](docs/img/page/h-where-the-fps-come-from.png)

Mobs, chests, signs and item frames behind a wall are skipped, because you can't see them anyway. Far away, small details go: the armor on distant mobs, signs you couldn't read, and big piles of dropped items that show as one. Zoom in and all of it is there.

While Minecraft is in the background, it runs at 30 FPS and leaves the rest of your computer alone.

![Benchmark: busy base 36 to 114 FPS, 3.1 times more, and behind a wall 36 to 314 FPS, 8.8 times more](docs/img/page/benchmark.png)

We measured this with Bread off and on in the same run, 40 seconds each. Your numbers depend on your computer and your base. Bread works next to Sodium and Lithium: those speed up the terrain and the game logic, Bread speeds up the things standing in your world.

![Zoom](docs/img/page/h-zoom.png)

Hold **C** to zoom in, and scroll to go further.

![The normal view, and the same view while holding C](docs/img/page/zoom.png)

![Small things that just work](docs/img/page/h-small-things-that-just-work.png)

- Right-click a grown crop to harvest and replant it
- Double doors open together
- Click a ladder with a ladder to make it longer
- Bone meal works on sugar cane and cactus
- A shovel turns paths and farmland back into dirt
- Villagers can be put on a lead
- Boots with Feather Falling don't trample crops
- A sheared snow golem can get its pumpkin back

These need Bread on the server, or your own world. The FPS part, the zoom and the counter work on any server.

![Commands](docs/img/page/h-commands.png)

- `/bread`: opens a menu with every option
- `/bread fps`: shows or hides the FPS counter
- `/bread coords`: shows your coordinates, direction and biome
- `/bread info`: shows what Bread skipped in the last frame

![How to install](docs/img/page/h-how-to-install.png)

Put Bread and Mycel, the small library all our mods use, into your mods folder. On Fabric you also need Fabric API. For the FPS, the zoom and the counter, your own game is enough. The small extras also need it on the server.

- **Minecraft**: 26.1 to 26.4
- **Loaders**: Fabric, Forge and NeoForge
- **Java**: 25
- **Languages**: English, German, Spanish, French, Dutch, Brazilian Portuguese, Russian, Polish, Italian, Japanese, Simplified Chinese

![Settings](docs/img/page/h-settings.png)

The settings are in `config/bread.json`. You can also change them in game: from the mod list, on Fabric with Mod Menu, or with `/mycel set bread`.

| Setting | Default | What it does |
| --- | --- | --- |
| `enabled` | `true` | Master switch for the whole mod. |
| `tweaks.right_click_harvest` | `true` | Right-click grown crops to harvest and replant them. |
| `tweaks.double_doors` | `true` | Double doors open and close together. |
| `tweaks.ladder_extend` | `true` | Click a ladder with a ladder to extend the column. |
| `tweaks.bone_meal_cane_and_cactus` | `true` | Bone meal grows sugar cane and cactus. |
| `tweaks.shovel_path_to_dirt` | `true` | A shovel turns dirt paths and farmland back into dirt. |
| `tweaks.leash_villagers` | `true` | Villagers and wandering traders can be put on a lead. |
| `tweaks.feather_falling_saves_crops` | `true` | Feather Falling boots do not trample farmland. |
| `tweaks.snow_golem_pumpkin` | `true` | Put a carved pumpkin back on a sheared snow golem. |
| `performance.hide_unseen` | `true` | Skip mobs, chests, signs and frames fully behind walls. |
| `performance.decor_entity_distance` | `64` | Blocks away to stop drawing item frames, paintings and armor stands. 0 = vanilla. |
| `performance.dropped_item_distance` | `48` | Blocks away to stop drawing dropped items and XP orbs. 0 = vanilla. |
| `performance.sign_distance` | `32` | Blocks away to stop drawing signs, banners and heads. 0 = vanilla. |
| `performance.far_mob_detail_distance` | `32` | Blocks away to stop drawing armor and held items on mobs. 0 = vanilla. |
| `performance.item_pile_distance` | `16` | Blocks away to draw a dropped stack as one item. 0 = vanilla. |
| `performance.flat_item_distance` | `20` | Blocks away to draw items flat. 0 = vanilla. |
| `performance.name_tag_distance` | `32` | Blocks away to stop drawing name tags of mobs. Players keep theirs. 0 = vanilla. |
| `performance.glint_distance` | `24` | Blocks away to stop drawing the enchantment shimmer on items. 0 = vanilla. |
| `performance.max_particles` | `4000` | Most particles of one kind at once. 0 = vanilla (16384). |
| `performance.fast_dropped_items` | `true` | Your game skips entity collision checks for dropped items and XP orbs. |
| `performance.background_fps` | `30` | FPS limit while the window is not focused. 0 = no limit. |
| `performance.item_merge_radius` | `1.5` | Server: how close dropped items merge (vanilla 0.5). 0 = vanilla. |
| `performance.xp_merge_radius` | `2.0` | Server: how close XP orbs merge (vanilla 0.5). 0 = vanilla. |
| `hud.fps_counter` | `false` | Show the FPS counter. |
| `hud.coordinates` | `false` | Show your coordinates, facing and biome in the same corner. |
| `hud.fps_counter_corner` | `top_left` | `top_left`, `top_right`, `bottom_left` or `bottom_right`. |
| `zoom.zoom` | `true` | Zoom while holding the zoom key (C). |
| `zoom.zoom_level` | `4` | How many times closer the zoom starts. |
| `zoom.zoom_scroll` | `true` | Scroll while zooming to zoom further in or out. |
| `zoom.zoom_smooth` | `true` | Ease the zoom in and out instead of snapping. |

![Anonymous stats](docs/img/page/h-anonymous-stats.png)

Bread can send anonymous stats and errors in its own code. In your own game a screen asks you first, and nothing is sent before you agree. On servers it is on unless the owner sets `shareStats` and `shareErrors` to `false` in `config/mycel.json`. Nothing is sent on the very first start. [What is sent](https://wiki.mycelium-gg.org/privacy#stats-bread)

Every detail is on the wiki.

<p align="center">
  <a href="https://wiki.mycelium-gg.org/bread/"><img src="docs/img/page/b-wiki.png" alt="Wiki" height="45"></a>
  <a href="https://www.curseforge.com/minecraft/mc-mods/mycel"><img src="docs/img/page/b-mycel.png" alt="Get Mycel" height="45"></a>
</p>

![More from MyCelium](docs/img/page/h-more-from-mycelium.png)

<p align="center">
  <a href="https://www.curseforge.com/minecraft/mc-mods/dark-mode"><img src="docs/img/page/b-dark-mode.png" alt="Dark Mode" height="45"></a>
  <a href="https://www.curseforge.com/minecraft/mc-mods/f3-keybinds"><img src="docs/img/page/b-f3-keybinds.png" alt="F3 Keybinds" height="45"></a>
  <a href="https://www.curseforge.com/minecraft/mc-mods/better-server-list"><img src="docs/img/page/b-better-server-list.png" alt="Better Server List" height="45"></a>
</p>
