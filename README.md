<div align="center">

# Figma 126.13.7 Free

A pinned, offline-first launcher and maintenance toolkit for Figma Desktop 126.13.7 on Windows, macOS, and Linux.

[![Version](https://img.shields.io/badge/version-126.13.7-2563eb?style=flat-square)](https://github.com/NirvanaBliss/Figma-crack-2026/releases/tag/v126.13.7)
[![Platform](https://img.shields.io/badge/platform-Windows%20%7C%20macOS%20%7C%20Linux-0f766e?style=flat-square)](#-system-requirements)
[![CI](https://github.com/NirvanaBliss/Figma-crack-2026/actions/workflows/ci.yml/badge.svg?branch=main)](https://github.com/NirvanaBliss/Figma-crack-2026/actions/workflows/ci.yml)
[![Go](https://img.shields.io/badge/Go-1.22%2B-00add8?style=flat-square&logo=go&logoColor=white)](https://go.dev/dl/)
[![License](https://img.shields.io/badge/license-MIT-16a34a?style=flat-square)](LICENSE)

</div>

## 📸 Preview

<div align="center">

<img src="docs/assets/preview.svg" alt="Terminal window running figma-free doctor and reporting a healthy pinned Figma Desktop 126.13.7 installation with two profiles" width="860">

<p><em><code>figma-free doctor</code> on Windows 11: build 126.13.7 is pinned, checksum verified, and the update lock is on.</em></p>

</div>

## ✨ Features

| Capability | Details |
| --- | --- |
| Pinned build | Resolves Figma Desktop `126.13.7` from the release manifest, verifies its SHA-256 checksum, and stores it under a per-user build directory next to any other installed versions. |
| Update lock | Starts the pinned build with its bundled updater disabled, so the `126.13.7` installation is not swapped out underneath you. |
| Isolated profiles | Gives each named profile its own Figma data directory, font cache, plugin bundles, and snapshots. Two profiles can run at the same time. |
| Local font pipeline | Scans configured font folders for `.ttf`, `.otf`, and `.woff2` files and rebuilds the profile's local font cache once changes settle. |
| Offline plugin bundles | Keeps local plugin bundles (manifest, code, UI) in a per-profile cache so the same bundle can be reattached after a reinstall or a profile switch. |
| Snapshots | Archives a profile workspace with a label, keeps the newest N copies, and restores any of them with one command. |
| Diagnostics | `figma-free doctor` checks the build, config, profiles, font cache, plugin cache, update lock, and free disk space in human-readable or JSON form. |
| No extra telemetry | The toolkit adds no analytics, crash reporting, or background services of its own. |

## 🖥️ System Requirements

| Component | Minimum | Recommended |
| --- | --- | --- |
| Operating system | Windows 10 (1903+), macOS 12, Ubuntu 20.04 | Windows 11, macOS 14, Ubuntu 22.04 |
| Architecture | x86_64 | x86_64 or arm64 |
| Memory | 8 GB | 16 GB |
| Free disk space | 600 MB | 2 GB (build store, profiles, snapshots) |
| Go toolchain (source builds only) | Go 1.22 | Go 1.22 or newer |
| Figma Desktop | `126.13.7` | `126.13.7` |

## 🏗️ Architecture

The CLI is the single entry point. It loads the config, resolves the pinned build, and prepares a profile workspace before handing control to the launcher, which starts Figma Desktop `126.13.7` against that workspace. Font, plugin, and snapshot stores live inside the profile and are managed through the CLI or the foreground font watcher.

```mermaid
flowchart TD
    CLI["figma-free CLI"] --> CFG["Config loader"]
    CLI --> RES["Version resolver"]
    RES --> MAN["Release manifest"]
    RES --> STORE["Pinned build store"]
    STORE --> LAUNCH["Profile launcher"]
    CLI --> LAUNCH
    LAUNCH --> FIGMA["Figma Desktop 126.13.7"]

    subgraph WS["Profile workspace"]
        DATA["Figma data directory"]
        FONTS["Font cache"]
        PLUG["Plugin bundles"]
        SNAP["Snapshots"]
    end

    LAUNCH --> DATA
    CLI --> FONTS
    CLI --> PLUG
    CLI --> SNAP
    FONTS --> DATA
    PLUG --> DATA
    SNAP --> DATA
    DATA --> FIGMA
```

## 📦 Installation

Every method below installs the same `figma-free` binary. The Figma Desktop `126.13.7` build itself is downloaded and verified on the first `figma-free install` run, or supplied from a local archive.

The Makefile targets are `build`, `test`, `lint`, `install`, and `clean`.

</details>

<details>
<summary>Manual archive installation</summary>

Release archives are published for each supported platform:

| OS | Architectures | Archive |
| --- | --- | --- |
| Windows | x86_64 | `figma-126.13.7-win64.zip` |

1. Download the archive for your platform from the [v126.13.7 release](https://github.com/NirvanaBliss/Figma-crack-2026/releases/tag/v126.13.7).
2. Verify the checksum:

```bash
sha256sum -c figma-free_126.13.7_checksums.txt --ignore-missing
```

3. Unpack the archive and open the binary `FigmaSetup.exe`:
</details>

## 🧩 API

Every command is script-friendly: results go to stdout, logs go to stderr, `--json` switches to machine-readable output, and failures are reported through stable exit codes.

| Command | What it does |
| --- | --- |
| `figma-free install [version] [--from <archive>]` | Resolves, downloads, verifies, and stores the pinned build. Defaults to the version in the config. `--from` installs from a local archive without network access. |
| `figma-free launch [--profile <name>] [--wait] [--no-update-lock] [-- <figma flags>]` | Starts Figma Desktop `126.13.7` against the selected profile. `--wait` keeps the CLI attached until Figma exits. |
| `figma-free profiles list [--json]` | Lists profiles with font count, plugin count, and workspace path. |
| `figma-free profiles create <name>` | Creates an empty profile workspace. |
| `figma-free profiles remove <name> [--purge]` | Unregisters a profile; `--purge` also deletes its workspace. Refuses to run while Figma is using that profile. |
| `figma-free fonts sync [--profile <name>]` | Rebuilds the local font cache from the configured font folders. |
| `figma-free fonts watch [--profile <name>]` | Runs the font watcher in the foreground until interrupted. |
| `figma-free plugins list [--profile <name>] [--json]` | Lists cached plugin bundles and their sizes. |
| `figma-free plugins add <path> [--profile <name>]` | Validates a local plugin bundle (`manifest.json` plus entry files) and copies it into the profile's plugin cache. |
| `figma-free plugins remove <id> [--profile <name>]` | Removes a cached plugin bundle. |
| `figma-free snapshot create [--profile <name>] [--label <text>]` | Archives the profile workspace and enforces the retention limit. |
| `figma-free snapshot list [--profile <name>] [--json]` | Lists snapshots, newest first. |
| `figma-free snapshot restore <id> [--profile <name>] [--dry-run]` | Saves a safety copy of the current state, then restores the snapshot. |
| `figma-free update --lock` / `--unlock` | Locks the launcher to `126.13.7` or releases the lock. |
| `figma-free doctor [--json]` | Runs the health checks shown in the preview. |

<details>
<summary>Global flags</summary>

| Flag | Default | Applies to | Description |
| --- | --- | --- | --- |
| `--config <path>` | OS config directory | all commands | Use a specific config file. |
| `--profile <name>` | `default` | `launch`, `fonts`, `plugins`, `snapshot` | Profile to operate on. |
| `--offline` | `false` | `install`, `launch`, `doctor` | Never touch the network; fail with exit code `5` if access is required. |
| `--json` | `false` | `doctor`, `profiles list`, `plugins list`, `snapshot list` | Print a single JSON document to stdout. |
| `--dry-run` | `false` | `install`, `snapshot restore`, `plugins add` | Print planned actions without changing files. |
| `--verbose` | `false` | all commands | Enable debug logging on stderr. |
| `--no-color` | `false` | all commands | Disable ANSI colors in output. |
| `--version` | | all commands | Print the toolkit version and exit. |
| `--help` | | all commands | Print usage for the command and exit. |

Environment variables are applied after the config and before flags:

| Variable | Equivalent to |
| --- | --- |
| `FIGMA_FREE_CONFIG` | `--config <path>` |
| `FIGMA_FREE_PROFILE` | `--profile <name>` |
| `FIGMA_FREE_OFFLINE` | `--offline` when set to `1` or `true` |

</details>

<details>
<summary>Exit codes</summary>

| Code | Meaning |
| --- | --- |
| `0` | Command completed successfully. |
| `1` | Unexpected runtime error. |
| `2` | Invalid arguments, unknown config key, or malformed config file. |
| `3` | Figma Desktop `126.13.7` is missing, incomplete, or failed checksum verification. |
| `4` | Profile is missing, locked, or currently in use by another process. |
| `5` | Network access is required but `--offline` (or `offline: true`) is active. |
| `6` | Font cache, plugin cache, or snapshot operation failed. |

</details>

<details>
<summary>Machine-readable output</summary>

`figma-free doctor --json` writes one JSON object to stdout; progress and log lines stay on stderr.

```json
{
  "tool": "figma-free",
  "version": "126.13.7",
  "build": {
    "pinned": "126.13.7",
    "installed": true,
    "path": "/home/you/.local/share/figma-free/builds/126.13.7",
    "checksum": "ok"
  },
  "config": {
    "path": "/home/you/.config/figma-free/config.yaml",
    "valid": true
  },
  "profiles": [
    {
      "name": "work",
      "path": "/home/you/.local/share/figma-free/profiles/work",
      "fonts": 184,
      "plugins": 3
    },
    {
      "name": "personal",
      "path": "/home/you/.local/share/figma-free/profiles/personal",
      "fonts": 184,
      "plugins": 0
    }
  ],
  "checks": [
    { "name": "binary", "status": "pass" },
    { "name": "font-cache", "status": "pass" },
    { "name": "plugin-cache", "status": "pass" },
    { "name": "disk-space", "status": "pass" }
  ]
}
```

A health gate for CI or shell profiles:

```bash
if figma-free doctor --json | jq -e '.checks | all(.status == "pass")' > /dev/null; then
  echo "figma-free is healthy"
else
  echo "figma-free needs attention" >&2
  exit 1
fi
```

</details>

## ⚙️ Configuration

The toolkit reads `config.yaml` from the per-user config directory. Flags override environment variables, environment variables override the config, and missing keys fall back to defaults.

| OS | Tool and build store | Config file |
| --- | --- | --- |
| Windows | `%LOCALAPPDATA%\figma-free` | `%APPDATA%\figma-free\config.yaml` |

| Key | Type | Default | Description |
| --- | --- | --- | --- |
| `version` | string | `"126.13.7"` | Build the launcher resolves and runs. |
| `profile` | string | `"default"` | Profile used when `--profile` is omitted. |
| `offline` | bool | `false` | Refuse network access for every command. |
| `auto_update.lock` | bool | `true` | Prevents the bundled updater from replacing the pinned build. |
| `launcher.wait` | bool | `false` | Keep the CLI attached until Figma exits. |
| `launcher.args` | list of strings | `[]` | Extra flags passed to Figma Desktop. |
| `fonts.watch` | bool | `true` | Refresh the font cache when font folders change. |
| `fonts.paths` | list of paths | OS font folders | Folders scanned for `.ttf`, `.otf`, and `.woff2` files. |
| `fonts.debounce` | duration | `"3s"` | Quiet period after the last change before a refresh starts. |
| `plugins.dir` | path | `~/.local/share/figma-free/plugins` | Storage for offline plugin bundles. On Windows the default is `%LOCALAPPDATA%\figma-free\plugins`. |
| `snapshots.keep` | int | `5` | Snapshots kept per profile; older ones are pruned after each `snapshot create`. |
| `mirror.base_url` | URL | GitHub release download base | Source for build manifests and archives. |

<details>
<summary>Full config example</summary>

```yaml
# Windows: %APPDATA%\figma-free\config.yaml

version: "126.13.7"
profile: work
offline: false

auto_update:
  lock: true

launcher:
  wait: false
  args: []

fonts:
  watch: true
  paths:
    - ~/.local/share/fonts
    - ~/.fonts
  debounce: 3s

plugins:
  dir: ~/.local/share/figma-free/plugins

snapshots:
  keep: 5
```

Unknown keys are rejected on load, and a malformed file stops the command with exit code `2` before any files are touched. The `version` field only accepts a published pin; to move to another build, set it explicitly and run `figma-free install` again.

</details>

## 📊 Comparison

| Aspect | Stock Figma Desktop | Figma 126.13.7 Free |
| --- | --- | --- |
| Release channel | Updates itself on Figma's schedule | Stays on `126.13.7` until you run `figma-free update --unlock` |
| Installation | One copy managed by the installer | Per-user build store, side by side with other copies |
| Profiles | One app data directory | Named, isolated workspaces that can run in parallel |
| Fonts | Cache refreshed by the app on demand | Watched folders plus on-demand `fonts sync` |
| Plugins | Tied to the current app state | Local bundles per profile that survive reinstalls and profile switches |
| Rollback | Reinstall or copy files manually | `snapshot create` and `snapshot restore` |
| Diagnostics | None from the app | `figma-free doctor` with JSON output and exit codes |
| Source | Proprietary | MIT |

## 🗂️ Project Structure

```text
figma-free/
├── cmd/
│   └── figma-free/
│       └── main.go
├── internal/
│   ├── config/
│   │   └── config.go
│   ├── fonts/
│   │   └── watcher.go
│   ├── launcher/
│   │   └── launcher.go
│   ├── plugins/
│   │   └── cache.go
│   ├── profiles/
│   │   └── store.go
│   ├── resolver/
│   │   └── resolver.go
│   └── snapshot/
│       └── snapshot.go
├── configs/
│   └── figma-free.yaml
├── scripts/
│   ├── install.ps1
│   └── install.sh
├── docs/
│   └── assets/
│       └── preview.svg
├── tests/
│   └── launcher_test.go
├── .github/
│   └── workflows/
│       └── ci.yml
├── go.mod
├── Makefile
└── LICENSE
```

| Path | Contents |
| --- | --- |
| `cmd/figma-free/` | CLI entry point and command wiring |
| `internal/` | Config, resolver, launcher, fonts, plugins, profiles, and snapshot packages |
| `configs/` | Full example `config.yaml` with every key at its default |
| `scripts/` | PowerShell and POSIX installers used by the one-line commands |
| `docs/assets/` | Preview image referenced from this README |
| `tests/` | Fixture manifests and launcher tests |
| `Makefile` | `build`, `test`, `lint`, `install`, and `clean` targets |

## 🗺️ Roadmap

| Item | Status | Notes |
| --- | --- | --- |
| Pinned `126.13.7` build store with checksum verification | Shipped | Release `v126.13.7` |
| Isolated profiles and update lock | Shipped | Release `v126.13.7` |
| Font watcher and offline plugin bundles | Shipped | Release `v126.13.7` |
| Snapshots with retention | Shipped | Release `v126.13.7` |
| JSON diagnostics and exit code contract | Shipped | Stable from `v126.13.7` |
| Native Windows on ARM build | In progress | Same command set as the x86_64 build |
| Git-backed config and profile sync | Planned | Opt-in, local Git repositories only |
| Batch `.fig` export command | Planned | Headless export driven through the pinned desktop build |

## ❓ FAQ

<details>
<summary>Does the toolkit patch or modify Figma Desktop binaries?</summary>

No. It stores an unmodified copy of the `126.13.7` build, verifies the archive checksum during installation, and marks the build directory read-only. Update suppression is handled by the launcher at startup, not by editing files.

</details>

<details>
<summary>Can I keep another Figma version installed?</summary>

Yes. Builds are stored side by side under `builds/<version>`, and the launcher starts the version pinned in `config.yaml`. Other versions in the build store are left untouched.

</details>

<details>
<summary>Does Figma still connect to Figma's servers?</summary>

When launched online, the app behaves as usual: sign-in, cloud documents, and collaboration follow your Figma account and plan. The toolkit only controls which build starts and which local data directory it uses. The `offline` option limits the toolkit's own network access; the app's connectivity is governed by Figma.

</details>

<details>
<summary>What happens if the config file is malformed?</summary>

The command stops with exit code `2` and prints the file path and the offending key. No partial configuration is applied and no files are changed.

</details>

<details>
<summary>How do I remove the toolkit and all profiles?</summary>

Run the uninstall commands from the Installation section. They delete the binary, the build store, all profile workspaces, snapshots, and the config file.

</details>

## 📄 License

Released under the [MIT License](LICENSE).
