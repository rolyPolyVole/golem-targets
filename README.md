# Golem Targets

Protect your base from nosy players by assigning targets to your golems!

**SHIFT + RIGHT-CLICK** an iron or a snow golem with an empty hand, and put in a piece of paper with the name of the target. It will now target that player until you take the paper back out.

Golem Targets is fully functional as a **server-side mod**, but works in singleplayer too.

---

![An iron golem being assigned to kill ChancellorJan](https://cdn.modrinth.com/data/cached_images/38346ada8947db4669cc6188e669595209725782_0.webp)
*An iron golem being assigned to kill ChancellorJan*

---

## Features
- Golems can have up to 5 targets at once
- Player-built golems only allow that player to access the menu
- Some sound effects
- Configurable aggro distance (default 48 blocks for both golems)

## Configuration
`golem-targets.properties` appears in `config/` upon first running the mod.

```yml
#Golem Targets Config
#Sun Dec 27 14:35:00 CET 2026
range_iron=48.0
range_snow=48.0
```

Aggro distance for each golem

(If you're updating from an older version, your old `range` value is used for both)

## Notes
Contributions are welcome.

Credit in the form of a link would be appreciated, but is not required.
