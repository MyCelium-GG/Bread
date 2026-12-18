# Changelog

All notable changes to Bread are documented here.
The format follows [Keep a Changelog](https://keepachangelog.com/en/1.1.0/).
Bread is versioned semantically (`MAJOR.MINOR.PATCH`).
It runs on Minecraft 26.4 (Fabric only for now), 26.3, 26.2 and 26.1 (Fabric + Forge + NeoForge, Java 25) and requires
[Mycel](https://github.com/MyCelium-GG/MyCel-Lib) (`my.celium.org`).

## [1.3.4] - 2026-12-18

### Changed
- NeoForge and Forge: also for Minecraft 26.4.1.
- Requires Mycel 1.9.2 or newer.

### Fixed
- NeoForge 26.4: no more crash at startup on NeoForge 26.4.0.6-beta and newer (NeoForge renamed the HUD event the mod draws with).
- Forge 26.4: no more crash at startup on Forge 26.4-67.0.6 and newer, which includes Forge for 26.4.1 (Forge removed the call the mod used to add its settings screen).

## [1.3.3] - 2026-12-17

### Changed
- Fabric: also for Minecraft 26.4.1 (the 26.4 jar runs on it unchanged).
- Requires Mycel 1.9.1 or newer.

## [1.3.2] - 2026-12-11

### Added
- Forge support on Minecraft 26.4.

### Changed
- Requires Mycel 1.8.2 or newer.

## [1.3.1] - 2026-12-09

### Added
- NeoForge support on Minecraft 26.4.

### Changed
- Requires Mycel 1.8.1 or newer.

## [1.3.0] - 2026-12-08

### Added
- Minecraft 26.4 support on Fabric. Forge and NeoForge follow as soon as they support 26.4.

### Changed
- Requires Mycel 1.8.0 or newer.

## [1.2.0] - 2026-11-19

### Added
- In 11 languages: English, German, Spanish, French, Dutch, Brazilian Portuguese, Russian, Polish, Italian, Japanese and Simplified Chinese.
- Installed without Mycel, the game still starts: Bread stays off and tells players in chat that Mycel is missing, with a download link.

### Changed
- Needs Mycel 1.7.0.

## [1.1.1] - 2026-11-07

### Added
- Name tags of far-away mobs are not drawn (past 32 blocks, players keep theirs): text is costly in farms full of named mobs.
- The enchantment shimmer on far-away items and in item frames is skipped (past 24 blocks), one draw pass less per item.
- Coordinates overlay: your position, facing and biome in the FPS counter's corner. Turn it on with `/bread coords` or the Coords button in `/bread`.
- Both distances are new settings (`name_tag_distance`, `glint_distance`, 0 = vanilla), stretch while zooming and show up in `/bread info`.

## [1.0.0] - 2026-11-06

### Added
- Mobs, chests, signs and item frames fully behind walls are not drawn (checked on a background thread; off when Entity Culling is installed).
- Distance limits for item frames, paintings, armor stands, dropped items, signs, banners and heads; far mobs skip armor and held items; far dropped stacks are drawn as one item; far items are drawn flat. Zooming stretches every limit.
- A particle cap, lighter client physics for dropped items and XP orbs, larger merge distances for items and XP orbs on the server, and an FPS limit while the window is in the background.
- Zoom on C (rebindable), scroll to zoom further.
- FPS counter, in any corner.
- `/bread` with a menu, `/bread info` (what was skipped in the last frame), `fps`, `on`, `off`, `config`, `toggle` and `set`.
- Tweaks: right-click harvest, double doors, ladder extending, bone meal on sugar cane and cactus, shovel back to dirt, villagers on leads, Feather Falling saves crops, pumpkins back on snow golems.
- Anonymous stats (which features are on, the number settings, FPS, how often features are used) so we know what to improve. They follow your answer on Mycel's stats screen; nothing else is asked. What is sent: https://wiki.mycelium-gg.org/privacy#stats-bread
