# Crownfall performance guide (0.4.1-alpha.1)

## Why 0.4.0 stuttered and mobs looked like 5 fps
Mobs moving at ~5 fps while the frame rate is fine means the **server tick** is slow (the game runs a server inside your client). Causes found:
1. **Background Chunky pre-generation (KI-58)** ran on every new world. With ~70 structure/biome mods each chunk is very expensive, so it hogged the tick. **Removed.**
2. Simulation distance was the default 12 chunks, so thousands of mobs (400+ mods) were ticking around you. New default **6**.
3. 399 mods, many tiny. **41 low-value mods cut** (see changelog).
4. 12 GB heap with default JVM flags gives long garbage-collection pauses. Use the flags below.

## Recommended settings (CurseForge app -> instance Settings)
- **Allocated memory: 8 GB** (8192 MB). Use 10 GB only if you have 32 GB of RAM and run shaders. 12 GB is worse, not better.
- **Java arguments** (Java 17):
```
-XX:+UseG1GC -XX:+ParallelRefProcEnabled -XX:MaxGCPauseMillis=130 -XX:+UnlockExperimentalVMOptions -XX:+DisableExplicitGC -XX:+AlwaysPreTouch -XX:G1NewSizePercent=28 -XX:G1MaxNewSizePercent=50 -XX:G1HeapRegionSize=16M -XX:G1ReservePercent=15 -XX:G1MixedGCCountTarget=3 -XX:InitiatingHeapOccupancyPercent=20 -XX:G1MixedGCLiveThresholdPercent=90 -XX:G1RSetUpdatingPauseTimePercent=0 -XX:SurvivorRatio=32 -XX:+PerfDisableSharedMem -XX:MaxTenuringThreshold=1
```
- Set Xms = Xmx (CurseForge does this when you set the slider).
- In-game: render distance 10-12, simulation distance 6 (8 if it stays smooth). Defaults are shipped for new instances.
- Pre-generate on purpose, not during play: `/chunky radius 1500` then `/chunky start` once, and leave the world idle (see KI-58).
- If it still hitches: run `/spark tps` and `/spark profiler start` for 2 minutes, then `/spark profiler stop` and send the link.
