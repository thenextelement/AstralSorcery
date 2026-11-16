# Astral Sorcery: 1.16 parity (branch `116-parity`)

Goal: bring this 1.7.10 port to 1:1 functional parity with Astral Sorcery 1.16 (indev source: SSD
`Ubuntu desktop/Ubuntu Downloads/Source code/AstralSorcery-1.16-indev.zip`). Private use only; the 1.16 licence terms
are set aside for this branch at the owner's request (see the licensing notes in the QM conventions). Branched from
`112FOSSFeatureTest` (the 1.12-feature port: 713 files, ~97k lines). 1.16 is 1319 files, ~141k lines.

Ticked when ported and tested in the sim/client. Items the 1.12 port already has under other names (metadata
variants) are listed under "already present".

## Already present (check behaviour against 1.16 while porting the rest)
Marble/black marble sets, aquamarine and starmetal ores and items, parchment, glass lens and coloured lenses, journal,
constellation paper, attunement altar, celestial gateway, tree beacon, ritual pedestal and links, starlight infuser,
celestial crystals, flare light, world illuminator, map drawing table, mantles (21 references), chisel, celestial
orrery, altars and their recipes.

## Missing: content
- [x] Infused wood set (log, planks, arch, column, engraved, enriched, infused, stairs, slab): blocks, 1.16 textures, luminous crafting table recipes, infuser recipe (raw -> vibrant), logs in liquid starlight -> infused wood. Sim-tested (registration, liquid starlight conversion); not yet seen in a client; no journal page yet (step 5).
- [ ] Resonating gem; gem crystal clusters (sky/day/night) and perk gems
- [ ] Refraction table (enchantment amulet engraving, 1.16's replacement for the 1.12 lens engraving)
- [ ] Enchantment amulet
- [ ] Observatory (+ observatory helper entity)
- [ ] Fountain and its three primes (liquid, vortex, ore)
- [ ] Chalice (1.16 behaviour: liquid starlight interactions)
- [ ] Spectral relay
- [ ] Glow flower; vanishing block
- [ ] Perk seal; knowledge share
- [ ] Wands: blink wand, grapple wand (+ grappling hook entity)
- [ ] Nocturnal powder (+ nocturnal spark), illumination spark entity
- [ ] Shooting stars (+ dazzling gem item entity)
- [ ] Explosion-resistant / highlighted / starmetal-ingot item entities (1.16 drop behaviours)
- [ ] Spectral tool entity (Mantle of Evorsio/Armara effects as in 1.16)

## Missing: systems
- [ ] Perk tree: 1.16's tree layout, perk points, sealing, perk gems in the perk GUI, attribute system
- [ ] Constellation effects and mantle effects as in 1.16 (each constellation compared one by one)
- [ ] Rituals with 1.16 ranges, crystal effects, corrupted/trait effects
- [ ] Liquid starlight interactions (1.16 recipe set)
- [ ] Research / progression tiers and journal pages as in 1.16
- [ ] Altar recipe set as in 1.16 (data-driven there; hand-written or JSON-loaded here)
- [ ] Crystal properties (1.16 crystal attribute system instead of size/purity/cutting)
- [ ] Starlight network as in 1.16 (transmission, sources)
- [ ] Sky handler / constellation visibility as in 1.16
- [ ] Worldgen: 1.16 structures (ancient shrine, desert shrine, smaller ruins), ores and flowers

## Order
1. Crystal properties and starlight network (everything else builds on them).
2. Perk tree and perk gems/seals.
3. Content in dependency order: infused wood, resonating gem, refraction table + amulet, chalice, spectral relay,
   fountain + primes, observatory, wands, shooting stars.
4. Rituals, constellation and mantle effects.
5. Journal, research tiers and recipes last, once content exists.

## Port notes
- 1.16 uses data generators and JSON recipes; here recipes stay in code (or a JSON loader if the set gets large).
- Models (1.16 baked JSON + Java entity models) become 1.7 ISBRH / TESR renderers.
- NEI handlers follow the conventions (block icon tab, catalyst, ShadowUI).
