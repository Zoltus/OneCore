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
- Pets don't attack other players when pvp is off
- Pet protection, players can't hurt other players' pets
- Pets keep up with their owner when travelling fast or teleporting
- WorldGuard region tab completion
- Console filter
- Everything customizable including lang, command nodes/permissions/aliases
- Every command can be disabled in commands.yml
- Reload all files without a restart with /onecore reload

## Commands

| Command                          | Arguments                                              | Permissions                                                                                   | Offline Support |
|----------------------------------|--------------------------------------------------------|-----------------------------------------------------------------------------------------------|-----------------|
| /back                            | \<player>                                              | onecore.back<br>onecore.back.other                                                            | false           |
| /broadcast | \<msg>                                                 | onecore.broadcast                                                                             | -               |
| /clearchat                       | -                                                      | onecore.clearchat                                                                             | -               |
| /setspawn                        | \<location>                                            | onecore.setspawn                                                                              | -               |
| /setfirstjoinspawn               | \<location>                                            | onecore.set-first-join-spawn                                                                  | -               |
| /setwarp                         | \<name> \<location>                                    | onecore.setwarp                                                                               | -               |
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
| /economy take                    | \<player> \<amount>                                    | onecore.economy<br>onecore.take                                                               | true            |
| /economy transfer                | \<player> \<player> \<amount>                          | onecore.economy<br>onecore.transfer                                                           | true            |
| /enderchest                      | \<player>                                              | onecore.enderchest<br>onecore.enderchest.other<br>onecore.enderchest.edit                     | true            |
| /home                            | \<player> \<name>                                      | onecore.home<br>onecore.home.other                                                            | true            |
| /sethome                         | \<player> \<name>                                      | onecore.sethome<br>onecore.sethome.other<br>onecore.sethome.amount.\<amount>                  | true            |
| /delhome                         | \<player> \<name>                                      | onecore.delhome<br>onecore.delhome.other                                                      | true            |
| /msg        | \<player> \<message>                                   | onecore.msg                                                                                   | false           |
| /reply     | \<message>                                             | onecore.reply                                                                                 | false           |
| /invsee          | \<player>                                              | onecore.invsee<br>onecore.invsee.edit                                                         | true            |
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
| onecore.teleport.withpassengers | Take mobs riding your vehicle along              |
| onecore.teleport.withvillagers | Take villagers riding your vehicle along          |
| onecore.teleport.withleash   | Teleport with your leashed animals                   |
| onecore.kick.bypass          | Don't get kicked for spamming                        |
| onecore.pets.protect.bypass  | Hurt other players' pets                             |

The `onecore.` prefix can be changed with `permission-prefix` in config.yml.

## Placeholders
- `%onecore_baltopname_<rank>%` Name of the player on the baltop rank
- `%onecore_baltopbalance_<rank>%` Balance of the player on the baltop rank

## WorldGuard Flags
- `hanging-physics` Set to deny to stop paintings & item frames from breaking by physics
- `block-break-whitelist` Blocks that can be broken in the region even if building is denied
- `block-place-whitelist` Blocks that can be placed in the region even if building is denied

## Languages

Set `language` in config.yml to `en` or `fi` and use `/onecore reload`. Messages are loaded from `lang_<language>.yml`.

To add your own language, copy `lang_en.yml` to for example `lang_sv.yml`, translate it and set `language: sv`.
Missing messages are filled in English.

## Default Configs

<details>
<summary>config.yml</summary>

```yaml
# Here are the server configs

Data:
  # Language of the messages, loaded from lang_<language>.yml. Included: en, fi
  # To add your own language copy lang_en.yml to for example lang_sv.yml and set this to sv.
  language: fi
  spawn: []
  prefix: '<bold><gradient:blue:#559fff>OneCore</gradient><dark_gray><bold> »</bold><#e6e6e6>'
  # This prefix will be infront of all onecore permissions.
  permission-prefix: onecore.
  # How often player & server data is saved.
  # Baltop also updates after database is updated.
  database:
    save-interval-minutes: 5
  kicked-for-spamming-bypass-permission: kick.bypass
  user-console-filter: true
  default-home-amount: 3
  broadcast:
    sound-enabled: true
    sound: block.note_block.banjo
    # Float, has to contain . Example: 0.5
    sound-volume: 1.0
    sound-pitch: 1.0
  mentions:
    enabled: true
    # Color of the mention
    color: '<#00ff00><bold>'
    # Permission to mention players
    permission: mention
    sound-enabled: true
    sound: block.note_block.banjo
    # Float, has to contain . Example: 0.5
    sound-volume: 1.0
    sound-pitch: 1.0
  chat:
    colors-enabled: true
    color-permission: chat.colors
    formatter-enabled: true
    # To use PlaceholderAPI use {<papi_placeholder>} and make sure you have installed
    # right papi expansions with /papi ecloud download <expansion>.
    # If you want to use % in the format use %% instead.
    # {0} = player
    # {1} = message
    # {vault_prefix} = Example papi placeholder for vault prefix. (/papi ecloud download vault)
    format: '{vault_prefix}<gray>{0}: <white>{1}'
    # If placeholder is empty it causes double spacing. This fixes it.
    remove-doublespaces: true
    # Removes whitespaces from start & end of message
    trim: true
  sign:
    color-permission: sign.colors
    shift-edit-enabled: true
    shift-edit-permission: sign.edit
  teleport:
    cooldown-bypass-permission: teleport.bypass
    delay: 3
    expire: 30
    # If true it resets velocity on command & plugin teleports
    velocity-reset: true
    with-vehicle-permission: teleport.withvehicle
    # Take mobs riding your vehicle along (animals in your boat etc). Needs the vehicle permission too.
    # Other players are never taken along.
    with-passengers-permission: teleport.withpassengers
    # Same for villagers, zombie villagers and wandering traders
    with-villager-passengers-permission: teleport.withvillagers
    with-leash-permission: teleport.withleash
    force-spawn-on-join: false
  pets:
    # Tamed pets (wolves, cats etc.) attack players even when pvp is off.
    # If true they won't attack or target players other than their owner in worlds with pvp off.
    no-player-attack-when-pvp-off: true
    # If true players, their projectiles and their pets can't hurt other players' pets.
    protect-from-other-players: true
    # If true the protection above only applies in worlds with pvp off.
    protect-only-when-pvp-off: true
    # Players with this permission can hurt other players' pets.
    protect-bypass-permission: pets.protect.bypass
    # Pets get left behind when their owner travels fast (boats, elytra...) because
    # they stop moving once their chunk is too far away. If true they are moved to
    # their owner when they fall behind further than follow-fix-distance blocks.
    follow-fix-enabled: true
    # Minimum is 12, the distance vanilla pets already teleport at.
    follow-fix-distance: 24
    # If true following pets come along when their owner teleports, also to other worlds.
    teleport-with-owner: true
  economy:
    currency-plural: €
    currency-singular: €
    enabled-hook: true
    use-oneeconomy: true
    start-money: 500
  backups:
    # Backups go to plugins/OneCore/backups at startup, then every 4h, 12h and 24h.
    # Only the latest backup of each is kept.
    stats-enabled: false
    playerdata-enabled: false
    database-enabled: false
```

</details>

<details>
<summary>commands.yml</summary>

```yaml
# Here are all the commands
# enabled: <true/false>    = If you want the command to be loaded/enabled
# label: <label>           = Command label
# permission: <permission> = permission to use the command
# aliases: <aliasesList>   = command aliases

Data:
  back:
    enabled: true
    label: back
    permission: back
    permission-other: back.other
    # Remove '[]' and # from the lines below to aliases
    aliases: []
  #  - examplealias1
  #  - examplealias2
  broadcast:
    enabled: false
    label: broadcast
    permission: broadcast
    aliases:
      - bc
  clearchat:
    enabled: true
    label: clearchat
    permission: clearchat
    aliases:
      - cc
  economy:
    enabled: true
    label: economy
    permission: economy
    aliases:
      - eco
    balance:
      label: balance
      permission: balance
      permission-other: balance.other
      aliases:
        - bal
    baltop:
      label: baltop
      permission: baltop
      aliases: []
    #  - examplealias1
    give:
      label: give
      permission: give
      aliases: []
    #  - examplealias1
    pay:
      label: pay
      permission: pay
      aliases: []
    #  - examplealias1
    set:
      label: set
      permission: set
      aliases: []
    #  - examplealias1
    take:
      label: take
      permission: take
      aliases: []
    #  - examplealias1
    transfer:
      label: transfer
      permission: transfer
      aliases: []
  #  - examplealias1
  enderchest:
    enabled: true
    edit-permission: enderchest.edit
    label: enderchest
    permission: enderchest
    permission-other: enderchest.other
    aliases:
      - ec
      - echest
  feed:
    enabled: true
    label: feed
    permission: feed
    permission-other: feed.other
    aliases: []
  #  - examplealias1
  fly:
    enabled: true
    label: fly
    permission: fly
    permission-other: fly.other
    aliases: []
  #  - examplealias1
  gamemode:
    enabled: true
    label: gamemode
    permission-other: gamemode-other
    # permprefix.gamemode unlocks /gamemode
    # permprefix.gamemode.survival unlocks /gamemode survival and its aliases
    permission: gamemode
    aliases:
      - gm
    suggestions:
      - survival
      - creative
      - spectator
    aliases-adventure:
      - "2"
      - a
      - adv
      - adventure
      - seik
      - seikkailu
      - se
      - sei
    aliases-creative:
      - "1"
      - c
      - creative
      - crea
      - luo
      - luova
      - lu
      - l
    aliases-spectator:
      - "3"
      - sp
      - spec
      - spe
      - spectator
      - k
      - kat
      - katselu
    aliases-survival:
      - "0"
      - s
      - survival
      - surv
      - selviytyminen
      - selviytyjä
  god:
    enabled: true
    label: god
    permission: god
    permission-other: god.other
    aliases: []
  #  - examplealias1
  heal:
    enabled: true
    label: heal
    permission: heal
    permission-other: heal.other
    aliases: []
  #  - examplealias1
  home:
    # Default homename if player types only /sethome
    enabled: true
    label: home
    permission: home
    permission-other: home.other
    default-name: koti
    aliases:
    - koti
  delhome:
    enabled: true
    label: delhome
    permission: delhome
    permission-other: delhome.other
    aliases: []
  #  - examplealias1
  delwarp:
    enabled: true
    label: delwarp
    permission: delwarp
    aliases: []
  #  - examplealias1
  sethome:
    enabled: true
    label: sethome
    permission: sethome
    permission-other: sethome.other
    # Usage example give user perm onecore.sethome.amount.5, Config.yml also has default home amount if this is not set.
    permission-amount: sethome.amount
    aliases: []
  #  - examplealias1
  invsee:
    enabled: true
    edit-permission: invsee.edit
    label: invsee
    permission: invsee
    aliases: []
  #  - examplealias1
  killall:
    enabled: true
    label: killall
    permission: killall
    aliases: []
  #  - examplealias1
  msg:
    enabled: false
    label: msg
    permission: msg
    aliases: []
  #  - examplealias1
  ping:
    enabled: true
    label: ping
    permission-other: ping.other
    permission: ping
    aliases: []
  #  - examplealias1
  playtime:
    enabled: true
    label: playtime
    permission-other: playtime.other
    permission: playtime
    aliases: []
  #  - examplealias1
  reload:
    enabled: true
    label: reload
    permission: reload
    aliases: []
  #  - examplealias1
  repair:
    enabled: true
    label: repair
    permission: repair
    permission-other: repair.other
    aliases: []
  #  - examplealias1
  reply:
    enabled: false
    label: reply
    permission: reply
    aliases:
      - r
  seen:
    enabled: true
    label: seen
    permission: seen
    aliases: []
  #  - examplealias1
  setmaxplayers:
    enabled: true
    label: setmaxplayers
    permission: setmaxplayers
    aliases: []
  #  - examplealias1
  setspawn:
    enabled: true
    label: setspawn
    permission: setspawn
    aliases: []
  #  - examplealias1
  setfirstjoinspawn:
    enabled: true
    label: setfirstjoinspawn
    permission: set-first-join-spawn
    aliases: []
  #  - examplealias1
  setwarp:
    enabled: true
    label: setwarp
    permission: setwarp
    aliases: []
  #  - examplealias1
  spawn:
    enabled: true
    label: spawn
    permission: spawn
    permission-other: spawn.other
    aliases: []
  #  - examplealias1
  signedit:
    enabled: true
    label: signedit
    # Player can edit the sign if he has this permission and can break the sign.
    permission: signedit
    # If player cant break block he can still edit sign with this permission
    bypass-permission: signedit.bypass
    aliases:
      - se
    set:
      label: set
      permission: signedit.set
      aliases: []
    #  - examplealias1
    copy:
      label: copy
      permission: signedit.copy
      aliases: []
    #  - examplealias1
    clear:
      label: clear
      permission: signedit.clear
      aliases: []
    #  - examplealias1
    paste:
      label: paste
      permission: signedit.paste
      aliases: []
  #  - examplealias1
  speed:
    enabled: true
    label: speed
    permission: speed
    permission-other: speed.other
    fly-aliases: lento
    walk-aliases: kävely
    aliases: []
  #  - examplealias1
  time:
    enabled: true
    label: time
    permission: time
    # Aliases for time
    aliases: []
    #  - examplealias1
    day-aliases:
      - day
    night-aliases:
      - night
    morning-aliases:
      - morning
    afternoon-aliases:
      - afternoon
  ptime:
    enabled: true
    label: ptime
    permission: ptime
    permission-other: ptime-other
    aliases: []
  #  - examplealias1
    reset-aliases:
    - reset
  top:
    enabled: true
    label: top
    permission-other: top.other
    permission: top
    aliases: []
  #  - examplealias1
  tp:
    enabled: true
    label: tp
    permission: tp
    permission-other: tp.other
    aliases:
      - tpo
      - tpother
  tpa:
    enabled: true
    label: tpa
    permission: tpa
    aliases: []
  #  - examplealias1
  tpaccept:
    enabled: true
    label: tpaccept
    permission: tpaccept
    aliases:
      - tpyes
      - tpy
  tpahere:
    enabled: true
    label: tpahere
    permission: tpahere
    aliases:
      - tpah
  tpdeny:
    enabled: true
    label: tpdeny
    permission: tpdeny
    aliases:
      - tpno
  tphere:
    enabled: true
    label: tphere
    permission: tphere
    aliases:
      - tpohere
  tptoggle:
    enabled: true
    label: tptoggle
    permission: tptoggle
    aliases: []
  #  - examplealias1
  vanish:
    enabled: true
    label: vanish
    permission: vanish
    permission-other: vanish.other
    aliases: []
  #  - examplealias1
  warp:
    enabled: true
    label: warp
    permission: warp
    permission-other: warp.other
    aliases: []
  #  - examplealias1
  # Player weather uses same clear and rain aliases as weather command.
  pweather:
    enabled: true
    label: pweather
    permission: pweather
    permission-other: pweather.other
    aliases: []
  #  - examplealias1
    reset-aliases:
      - reset
  weather:
    enabled: true
    label: weather
    permission: weather
    aliases: []
    #  - examplealias1
    clear-aliases:
      - clear
    rain-aliases:
      - rain
    # Rain with thunder
    storm-aliases:
      - storm
```

</details>

<details>
<summary>lang_en.yml</summary>

```yaml
#Supports Minimessage format and normal minecraft format
#For new line use <br>
Data:
  # <variable>
  variable-color: '<color:#559fff><variable></color><color:#e6e6e6>'
  other:
    invalid-range: '{p} Invalid range!'
    # <player>
    joined: '<green><bold>+ </bold><gray><player>'
    # <player>
    quit: '<red><bold>- </bold><gray><player>'
    kicked-for-spamming-reason: '{p} You were kicked for spamming!'
    player-never-visited-server: '{p} Player not found!'
    world-not-found: '{p} World not found!'
    # <perm>
    no-permission: '{p} You are missing the permission: <perm>!'
    # Command nodes, Tells what to type for command arguments
    # for example /home <home-name-node>
    nodes:
      amount: amount
      entity-type: entity-type
      gamemode: gamemode
      home-home/player-name: home/player
      home-name: home
      location: location
      message: message
      player: player
      range: range
      slot: slot
      speed: speed
      time: time
      true-false: true/false
      warp-name: warp-name
      weather: weather
      world-name: world
  back:
    # <player>
    no-history: '{p} No previous location found for <player>.'
    # <player>
    target-sent: '{p} Teleported <player> to their previous location.'
  broadcast:
    prefix: '<dark_gray><bold>[</bold><red><bold>Broadcast</bold><dark_gray><bold>] </bold><gray>'
  clear:
    player-cleared-chat: '{p} Chat cleared!'
  economy:
    balance:
      # <player>, <balance>
      targets-balance: '{p} Balance of <player>: <balance>.'
      # <balance> '<color:#ff6666><balance></color>'
      your-balance: '{p} Your balance: <balance>.'
    baltop:
      empty: '<gray>The top list is empty.'
      # <player>, <amount>
      line: '<gray><player> : <amount>'
      top-players: '{p} Top 10 players:'
    give:
      # <player>, <amount>, <balance>
      gave: '{p} You gave <amount> to <player>. Their new balance is <balance>.'
      # <amount>, <balance>
      your-balance-was-increaced: '{p} The server gave you <amount>. Your new balance is <balance>.'
    not-enought: '{p} You don''t have enough money!'
    # <player>, <amount>, <balance>
    target-doesnt-have-enought-money: '{p} <player> doesn''t have enough money.
      They have <balance> and you tried to take <amount>.'
    pay:
      # <player>, <amount>, <balance>
      received: '{p} You received <amount> from <player>. Your new balance is <balance>.'
      # <player>, <amount>, <balance>
      sent: '{p} You sent <amount> to <player>. Your new balance is <balance>.'
    set:
      # <player>, <amount>
      set: '{p} You set the balance of <player> to <amount>.'
      # <amount>
      your-balance-was-set: '{p} The server set your balance to <amount>.'
    take:
      #  <player>, <amount>, <balance>
      took: '{p} You took <amount> from <player>. Their new balance is <balance>.'
      # <amount>, <balance>
      your-balance-reduced: '{p} The server took <amount> from you. Your new balance is <balance>.'
    # <player>
    transfer:
      # <player>, <player2>, <amount>
      transfered: '{p} You transferred <amount> from <player> to <player2>!'
  feed:
    # <player>
    you-fed-target: '{p} You fed <player>!'
    you-have-been-healed: '{p} You have been fed!'
  fly:
    # <player> <toggle>
    you-switched-target: '{p} You set the flight of <player> to <toggle>.'
    # <toggle>
    your-flight-is-now: '{p} Your flight was set to: <toggle>!'
  gamemode:
    # <mode> will be replaced with the gamemode name
    survival: survival
    creative: creative
    adventure: adventure
    spectator: spectator
    # <mode>
    changed: '{p} You set your gamemode to: <mode>.'
    invalid-gamemode: '{p} Invalid gamemode!'
    # <player> <mode>
    target-already-in-gamemode: '{p} <player> is already in <mode> mode!'
    # <player> <mode>
    targets-gamemode-changed: '{p} You set the gamemode of <player> to: <mode>!'
  god:
    # <mode>
    self: '{p} God mode set to: <mode>.'
    # <player> <mode>
    other: '{p} You set the god mode of <player> to: <mode>.'
    actionbar: '<red>God mode is on!'
  heal:
    you-got-healed: '{p} You have been healed!'
    # <player>
    you-healed-target: '{p} You healed <player>.'
  homes:
    home:
      # <list>
      list: '{p} Home not found. Homes: <list>'
      # <player>, <home>
      # Used when teleporting to other players home.
      teleport-other: '{p} Teleported to the home <home> of <player>.'
    set:
      # <home>
      full-homes: '{p} You already have the maximum amount of homes, delete one with /delhome <home>'
      # <home>
      set: '{p} Home set: <home>.'
      # <home>, <player>
      other: '{p} Home <home> set for <player>.'
    delete:
      # <home>
      deleted: '{p} Home <home> deleted.'
      # <home>, <player>
      other: '{p} Home <home> of <player> deleted.'
  killall:
    # <amount>, <type>, <radius>
    removed-entitys: '{p} Killed <amount> <type> in radius <radius>.'
  msg:
    # <player>, <player2>, <message>
    received-msg: '{p} [<player> > <player2>] : <message>'
    # <player>, <player2>, <message>
    sent-msg: '{p} [<player> > <player2>] : <message>'
  ping:
    # <player>, <ping>
    targets-ping: '{p} Ping of <player> is <ping>.'
    # <ping>
    your-ping: '{p} Your ping is <ping>.'
  playtime:
    # <time>
    targets-playtime: '{p} Playtime of <player> is <time>.'
    # Duration Patterns:
    # y - years
    # M - months
    # d - days
    # H - hours
    # m - minutes
    # s - seconds
    # S - milliseconds
    # Repetition controls padding (e.g., HH pads hours to 2 digits).
    # Use single quotes for literal text (e.g., "d 'days', H 'hours'").
    # <player>, <time>
    time-format: HH:mm:ss
    your-playtime: '{p} Your playtime is <time>.'
  reload:
    failed: '{p} Reload failed, check the console!'
    reloaded: '{p} Files reloaded!'
  repair:
    # <slot>
    nothing-to-fix: '{p} Nothing to repair was found in slot <slot>.'
    # <slot>
    self-repaired: '{p} Repaired items in slot <slot>.'
    slot-all: all
    slot-armor: armor
    slot-hand: hand
    slot-invalid-slot: invalid slot
    slot-inventory: inventory
    slot-offhand: offhand
    # <player>, <slot>
    you-repaired-target: '{p} You repaired the items of <player> in slot <slot>.'
    # <slot>
    your-items-got-repaired: '{p} Your items in slot <slot> were repaired.'
  reply:
    no-target: '{p} You have nobody to reply to.'
    # <player>
    target-offline: '{p} <player> is not online.'
  seen:
    date-format: dd.MM.yyyy | HH:mm
    # <player>, <time>
    last-seen: '{p} <player> was last seen <time>.'
  setmaxplayers:
    # <amount>
    set: '{p} Maximum amount of players set to <amount>.'
  setspawn:
    set: '{p} Spawn set!'
  delwarp:
    # <warp>
    warp-deleted: '{p} Warp <warp> deleted!'
  setwarp:
    # <warp>
    set: '{p} Warp <warp> set.'
  spawn:
    is-not-set: '{p} Spawn is not set, set it with /setspawn'
    # <player>
    target-sent: '{p} Sent <player> to spawn.'
  signedit:
    sign-updated: '{p} Sign updated.'
    sign-not-found: '{p} Sign not found.'
    sign-copied: '{p} Sign copied.'
    # <line>
    sign-copied-line: '{p} Copied line <line>'
  speed:
    mode-fly: fly
    mode-invalid-mode: '{p} Invalid mode!'
    mode-invalid-speed: '{p} Invalid speed, use 0-10!'
    mode-walk: walk
    # <player>, <mode>, <amount>
    you-set-speed: '{p} Set the <mode> speed of <player> to <amount>.'
    # <mode>, <amount>
    your-speed-set: '{p} Your <mode> speed was set to <amount>.'
  ptime:
    # <time>
    changed: '{p} Time set to <time>!'
    # <time>, <player>
    changed-other: '{p} Time of <player> set to <time>.'
    invalid-time: '{p} Invalid time!'
  time:
    # <time>, <world>
    changed: '{p} Time set to <time> in world: <world>.'
    invalid-time: '{p} Invalid time!'
  top:
    # <player>
    teleported-target: '{p} You teleported <player> to the highest block!'
    teleported: '{p} You teleported to the highest block!'
  tp:
    #Sends as component
    # <player>, <type> tp type
    received: >
      {p} Received a request from <player> (<type>)<br>
      <hover:show_text:"<green>Click to accept!"><click:run_command:"/tpaccept"><green>Accept!</click></hover> |
      <hover:show_text:"<red>Click to deny!"><click:run_command:"/tpdeny"><red>Deny!</click></hover>
    # <player>
    accepted: '{p} <player> accepted your request.'
    # <player>
    denied: '{p} Your request to <player> was denied.'
    cancelled-by-damage: '{p} Teleport cancelled because you took damage.'
    cancelled-by-new-teleport: '{p} Teleport cancelled because of another teleport.'
    cancelled-by-teleport: '{p} Teleport cancelled because the other player teleported.'
    cancelled-by-movement: '{p} Teleport cancelled because you moved.'
    cant-self-teleport: '{p} You can''t send a request to yourself.'
    expired: '{p} Request expired!'
    no-requests: '{p} No requests.'
    no-safe-locations: '{p} No safe location found.'
    # <player>
    teleported-offline-target: '{p} You teleported to the offline player: <player>.'
    # <player>, <player2>
    teleported-offline-targets: '{p} Teleported <player> to <player2> (One or both were offline)'
    # <player>
    teleported-target: '{p} You were teleported to <player>.'
    # <player>, <player2>
    teleported-targets: '{p} Teleported <player> to <player2>.'
    # <player>
    sent: '{p} Request sent to <player>.'
    # <seconds>
    started: '{p} Don''t move, teleporting in <seconds> seconds.'
    # <player>
    target-quit: '{p} Teleport cancelled because <player> left the server.'
    # <player>
    toggle-is-off: '{p} <player> has teleport requests turned off.'
    # <toggle>
    toggle-switched: '{p} Teleport requests set to: <toggle>.'
    # <player>
    you-accepted: '{p} You accepted the request from <player>.'
    # <player>
    you-already-sent-request: '{p} You already sent a request to <player>.'
    # <player>
    you-denied: '{p} You denied the request from <player>.'
  tphere:
    # <player>
    teleported: '{p} <player> was teleported to you!'
    # <player>
    offline-target: '{p} <player> is offline and was teleported to you.'
  vanish:
    visible: visible
    invisible: invisible
    invisible-actionbar: '<yellow>You are invisible!'
    # Above states used in <mode>
    self: '{p} You are now <mode>!'
    # <player>, <mode>
    other: '{p} <player> is now <mode>!'
  warp:
    # <list>
    list: '{p} Warps: <list>'
    # <list>
    not-found: '{p} Warp not found. Warps: <list>'
    # <player>, <warp>
    target-sent: '{p} Sent <player> to <warp>'
  pweather:
    # <weather>
    changed: '{p} Weather set to <weather>.'
    # <weather>, <player>
    changed-other: '{p} Weather of <player> set to <weather>.'
  weather:
    # <weather>, <world>
    changed: '{p} Weather set to <weather> in world <world>.'
    invalid-weather: '{p} Invalid weather!'
```

</details>

<details>
<summary>console_filter.yml</summary>

```yaml
# If message contains hide text, it hides it from the console.

Hide:
  - 'this message will be hidden'
  - 'Unregistering anyway, but this can lead to unstable results'
```

</details>

## Adding new Database systems
1. Create class and Implement Database (Look into how SQLiteImpl is done)
2. OneCore.java change this.database = `SQLiteImpl.init(this);` to `this.database = <yourImpl>.init(this);`

</div>
