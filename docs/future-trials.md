# Future trials

Things the team wants to try later. Each one says what to try, why we're waiting and how to test it.

| Added | Trial | Why not now | How to test | Owner/when |
|---|---|---|---|---|
| 2026-12-01 | **Medieval Origins Revival 6.7.x** (currently pinned to 6.6.0) | 6.7.x needs Origins (Fabric) ≥1.10.2 running through Sinytra Connector + Forgified Fabric API + Connector Extras. On Origins (Forge) it crashes at boot (missing Cardinal Components class). Team chose 6.6.0 for stability (marko, 2026-12-01) | On a branch: remove Origins (Forge) and Origins: Classes (Forge) if they clash, add Origins (Fabric), Sinytra Connector, Forgified Fabric API and Connector Extras, unpin MOR and Icarus, then run `tools/boot-test.sh` and a client launch. Compare boot time, log errors and the MOR powers that come back (KI-3, KI-4). Keep it only if it boots clean and the race powers work in a playtest | After Phase 2 batch 1, before the class/race balance pass |
