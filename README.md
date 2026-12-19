<div>
<h1 style="margin: 0;font-weight: 700;font-family:-apple-system,BlinkMacSystemFont,Segoe UI,Helvetica,Arial,sans-serif,Apple Color Emoji,Segoe UI Emoji">OneCore</h1>

![licence](https://img.shields.io/badge/License-GPL-brightgreen)
[![Minecraft Version](https://img.shields.io/badge/Minecraft-26.3+-brightgreen.svg)]()

Core plugin for any type of server

A comprehensive essential commands plugin for Minecraft servers, providing core functionality and utilities.

## Features

- Advanced chat management with mentions and formatting
- Integrated economy system (OneEconomy, works through Vault)
- Complete teleportation system (homes, warps, spawn, tpa, back)
- Sign editing capabilities
- Per Player World management (weather, time)
- God mode & vanish
- View and edit inventories & ender chests, also from offline players
- Extra WorldGuard flags
- Offline support for most commands

## Requirements

- Paper 26.3 or newer (Spigot is not supported)
- Java 25
- Optional: Vault (economy), PlaceholderAPI, WorldGuard

## Installation

1. Download the latest OneCore.jar
2. Place it in your server's `plugins` folder
3. Restart your server
4. Configure the plugin

## Building
1. git clone https://github.com/Zoltus/OneCore.git
2. Make sure you have at least JDK 25
3. mvn clean package
4. onecore-\<version>.jar goes to your target folder

## Utilities
- Mentions (with sound)
- Chat colors
- Minimessage support
- Backup system (stats, playerdata & database)
- Chat formatting
- Placeholder API Support
- Sign edit (Shift + swap hand key (F) while looking at a sign)
- Sign colors
- Teleport delay, cancelled on movement or damage
- Safe teleporting (finds a safe spot nearby)
- Teleporting with mounts & leashed animals
- First join spawn & force spawn on join
- Join & quit messages
- Home limits with permissions
- Kicked for spamming bypass
- WorldGuard region tab completion
- Console filter
- Everything customizable including lang, command nodes/permissions/aliases
- Every command can be disabled in commands.yml

## Commands

| Command                          | Arguments                                              | Permissions                                                                                   | Offline Support |
|----------------------------------|--------------------------------------------------------|-----------------------------------------------------------------------------------------------|-----------------|
| /back                            | \<player>                                              | onecore.back<br>onecore.back.other                                                            | false           |
| /broadcast | \<msg>                                                 | onecore.broadcast                                                                             | -               |
| /clearchat                       | -                                                      | onecore.clearchat                                                                             | -               |
| /setspawn                        | \<location>                                            | onecore.setspawn                                                                              | -               |
| /setfirstjoinspawn               | \<location>                                            | onecore.set-first-join-spawn                                                                  | -               |
| /setwarp                         | \<name>                                                | onecore.setwarp                                                                               | -               |
| /delwarp                         | \<name>                                                | onecore.delwarp                                                                               | -               |
| /feed                            | \<player>                                              | onecore.feed<br>onecore.feed.other                                                            | true            |
| /fly                             | \<player> \<true/false>                                | onecore.fly<br>onecore.fly.other                                                              | true            |
| /gamemode                        | \<mode> \<player>                                      | onecore.gamemode<br>onecore.gamemode-other<br>onecore.gamemode.\<mode>                        | true            |
| /god                             | \<player>                                              | onecore.god<br>onecore.god.other                                                              | true            |
| /heal                            | \<player>                                              | onecore.heal<br>onecore.heal.other                                                            | true            |
| /killall                         | \<type> \<range>                                       | onecore.killall                                                                               | -               |
| /ptime                           | \<time/reset> \<player>                                | onecore.ptime<br>onecore.ptime-other                                                          | false           |
| /pweather                        | \<weather/reset> \<player>                             | onecore.pweather<br>onecore.pweather.other                                                    | false           |
| /onecore reload                  | -                                                      | onecore.reload                                                                                | -               |
| /repair                          | \<hand/offhand/armor/inventory/all> \<player>          | onecore.repair<br>onecore.repair.other                                                        | false           |
| /seen                            | \<player>                                              | onecore.seen                                                                                  | true            |
| /setmaxplayers                   | \<amount>                                              | onecore.setmaxplayers                                                                         | -               |
| /signedit                        | \<set/clear/copy/paste> \<line> \<text>                | onecore.signedit<br>onecore.signedit.\<set/clear/copy/paste><br>onecore.signedit.bypass       | -               |
| /speed                           | \<amount> \<player> \<fly/walk>                        | onecore.speed<br>onecore.speed.other                                                          | true            |
| /time                            | \<time> \<world>                                       | onecore.time                                                                                  | -               |
| /top (Teleport to top block)     | \<player>                                              | onecore.top<br>onecore.top.other                                                              | false           |
| /tp                              | \<player> \<player><br>\<location> \<player>           | onecore.tp<br>onecore.tp.other                                                                | true            |
| /tphere                          | \<player>                                              | onecore.tphere                                                                                | true            |
| /vanish                          | \<player>                                              | onecore.vanish<br>onecore.vanish.other                                                        | false           |
| /weather                         | \<weather> \<world>                                    | onecore.weather                                                                               | -               |
| /balance                         | \<player>                                              | onecore.balance<br>onecore.balance.other                                                      | true            |
| /baltop                          | \<page>                                                | onecore.baltop                                                                                | -               |
| /pay                             | \<player> \<amount>                                    | onecore.pay                                                                                   | true            |
| /economy give                    | \<player> \<amount>                                    | onecore.economy<br>onecore.give                                                               | true            |
| /economy set                     | \<player> \<amount>                                    | onecore.economy<br>onecore.set                                                                | true            |
| /economy take                    | \<player> \<amount>                                    | onecore.economy<br>onecore.set                                                                | true            |
| /economy transfer                | \<player> \<player> \<amount>                          | onecore.economy<br>onecore.transfer                                                           | true            |
| /enderchest                      | \<player>                                              | onecore.enderchest<br>onecore.enderchest.other<br>onecore.enderchest.edit                     | true            |
| /home                            | \<player> \<name>                                      | onecore.home<br>onecore.home.other                                                            | true            |
| /sethome                         | \<player> \<name>                                      | onecore.sethome<br>onecore.sethome.other<br>onecore.sethome.amount.\<amount>                  | true            |
| /delhome                         | \<player> \<name>                                      | onecore.delhome<br>onecore.delhome.other                                                      | true            |
| /msg (disabled by default)       | \<player> \<message>                                   | onecore.msg                                                                                   | false           |
| /invsee   (in progress)          | \<player>                                              | onecore.invsee<br>onecore.invsee.edit                                                         | true            |
| /ping                            | \<player>                                              | onecore.ping<br>onecore.ping.other                                                            | false           |
| /playtime                        | \<player>                                              | onecore.playtime<br>onecore.playtime.other                                                    | true            |
| /spawn                           | \<player>                                              | onecore.spawn<br>onecore.spawn.other                                                          | true            |
| /tpa                             | \<player>                                              | onecore.tpa                                                                                   | false           |
| /tpaccept                        | \<player>                                              | onecore.tpaccept                                                                              | false           |
| /tpahere                         | \<player>                                              | onecore.tpahere                                                                               | false           |
| /tpdeny                          | \<player>                                              | onecore.tpdeny                                                                                | false           |
| /tptoggle                        | -                                                      | onecore.tptoggle                                                                              | -               |
| /warp                            | \<warp> \<player>                                      | onecore.warp<br>onecore.warp.other                                                            | true            |

Economy commands are registered only when Vault is installed and `economy.enabled-hook` is true in config.yml.

## Other Permissions

| Permission                   | Description                                          |
|------------------------------|------------------------------------------------------|
| onecore.mention              | Mention players in chat                              |
| onecore.chat.colors          | Use colors in chat                                   |
| onecore.sign.colors          | Use colors on signs                                  |
| onecore.sign.edit            | Edit signs with Shift + swap hand key                |
| onecore.teleport.bypass      | Teleport without delay                               |
| onecore.teleport.withvehicle | Teleport with the mount you are riding               |
| onecore.teleport.withleash   | Teleport with your leashed animals                   |
| onecore.kick.bypass          | Don't get kicked for spamming                        |

The `onecore.` prefix can be changed with `permission-prefix` in config.yml.

## Placeholders
- `%onecore_baltopname_<rank>%` Name of the player on the baltop rank
- `%onecore_baltopbalance_<rank>%` Balance of the player on the baltop rank

## WorldGuard Flags
- `hanging-physics` Set to deny to stop paintings & item frames from breaking by physics
- `block-break-whitelist` Blocks that can't be broken in the region
- `block-place-whitelist` Blocks that can't be placed in the region

## Adding new Database systems
1. Create class and Implement Database (Look into how SQLiteImpl is done)
2. OneCore.java change this.database = `SQLiteImpl.init(this);` to `this.database = <yourImpl>.init(this);`

</div>
