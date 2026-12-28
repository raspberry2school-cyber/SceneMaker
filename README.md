# Sprite Scene

Compose visual-novel style pictures from character sprites and backgrounds, in the browser or on Android.

- **Web:** https://raspberry2school-cyber.github.io/SceneMaker/
- **Android:** download the latest APK from [Releases](https://github.com/raspberry2school-cyber/SceneMaker/releases)

> **Back up your library.** Your characters and backgrounds are stored only on your own device. Use **Export** regularly.

## Making a scene

- Pick a background. Zoom it with the slider, the mouse wheel or a two-finger pinch, then drag to move it.
- Show characters, drag them around, resize, mirror and filter them, and change their expressions.
- Save your own filter presets. They work on both characters and backgrounds.
- Add a dialogue box and stickers (sweat drop, anger vein, hearts).
- **Copy image** puts the scene in your clipboard. If that is not possible (as in the Android app), you get a PNG file to save.

## Adding characters

Click **+ Add character** and choose:

- **Expression sheet:** one image with the body and the faces together.
- **Separate files:** body images plus face images, or a `.zip`. Faces must be named like `ch2d_CH01_face_00.png`. Each body becomes its own character.

**Trim to what changes** keeps the body’s own hair and accessories and only replaces what differs. To fix a character later, use **Edit expressions** (move, crop edges, recalculate positions). Rename with **✎ Rename** or a double-click.

## Upscaling (optional)

Tick **Upscale small images on import** to enlarge images under 1920 px with the WaifuXL model (×2). You compare before and after, then choose. It runs on your device and can be very slow, especially on phones.

## Saving and backups

- Changes to your **library** (characters, backgrounds, presets, names) are saved automatically.
- The **current scene** (dialogue text, stickers, placement) is not part of the library or of backups. Copy the image before closing.
- The website, the Android app and each browser have **separate libraries**. Nothing is synced or uploaded.
- You **will lose your library** if you clear the site data, uninstall the app or clear its storage. Private browsing does not keep it.

**Export** creates a `.json` file with the items you select. **Import** loads it on another device or for a friend. New names given to the built-in characters are not exported. Only import files from people you trust.

## Installing and updating on Android

1. Download the APK on your phone and open it.
2. Allow installation from that source if Android asks.
3. To update, install the new APK **over** the old one. Do not uninstall first. There is no automatic update yet.

## For the maintainer

- The whole app is `web/index.html`. Committing to `main` redeploys the website and builds a new APK.
- Signing needs the repository secrets `KEYSTORE_B64` and `KEY_PASSWORD`. Keep a private copy: without the same key, updates cannot be installed over the app.
- Never commit the keystore or the secrets file.

## Credits

Unofficial, non-commercial fan project. Fate artwork belongs to TYPE-MOON, Marvelous, Aniplex and their respective owners. It will be removed at the rights holders’ request. Not for sale or monetisation.

Uses the [WaifuXL](https://github.com/TheFutureGadgetsLab/WaifuXL) super-resolution model (Apache-2.0) and [ONNX Runtime Web](https://github.com/microsoft/onnxruntime) (MIT).
