# Trian Time (Forge, Minecraft 26.3)

Adds the 36-hour day from the "triantime" meme:

| Phase | Hours        | Message                              |
|-------|--------------|--------------------------------------|
| Day   | 8:00-19:59   | Daytime! Wake up!                    |
| Night | 20:00-31:59  | Nighttime! Time to go to sleep.      |
| Trian | 32:00-7:59   | Triantime! ...mostly... green.       |

* The sky/fog turns green during Trian only (fades in/out inside the phase, never during Day or Night).
* Chat announcement when the phase changes (config: `announcePhaseChanges`).
* `/trian` shows the current Trian time and phase.
* `config/triantime-common.toml`: `cycleLengthTicks` (default 24000) and `cycleStartOffsetTicks`.

## Getting the .jar
Needs JDK 25.

    ./gradlew build        # -> build/libs/triantime-1.0.0.jar

No JDK? Push this folder to a GitHub repo: the included workflow (.github/workflows/build.yml)
builds the jar and attaches it to the run as "triantime-jar" (Actions tab -> latest run -> Artifacts).

Drop the jar in the `mods` folder of a Forge 26.3 install.

## About Better Days
As of Dec 2026, Better Days has 26.3 builds for NeoForge and Fabric only, no Forge build,
so it is not a dependency. On Forge, set `cycleLengthTicks` to match whatever you use
to change the day length.
