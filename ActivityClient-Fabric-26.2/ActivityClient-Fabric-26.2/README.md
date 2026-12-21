# Activity Client — Fabric 26.2

A client-side starter project for Minecraft Java 26.2.

## Included in this starter
- Fabric client entrypoint.
- Module registry with the agreed module names.
- Right Shift toggle-state test.
- GitHub Actions workflow that builds the JAR and uploads it as an artifact.

## Visual-feature scope
This project is intentionally limited to information the client can legitimately observe:
- Player and mob highlighting only when entities are visible.
- Tracers only to visible entities.
- Item highlighting for dropped items in view.
- Chest/storage highlighting only for visible blocks.
- Ore highlighting only for exposed ores.
- Saved waypoints and a local activity HUD.

It does not attempt to reveal entities or blocks through walls, predict hidden ore locations, bypass server protections, or evade anti-cheat.

## Build with GitHub Actions
1. Create a GitHub repository.
2. Upload the contents of this folder to the repository root.
3. Open the **Actions** tab.
4. Select **Build Activity Client** and wait for the workflow to finish.
5. Open the completed workflow run and download the `activityclient-jar` artifact.

The workflow uses Java 25 and Gradle 9.8.2, matching the current 26.2 toolchain used by the project template.

## Important status
This is the first buildable framework pass, not the finished ESP renderer. The module registry and toggle-state test are in place; the next implementation pass adds the actual on-screen menu, HUD, waypoint persistence, and visible-only renderers. Do not treat a module name appearing in the registry as proof that its visual renderer is already implemented.
