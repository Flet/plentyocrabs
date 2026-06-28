# Crabs o' Plenty

A Fabric mod for Minecraft Java Edition that adds crab mobs. This repository starts with one passive red crab.

## Tech Stack

- Minecraft: 26.2
- Mod loader: Fabric
- Java: 25 (required by Minecraft 26.2)
- Build tool: Gradle (Loom)

## Quick Start

1. Install Java 25 (e.g. Temurin 25 or `brew install temurin@25`).
2. Run the dev client:

```bash
./gradlew runClient
```

3. Get a crab in-game, any of these ways:
   - In creative, find the **Red Crab Spawn Egg** in the **Spawn Eggs** tab (or grab it
     with `/give @s crabsoplenty:red_crab_spawn_egg`), then right-click to place a crab, or
   - Run `/summon crabsoplenty:red_crab`.

Red crabs also spawn naturally on beaches.

## Parent + Kid Workflow

1. Code side (you): adjust entity behavior, spawning, and renderer classes.
2. Art side (your 11-year-old): edit the texture at
	`src/main/resources/assets/crabsoplenty/textures/entity/red_crab.png`
	(see `red_crab_template_note.txt` in the same folder for size/layout tips).
3. Save the PNG and rerun `./gradlew runClient` to see the change in-game.

## Blockbench Notes

The crab currently uses a simple placeholder model built in code
(`src/client/java/com/crabsoplenty/client/model/RedCrabModel.java`) so it shows up
in-game right away. To swap in a custom model:

- Start with a low-resolution texture (64x32 is what the placeholder uses).
- Keep model pivots centered and parts named consistently (`body`, `left_claw`, etc.).
- Export from Blockbench with **File → Export → Java Entity** (Mojang mappings), then
  paste the generated geometry into `createBodyLayer()` in `RedCrabModel.java` and
  update the part fields / `setupAnim` to match. Keep the class name and its `LAYER`
  id (`"red_crab"`, `"main"`) unchanged so the renderer keeps working.

## Packaging

Build a release jar with:

```bash
./gradlew build
```

Output is placed in `build/libs/`, ready for CurseForge upload.

## Installing on Windows (sharing builds with another PC)

What you share is the built jar: `build/libs/crabs-o-plenty-0.1.0.jar`. To run it, the
Windows PC needs three things, all for **Minecraft 26.2**: Fabric Loader, the Fabric API
mod, and this mod. You do **not** need to install Java to *play* — the Minecraft launcher
downloads the correct Java runtime automatically. (Java 25 is only needed to *build*.)

### Recommended: Prism Launcher

1. Install [Prism Launcher](https://prismlauncher.org/) (free) and sign in with the Minecraft account.
2. **Add Instance → Minecraft 26.2 → Mod Loader: Fabric**, then create it.
3. Select the instance → **Edit → Mods → View Folder** to open its mods folder.
4. Put two jars in that folder:
   - **Fabric API** for 26.2 — from [Modrinth](https://modrinth.com/mod/fabric-api) (choose the `0.153.0+26.2` file).
   - **crabs-o-plenty-…jar** — the build (see "Where to get the mod jar" below).
5. Launch the instance.

Tip: in Prism, **Export Instance** makes a zip you can import on the other PC for an identical setup.

### Alternative: official Minecraft launcher

1. Run the [Fabric installer](https://fabricmc.net/use/installer/), choose **26.2**, install — it adds a "fabric-loader 26.2" profile.
2. Open the mods folder: press `Win+R`, type `%APPDATA%\.minecraft\mods`, press Enter (create the `mods` folder if it doesn't exist).
3. Drop the **Fabric API** jar and the **crabs-o-plenty** jar in there.
4. In the launcher, pick the **fabric-loader 26.2** profile and Play.

### Where to get the mod jar

- **A build you made:** `build/libs/crabs-o-plenty-0.1.0.jar` — send it via Google Drive, Discord, a USB stick, etc.
- **GitHub Releases (see below):** download the jar attached to the latest release.

### One-click updater (easiest for repeat updates)

`scripts/` contains a double-click updater so updating is effortless: it downloads the
latest release jar **and** the matching Fabric API into the mods folder, replacing the old
ones automatically.

Set up once: open `scripts/update-crabs-o-plenty.ps1` and set `$Repo` to your GitHub
`owner/name` (and `$ModsFolder` if not using the default `.minecraft` location — Prism users
paste their instance's mods-folder path). Send both files in `scripts/` to the Windows PC
(keep them together in one folder). After that, every update is just **double-click
`update-crabs-o-plenty.bat`** → relaunch Minecraft.

Notes: the repo must be public (or add a GitHub token) and have at least one published
release; the updater manages only the mod jars — Fabric Loader is still installed once via
Prism or the Fabric installer above.

> ⚠️ Versions must match. Fabric Loader, Fabric API, and Minecraft all need to be **26.2**.
> Fabric API is required (the game won't load this mod without it). If you later change the
> mod's Minecraft version, update Fabric API on the other PC too.

## Releasing a build (automatic jar on GitHub)

This repo includes a release workflow (`.github/workflows/release.yml`). Once the project is
on GitHub, publishing a downloadable build is just a tag push:

```bash
# (optionally bump mod_version in gradle.properties first)
git tag v0.1.0
git push origin v0.1.0
```

GitHub Actions builds the mod and attaches the jar to a new **Release**, can be 
downloaded from the repository's **Releases** page.

### Publishing to CurseForge / Modrinth (optional, for the public launch)

The same workflow can also push tagged releases to CurseForge and/or Modrinth, but it stays
**dormant until you opt in** — no file editing required. When you're ready to publish publicly,
create the project on the platform(s), then in GitHub → repo **Settings → Secrets and variables
→ Actions** add:

| Platform | Secret | Variable |
|---|---|---|
| CurseForge | `CURSEFORGE_TOKEN` (API token) | `CURSEFORGE_ID` (numeric project id) |
| Modrinth | `MODRINTH_TOKEN` (API token) | `MODRINTH_ID` (project id/slug) |

Add only the platform(s) you want; the next `v*` tag then publishes there automatically.
Minecraft version, loader, and the Fabric API dependency are read from `fabric.mod.json`, so
they stay correct as you update. Until you add these, releases just go to GitHub (great for
sharing dev builds).

First time on GitHub? Create an empty repository there, then:

```bash
git remote add origin https://github.com/<you>/<repo>.git
git add -A
git commit -m "Initial commit"
git push -u origin main
```

## License

CC0-1.0 (see `LICENSE`).
