# Distance Horizon — a Minecraft Fabric mod

Distance Horizon is a client-side Fabric mod for Minecraft 26.3 that extends the visible horizon of the world to 32 chunks, letting players see much farther into the distance while keeping vanilla terrain, lighting, and chunk rendering fully intact. It is a client-only distance horizon mod, so it requires no server-side installation, does not alter simulation distance or server view distance, and re-applies the extended render distance whenever you join a new world or server.

## Install

1. Install Fabric Loader for Minecraft 26.3 (0.20.1 or newer).
2. Install Fabric API for Minecraft 26.3 into your `mods` folder.
3. Place the built `distancehorizon-1.0.0.jar` into the Minecraft `mods` folder.
4. Launch Minecraft using the Fabric profile. Java 25 or newer is required.

## Use

1. Start Minecraft with the mod installed and load any singleplayer world or join a server.
2. The mod automatically sets the client render distance to 32 chunks once a world is active.
3. If you switch worlds or servers, the mod re-applies the 32-chunk horizon automatically whenever the render distance drops below it.
4. No in-game configuration is needed. If your hardware struggles with the extended horizon, lower the `HORIZON_DISTANCE` value in `DistanceHorizonClient.java` and rebuild the mod.

Note: rendering 32 chunks requires additional client memory and GPU/CPU capacity. If performance drops, reduce the horizon distance constant.

---

More Minecraft mod projects by EnderDevelopment: https://github.com/EnderDevelopment

Project page: https://dash.enderdevelopment.com/community/cdf307a4-bb4d-4f9b-90be-d9eac9ef06aa?utm_source=github&utm_medium=readme&utm_campaign=auto_publish&utm_content=cdf307a4-bb4d-4f9b-90be-d9eac9ef06aa
