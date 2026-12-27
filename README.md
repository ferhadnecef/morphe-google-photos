# Morphe Google Photos

[![Release](https://img.shields.io/github/v/release/ferhadnecef/morphe-google-photos?label=Release&color=blue)](https://github.com/ferhadnecef/morphe-google-photos/releases)
[![License: GPL-3.0](https://img.shields.io/badge/License-GPL%20v3.0-green.svg)](https://www.gnu.org/licenses/gpl-3.0)

A modular patch suite for **Google Photos** (`com.google.android.apps.photos`): Pixel backup spoofing, non-root GmsCore / MicroG support, DCIM & timeline controls, a resumable media toolkit, Phenotype flags, and an AMOLED dark theme — all bundled as independently selectable patches for [Morphe Manager](https://github.com/MorpheApp/morphe-manager).

[🩹 Latest Bundle (.mpp)](https://github.com/ferhadnecef/morphe-google-photos/releases) · [🧩 Patch Reference](PATCHES.md)

---

## Supported versions

<!-- PATCHES_START EXPANDED -->
> **[v1.21.4](https://github.com/ferhadnecef/morphe-google-photos/releases/tag/v1.21.4)**&nbsp;&nbsp;&middot;&nbsp;&nbsp;`main`&nbsp;&nbsp;&middot;&nbsp;&nbsp;**16 patches**&nbsp;&nbsp;&middot;&nbsp;&nbsp;[Full details](PATCHES.md)

| # | App | Patches | Version | Package |
|---|---|---|---|---|
| 1 | [**Google Photos**](PATCHES.md#google-photos-comgoogleandroidappsphotos) | 16 | `8.4.0.1038368332`, `8.3.0.1032258758` (stable)<br><sub>+ 2 experimental (`8.3`)</sub> | [`com.google.android.apps.photos`](https://play.google.com/store/apps/details?id=com.google.android.apps.photos) |
<!-- PATCHES_END -->

---

## Highlights

- **Backup spoofing** — Pixel XL / Pixel 5 / hybrid 4K + AI profiles for unlimited-quality backup, with an Exynos encoder fix.
- **GmsCore / MicroG** — runs without Play Services, with push, auth, dynamic links, and account avatars.
- **DCIM & folders** — decouple `DCIM/Camera`, per-folder backup toggles, timeline filters, and USB / SD card scanning.
- **Toolkit** — deduplication, safe offload, cache cleaner, and a resumable batch export queue.
- **Privacy** — strips telemetry, analytics, and crash reporting, plus EXIF scrubbing and tracking-parameter removal on shares.
- **Phenotype flags** — search, override, and curated flag presets without root.
- **UI** — AMOLED dark theme, floating tab bar modes, and a Material 3 control hub in Settings.

See [PATCHES.md](PATCHES.md) for the full patch list, options, and presets.

---

## Install

1. Install [Morphe Manager](https://github.com/MorpheApp/morphe-manager/releases).
2. Add this bundle (`patches-bundle.json`) as a patch source, or load the `.mpp` from the [latest release](https://github.com/ferhadnecef/morphe-google-photos/releases/latest).
3. Select a supported Google Photos APK, choose patches, and patch.

---

## Build

```bash
./scripts/check-all.sh                    # security, fix, toolkit, AST & unit checks
./gradlew :patches:buildAndroid generatePatchesList   # build .mpp + regenerate patches-list.json
```

---

## License

[GNU General Public License v3.0](LICENSE). See [PATCHES.md](PATCHES.md) for the projects this fork builds on.
