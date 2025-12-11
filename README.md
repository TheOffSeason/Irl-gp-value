# IRL Value RuneLite Plugin

Light‑hearted RuneLite plugin that shows the estimated real‑world value of items based on a configurable “dollars per million GP” rate. Hover or examine items in your inventory, bank, or on the ground to get a tooltip with the IRL value.

## How it works
- Listens for examine menu entries on items (inventory, bank, ground).
- Fetches the current GE price via RuneLite’s `ItemManager`.
- Converts GP to your chosen currency using the configured rate (default $0.18 per million GP).
- Adds a tooltip such as `IRL: $1.23 (123,456 gp)`.

## Configure
In RuneLite settings, search for **IRL Value** and adjust:
- **USD per million**: dollars received per 1,000,000 GP (default `0.18`).
- **Currency symbol**: prefix for display (default `$`).
- **Show raw GP**: toggle showing the GP total alongside the IRL value.

## Build & install
1. `mvn package`
2. The shaded plugin JAR will be in `target/irl-value-1.0-SNAPSHOT.jar`.
3. Drop the JAR into your RuneLite `plugins` directory (or use the external plugin loader).

## Notes
- This is purely for humor; don’t use it for real-world trading.
- Prices are based on GE data available to RuneLite and may lag behind live market swings.
- Ground item stack sizes can be tricky; if the client can’t resolve the stack quantity the plugin assumes 1x.

