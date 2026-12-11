# Epic Fight × GoetyRevelation Fix (efgrfix)

[日本語](#日本語) | [English](#english)

GitHub: https://github.com/ChIliOill/epicfight-goetyrevelation-fix

## 日本語

### このModについて

Epic Fight 20.15.2 と Goety: Revelation 2.3.5〜2.3.6(同梱の RevelationFix 4.8〜4.9)を一緒に使うための、非公式の互換Modです。元のModのjarは変更しません。

- 起動中の書き換え失敗によるクラッシュを防ぎます
- マント(ケープ)の描画を、今の Epic Fight に合わせます
- 戦闘モードで終末神装備の形が崩れるのを直します

このModは、下記の各Modの作者とは関係ありません。このModを入れた状態の不具合は、各Modの作者ではなく、このModの[Issues](https://github.com/ChIliOill/epicfight-goetyrevelation-fix/issues)に報告してください。

### 必要なMod

- [Epic Fight](https://www.curseforge.com/minecraft/mc-mods/epic-fight-mod)
- [Goety: Revelation](https://www.curseforge.com/minecraft/mc-mods/goety-revelation)
- [Goety](https://www.curseforge.com/minecraft/mc-mods/goety)
- [Curios API](https://www.curseforge.com/minecraft/mc-mods/curios)
- [EndingLibrary](https://www.curseforge.com/minecraft/mc-mods/endinglibrary)

### 対応版

Minecraft 1.20.1 / Forge 47.4(47.4.27 と 47.4.28 を使用)

| Epic Fight | Goety: Revelation(RevelationFix) | Goety | 確認内容 |
|---|---|---|---|
| 20.15.2 | 2.3.5(4.8) | 2.5.59.0 | 起動、ワールド参加 |
| 20.15.2 | 2.3.6(4.9) | 2.5.61.1 | 起動、ワールド参加、見た目(目視) |

対応しているのは、Epic Fight 20.15.2、Goety: Revelation 2.3.5〜2.3.6、RevelationFix 4.8〜4.9、Forge 47.4.0 以上 48 未満です。ほかの版では、読み込み時にForgeのエラー画面で止まります。確認できた版が増えたら、対応範囲を広げます。専用サーバーとマルチプレイは未確認です。

### 既知の問題

- 攻撃モーション中の防具とマントは、十分に確認していません
- Modが多い環境では未確認です
- Epic Fight や Goety: Revelation の更新後は、動かなくなる可能性があります。崩れる・落ちる場合は、このModを抜いて確認してください

### 自分でビルドする方法

WindowsのGit BashとJDK 17が必要です。

1. [MixinSquared](https://github.com/Bawnorton/MixinSquared) 0.3.9 のjarを次の場所に置きます
   - `libs/mixinsquared-common-0.3.9.jar`
   - `src/main/resources/META-INF/jarjar/mixinsquared-forge-0.3.9.jar`
2. Minecraft 1.20.1とForge 47.4.28を一度起動して、ランチャーの`libraries`フォルダを用意します
3. `mods`フォルダに次のjarを置きます
   - `GoetyRevelation-2.3.5.jar`
   - `epic-fight-20.15.2-mc1.20.1-forge.jar`
   - `EndingLibrary-1.20.1-2.2.3-all.jar`
4. ビルドします

```sh
MODS_DIR="C:/path/to/mods" sh build.sh
```

| 環境変数 | 内容 |
|---|---|
| `MODS_DIR` | 必須。上のjarがある`mods`フォルダ |
| `JAVA_HOME` | JDK 17。未設定ならPATHの`javac`と`jar` |
| `MC_LIBRARIES` | `libraries`フォルダ。未設定ならPrism Launcherの場所 |
| `MIXINEXTRAS_MOD` | MixinExtras を同梱するjar名。未設定なら EndingLibrary |

毎回指定しない場合は、`build.local.sh`に書いてください(Gitには含まれません)。出力は`build/efgrfix-1.0.2.jar`です。ビルドのたびに`build`フォルダは作り直されます。

### ライセンス

このModは[GNU General Public License v3.0](LICENSE)です。

配布するjarには [MixinSquared](https://github.com/Bawnorton/MixinSquared) 0.3.9 を同梱しています。MixinSquared はMIT Licenseです(Copyright (c) 2023-present Bawnorton / Copyright (c) 2022-present LlamaLad7)。ライセンス全文は[LICENSE_MixinSquared](LICENSE_MixinSquared)にあります。配布するjarにも、`LICENSE`と`LICENSE_MixinSquared`が入っています。

### 謝辞

- Epic Fight の開発者の皆さん
- Goety: Revelation、RevelationFix、EndingLibrary の開発者の皆さん
- Goety の開発者Polarice3さん
- Curios API の開発者の皆さん
- MixinSquared のBawnortonさん、MixinExtras のLlamaLad7さん

## English

### About

An unofficial compatibility mod for using Epic Fight 20.15.2 together with Goety: Revelation 2.3.5 to 2.3.6 (and its bundled RevelationFix 4.8 to 4.9). It does not modify the original mod jars.

- Prevents the startup crash caused by a failing mixin
- Adapts cape rendering to the current Epic Fight
- Fixes the distorted shape of Apocalyptium armor in Epic Fight (battle) mode

This mod is not affiliated with the authors of the mods listed below. Please report problems that occur with this mod installed to [this mod's Issues](https://github.com/ChIliOill/epicfight-goetyrevelation-fix/issues), not to them.

### Required mods

- [Epic Fight](https://www.curseforge.com/minecraft/mc-mods/epic-fight-mod)
- [Goety: Revelation](https://www.curseforge.com/minecraft/mc-mods/goety-revelation)
- [Goety](https://www.curseforge.com/minecraft/mc-mods/goety)
- [Curios API](https://www.curseforge.com/minecraft/mc-mods/curios)
- [EndingLibrary](https://www.curseforge.com/minecraft/mc-mods/endinglibrary)

### Supported versions

Minecraft 1.20.1 / Forge 47.4 (tested with 47.4.27 and 47.4.28)

| Epic Fight | Goety: Revelation (RevelationFix) | Goety | What was checked |
|---|---|---|---|
| 20.15.2 | 2.3.5 (4.8) | 2.5.59.0 | Startup, joining a world |
| 20.15.2 | 2.3.6 (4.9) | 2.5.61.1 | Startup, joining a world, visual check |

Supported: Epic Fight 20.15.2, Goety: Revelation 2.3.5 to 2.3.6, RevelationFix 4.8 to 4.9, and Forge 47.4.0 up to but not including 48. With other versions, Forge stops at its loading error screen. The supported range will be widened as more versions are confirmed to work. Dedicated servers and multiplayer are untested.

### Known issues

- Armor and cape during attack animations have not been thoroughly checked
- This mod has not been tested in a large modpack
- Updates to Epic Fight or Goety: Revelation may break this mod. If you see distortion or crashes, remove it and check again

### Building from source

Requires Git Bash on Windows and JDK 17.

1. Put the [MixinSquared](https://github.com/Bawnorton/MixinSquared) 0.3.9 jars here
   - `libs/mixinsquared-common-0.3.9.jar`
   - `src/main/resources/META-INF/jarjar/mixinsquared-forge-0.3.9.jar`
2. Launch Minecraft 1.20.1 with Forge 47.4.28 once so the launcher's `libraries` folder is populated
3. Put these jars in a `mods` folder
   - `GoetyRevelation-2.3.5.jar`
   - `epic-fight-20.15.2-mc1.20.1-forge.jar`
   - `EndingLibrary-1.20.1-2.2.3-all.jar`
4. Build

```sh
MODS_DIR="C:/path/to/mods" sh build.sh
```

| Variable | Meaning |
|---|---|
| `MODS_DIR` | Required. The `mods` folder containing the jars above |
| `JAVA_HOME` | JDK 17. If unset, `javac` and `jar` from PATH |
| `MC_LIBRARIES` | The `libraries` folder. Defaults to Prism Launcher's |
| `MIXINEXTRAS_MOD` | Name of a jar that bundles MixinExtras. Defaults to EndingLibrary |

To avoid typing these each time, put them in `build.local.sh` (ignored by Git). The output is `build/efgrfix-1.0.2.jar`. The `build` folder is recreated on every build.

### License

This mod is licensed under the [GNU General Public License v3.0](LICENSE).

The distributed jar bundles [MixinSquared](https://github.com/Bawnorton/MixinSquared) 0.3.9, which is under the MIT License (Copyright (c) 2023-present Bawnorton / Copyright (c) 2022-present LlamaLad7). The full text is in [LICENSE_MixinSquared](LICENSE_MixinSquared). The distributed jar also includes `LICENSE` and `LICENSE_MixinSquared`.

### Credits

- The Epic Fight developers
- The developers of Goety: Revelation, RevelationFix and EndingLibrary
- Polarice3, developer of Goety
- The Curios API developers
- Bawnorton (MixinSquared) and LlamaLad7 (MixinExtras)
