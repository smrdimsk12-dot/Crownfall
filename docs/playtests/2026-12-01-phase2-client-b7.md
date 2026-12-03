# Client launch: Crownfall 0.2.0-alpha.7 (after Phase 2 batch 7)

- Date: 2026-12-01, marko's Windows PC, CurseForge app (import of `packwiz curseforge export` zip, "CurseForge files only", so `config/sparsestructures.json5` was skipped by the import).
- Result: **PASS**. Reached the main menu, "307 mods loaded" (285 pack mods + Forge/MC/library entries). Launch to main menu about 2 minutes (log 21:11:06 to 21:13:1x). No crash.
- Log: 12 ERROR/FATAL lines, none fatal:
  - 3× TrustManager "Could not determine mod trust worthiness" (KI-26), 2× Forge biome coremod (KI-16), YACL minVersion (KI-15): same as server.
  - Embeddium "mod mixin into Embeddium internals" (Oculus; known, harmless).
  - GeckoLib "Unable to parse animation" ×4 (idle/attack Molang in one mob mod's animation file) and 2 Mowzie's Mobs grottol block models: cosmetic, to identify in Phase 4.
  - AllTheLeaks' EMF leak fix can't find an EMF class ("Failed to instantiate constructor"): that one leak patch is skipped.
  - "Error while indexing resource packs": one resource pack index warning.
- On-screen: Supplementaries shows "Amendments is not installed" on first launch → **Amendments added in batch 8**. Aquamirae replaces the title logo (our menu comes with FancyMenu in Phase 10).
- Not tested: entering a world, multiplayer, FPS.
