# NoOp Assistant (`noop-assistant-android`)

Bluetoothイヤホン（COTSUBU系列など）の誤タップによる音声アシスタント起動や、「デフォルトのデジタル アシスタント アプリ」設定画面の勝手なポップアップを無音・無画面で握りつぶすための、超軽量・ゼロ依存 Android ダミーアシスタントアプリです。

## 設計方針（極限の負荷軽減）

- **常駐プロセス 0（待機時 RAM / バッテリー消費 0）**: `VoiceInteractionService` をあえて実装せず、`Activity` のみで構成しているため、バックグラウンド常駐しません。
- **ウィンドウ生成 0・アニメーション 0**: `android:theme="@android:style/Theme.NoDisplay"` を使用し、`onCreate()` 内で即 `finish()` します。View の生成・レイアウト・描画・画面遷移アニメーションが一切発生しません。
- **外部ライブラリ 0（Pure Java / Android Framework のみ）**: Kotlin stdlib・AndroidX・Material などの依存関係を完全排除し、R8 縮小（`isMinifyEnabled = true` / `isShrinkResources = true`）を適用した極小 APK になります。
- **権限 0・ランチャーアイコンなし**: `<uses-permission>` は一切不要で、ホーム画面やアプリ一覧を汚しません。
- **ロック画面でも画面点灯させない**: `showWhenLocked="true"` / `turnScreenOn="false"` / `excludeFromRecents="true"` / `noHistory="true"` を指定しています。

## 対応するインテント

- `android.intent.action.ASSIST`（デフォルトのデジタル アシスタント アプリに登録するため）
- `android.intent.action.VOICE_COMMAND`（Bluetooth HFP `AT+BVRA=1` からの音声コマンドを直接握りつぶすため）
- `android.intent.action.SEARCH_LONG_PRESS`（リモコン長押し検索の誤爆防止）

## 導入手順

1. [Releases](https://github.com/den3asphalt/noop-assistant-android/releases)（または GitHub Actions の Artifacts）から `noop-assistant.apk` をダウンロードしてインストールします。
2. Android の **設定 → アプリ → デフォルトのアプリ → デジタル アシスタント アプリ** を開きます。
3. **デフォルトのデジタル アシスタント アプリ** を **NoOp Assistant** に設定します。
4. （初回のみ）イヤホンから音声アシスタント起動コマンドを送った際に「アプリを選択」が出た場合は、**NoOp Assistant** を選んで「常時」をタップします。

## アンインストール方法

ランチャーアイコンは表示されないため、**設定 → アプリ → NoOp Assistant → アンインストール** から削除してください。

## ライセンス

MIT License
