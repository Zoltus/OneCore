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

## Default Configs

<details>
<summary>config.yml</summary>

```yaml
# Here are the server configs

Data:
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
<summary>lang.yml</summary>

```yaml
#Supports Minimessage format and normal minecraft format
#For new line use <br>
Data:
  # <variable>
  variable-color: '<color:#559fff><variable></color><color:#e6e6e6>'
  other:
    invalid-range: '{p} Kelvoton säde!'
    # <player>
    joined: '<green><bold>+ </bold><gray><player>'
    # <player>
    quit: '<red><bold>- </bold><gray><player>'
    kicked-for-spamming-reason: '{p} Sinut potkittiin, koska spammasit!'
    player-never-visited-server: '{p} Pelaajaa ei löytynyt!'
    world-not-found: '{p} Maailmaa ei löytynyt!'
    # <perm>
    no-permission: '{p} Sinulta puuttuu oikeus: <perm>!'
    # Command nodes, Tells what to type for command arguments
    # for example /home <home-name-node>
    nodes:
      amount: määrä
      entity-type: entity-type
      gamemode: pelimuoto
      home-home/player-name: koti/pelaaja
      home-name: koti
      location: location
      message: viesti
      player: pelaaja
      range: etäisyys
      slot: slot
      speed: nopeus
      time: aika
      true-false: true/false
      warp-name: warpin-nimi
      weather: sää
      world-name: maailma
  back:
    # <player>
    no-history: '{p} Pelaajalle <player> ei löytynyt historiaa.'
    # <player>
    target-sent: '{p} Pelaaja <player> teleportattu sijaintiin.'
  broadcast:
    prefix: '<dark_gray><bold>[</bold><red><bold>Ilmoitus</bold><dark_gray><bold>] </bold><gray>'
  clear:
    player-cleared-chat: '{p} Chat tyhjennetty!'
  economy:
    balance:
      # <player>, <balance>
      targets-balance: '{p} Pelaajan <player> rahamäärä on: <balance>.'
      # <balance> '<color:#ff6666><balance></color>'
      your-balance: '{p} Rahasi: <balance>.'
    baltop:
      empty: '<gray>Top lista on tyhjä.'
      # <player>, <amount>
      line: '<gray><player> : <amount>'
      top-players: '{p} Top 10 pelaajat:'
    give:
      # <player>, <amount>, <balance>
      gave: '{p} Annoit <amount> pelaajalle <player>. Uusi rahamääräsi on <balance>.'
      # <amount>, <balance>
      your-balance-was-increaced: '{p} Palvelin antoi sinulle <amount>, Uusi rahamääräsi
        on <balance>.'
    not-enought: '{p} Sinulla ei ole tarpeeksi rahaa!'
    # <player>, <amount>, <balance>
    target-doesnt-have-enought-money: '{p} Pelaajalla <player> ei ollut tarpeeksi
      varaa. Hänellä on <balance> ja yritit ottaa <amount>.'
    pay:
      # <player>, <amount>, <balance>
      received: '{p} Sait <amount> pelaajalta <player>. Uusi rahamääräsi on <balance>.'
      # <player>, <amount>, <balance>
      sent: '{p} Lähetit <amount> pelaajalle <player>. Uusi rahamääräsi on <balance>.'
    set:
      # <player>, <amount>
      set: '{p} Asetit pelaajan <player> raha määräksi <amount>.'
      # <amount>
      your-balance-was-set: '{p} Raha määräksesi on asetettu <amount>, palvelimen toimesta.'
    take:
      #  <player>, <amount>, <balance>
      took: '{p} Poistit <amount> pelaajalta <player>, hänen uusi rahamäärä on <balance>.'
      # <amount>, <balance>
      your-balance-reduced: '{p} Sinulta poistettiin <amount> palvelimen toimesta.
        Uusi rahamääräsi on <balance>.'
    # <player>
    transfer:
      # <player>, <player2>, <amount>
      transfered: '{p} Siirsit onnestuneesti <amount> pelaajalta <player> pelaajalle
        <player2>!'
  feed:
    # <player>
    you-fed-target: '{p} Ruokit pelaajan: <player>!'
    you-have-been-healed: '{p} Sinut on ruokittu!'
  fly:
    # <player> <toggle>
    you-switched-target: '{p} Asetit pelaajan <player> lennon <toggle>.'
    # <toggle>
    your-flight-is-now: '{p} Lentosi vaihdettiin: <toggle>!'
  gamemode:
    # <mode> will be replaced with the gamemode name
    survival: selviytyminen
    creative: luova
    adventure: seikkailia
    spectator: katsoja
    # <mode>
    changed: '{p} Asetit pelimuodoksi: <mode>.'
    invalid-gamemode: '{p} Kelvoton pelimuoto!'
    # <player> <mode>
    target-already-in-gamemode: '{p} <player> on jo pelimuodossa <mode>!'
    # <player> <mode>
    targets-gamemode-changed: '{p} Vaihdoit pelaajan <player> pelimuodoksi: <mode>!'
  god:
    # <mode>
    self: '{p} Godmode asetettu: <mode>.'
    # <player> <mode>
    other: '{p} Vaihdoit pelaajan <player> god modeksi: <mode>.'
    actionbar: '<red>Godmode on päällä!'
  heal:
    you-got-healed: '{p} Sinut on parannettu!'
    # <player>
    you-healed-target: '{p} Paransit pelaajan: <player>.'
  homes:
    home:
      # <list>
      list: '{p} Kotia ei löytynyt. Kodit: <list>'
      # <player>, <home>
      # Used when teleporting to other players home.
      teleport-other: '{p} Teleported players: <player> home: <home>.'
    set:
      # <home>
      full-homes: '{p} Sinulla on jo täysi määrä koteja, poista /delhome <home>'
      # <home>
      set: '{p} Asetit kodin: <home>.'
      # <home>, <player>
      other: '{p} Koti <home> asetettu pelaajalle <player>.'
    delete:
      # <home>
      deleted: '{p} Koti poistettu <home>.'
      # <home>, <player>
      other: '{p} Koti <home> poistettu pelaajalta <player>.'
  killall:
    # <amount>, <type>, <radius>
    removed-entitys: '{p} Tapettu <amount> <type> alueelta <radius>.'
  msg:
    # <player>, <player2>, <message>
    received-msg: '{p} [<player> > <player2>] : <message>'
    # <player>, <player2>, <message>
    sent-msg: '{p} [<player> > <player2>] : <message>'
  ping:
    # <player>, <ping>
    targets-ping: '{p} Pelaajan <player> ping on <ping>.'
    # <ping>
    your-ping: '{p} Sinun ping on <ping>.'
  playtime:
    # <time>
    targets-playtime: '{p} Pelaajan <player> peliaika on <time>.'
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
    your-playtime: '{p} Sinun peliaikasi on <time>.'
  reload:
    failed: '{p} Reload failed, check the console!'
    reloaded: '{p} Files reloaded!'
  repair:
    # <slot>
    nothing-to-fix: '{p} Mitään korjattavaa ei löytynyt sijainnissa <slot>.'
    # <slot>
    self-repaired: '{p} Asioita korjattu sijainnista <slot>.'
    slot-all: all
    slot-armor: armor
    slot-hand: hand
    slot-invalid-slot: invalid slot
    slot-inventory: inventory
    slot-offhand: offhand
    # <player>, <slot>
    you-repaired-target: '{p} Korjasit pelaajan: <player> tavarat sijainnista <slot>.'
    # <slot>
    your-items-got-repaired: '{p} Sinun tavarasi sijainnista <slot> korjattiin.'
  reply:
    no-target: '{p} Sinulla ei ole ketään, kenelle vastata.'
    # <player>
    target-offline: '{p} Pelaaja <player> ei ole paikalla.'
  seen:
    date-format: dd.MM.yyyy | HH:mm
    # <player>, <time>
    last-seen: '{p} <player> nähtiin viimeksi <time>.'
  setmaxplayers:
    # <amount>
    set: '{p} Maksimi määräksi pelaajia asetettu <amount>.'
  setspawn:
    set: '{p} Spawn asetettu!'
  delwarp:
    # <warp>
    warp-deleted: '{p} Warppi <warp> poistettu!'
  setwarp:
    # <warp>
    set: '{p} Warp: <warp> asetettu'
  spawn:
    is-not-set: '{p} spawn ei ole asetettu, aseta se käyttämällä /setspawn'
    # <player>
    target-sent: '{p} Lähetetty pelaaja <player> spawnille.'
  signedit:
    sign-updated: '{p} Kyltti päivitetty.'
    sign-not-found: '{p} Kylttiä ei löytynyt.'
    sign-copied: '{p} Kyltti kopioitu.'
    # <line>
    sign-copied-line: '{p} Kopioitu rivi <line>'
  speed:
    mode-fly: fly
    mode-invalid-mode: '{p} Viallinen tila!'
    mode-invalid-speed: '{p} Viallinen nopeus, käytä 0-10!'
    mode-walk: walk
    # <player>, <mode>, <amount>
    you-set-speed: '{p} Pelaajan <player> nopeus asetettu <amount> tilaan <mode>.'
    # <mode>, <amount>
    your-speed-set: '{p} Nopeus asetettu <amount> tilaan <mode>.'
  ptime:
    # <time>
    changed: '{p} Aika vaihdettu <time>!'
    # <time>, <player>
    changed-other: '{p} Pelaajan <player> ajaksi vaihdettu <time>.'
    invalid-time: '{p} Viallinen aika!'
  time:
    # <time>, <world>
    changed: '{p} Aika vaihdettu <time> maailmassa: <world>.'
    invalid-time: '{p} Viallinen aika!'
  top:
    # <player>
    teleported-target: '{p} Teleporttasit pelaajan <player> ylimpään blockkiin!'
    teleported: '{p} Teleporttasit ylimpään palikkaan!'
  tp:
    #Sends as component
    # <player>, <type> tp type
    received: >
      {p} Saapunut pyyntö pelaajalta <player> (<type>)<br>
      <hover:show_text:"<green>Painaahyväksyäksesi!"><click:run_command:"/tpaccept"><green>Hyväksy!</click></hover> |
      <hover:show_text:"<red>Paina hylkääksesi!"><click:run_command:"/tpdeny"><red>Hylkää!</click></hover>
    # <player>
    accepted: '{p} <player> hyväksyi pyyntösi.'
    # <player>
    denied: '{p} Pyyntösi pelaajalle <player> hylättiin.'
    cancelled-by-damage: '{p} Teleporttaus peruutettu koska vahingoituit.'
    cancelled-by-new-teleport: '{p} Teleporttaus peruutettu toisen teleportin takia.'
    cancelled-by-teleport: '{p} Teleporttaus peruutettu koska toinen osallinen teleporttasi.'
    cancelled-by-movement: '{p} Teleporttaus peruutettu liikkumisen takia.'
    cant-self-teleport: '{p} Et voi lähettää pyyntöä itsellesi.'
    expired: '{p} Pyyntö vanhentui!'
    no-requests: '{p} Ei pyyntöjä.'
    no-safe-locations: '{p} Turvallista paikkaa ei löytynyt.'
    # <player> //Copilot. translate messages!
    teleported-offline-target: '{p} Teleporttasit offline pelaajaan: <player>.'
    # <player>, <player2>
    teleported-offline-targets: '{p} Teleportattu pelaaja <player> kohteeseen <player2> (One or both were offline)'
    # <player>
    teleported-target: '{p} Sinut teleportattiin pelaajaan <player>.'
    # <player>, <player2>
    teleported-targets: '{p} Teleportattu pelaaja <player> kohteeseen <player2>.'
    # <player>
    sent: '{p} Lähetetty pelaajalle <player>.'
    # <seconds>
    started: '{p} Teleporttaus käynnissä älä liiku, teleportataan <seconds> sekunnissa.'
    # <player>
    target-quit: '{p} Teleporttaus peruutettu sillä pelaaja <player> lähti paikalta.'
    # <player>
    toggle-is-off: '{p} Pelaajalla <player> on teleporttaus poissa käytöstä.'
    # <toggle>
    toggle-switched: '{p} Teleporttaus vaihdettu: <toggle>.'
    # <player>
    you-accepted: '{p} Hyväksyit pelaajan <player> pyynnön.'
    # <player>
    you-already-sent-request: '{p} Lähetit jo pyynnön pelaajalle <player>.'
    # <player>
    you-denied: '{p} Sinä hylkäsit pelaajan <player> pyynnön.'
  tphere:
    # <player>
    teleported: '{p} <player> teleporttasi sinuun!'
    # <player>
    offline-target: '{p} <player> Oli kirjautunut ulos, ja on teleportattu sinuun.'
  vanish:
    visible: näkyvä
    invisible: näkymätön
    invisible-actionbar: '<yellow>Olet nyt läpinäkyvä!'
    # Above states used in <mode>
    self: '{p} Olet nyt <mode>!'
    # <player>, <mode>
    other: '{p} Pelaajan <player> läpinäkyvyys asetettu: <mode>!'
  warp:
    # <list>
    list: '{p} Warpit: <list>'
    # <list>
    not-found: '{p} Warppia ei löytynyt. Warpit: <list>'
    # <player>, <warp>
    target-sent: '{p} Pelaaja <player> lähetetty sijaintiin <warp>'
  pweather:
    # <weather>
    changed: '{p} Sää muutettu: <weather>.'
    # <weather>, <player>
    changed-other: '{p} Pelaajan <player> sää muutettu: <weather>.'
  weather:
    # <weather>, <world>
    changed: '{p} Sää muutettu <weather> maailmassa <world>.'
    invalid-weather: '{p} Kelvoton sää!'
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
