# Maku

Pembaca manga Android bergaya Bauhaus, dibangun sebagai fork dari [Mihon](https://github.com/mihonapp/mihon).

![Maku: pembaca manga. Tanpa ribet.](docs/images/maku-banner.png)

- **Application ID:** `app.maku.reader`
- **Versi:** `0.1.0-maku.1`
- **Minimum Android:** 8.0 (API 26), sama dengan Mihon
- **Bahasa:** Indonesia sebagai bahasa utama
- **Lisensi:** Apache-2.0 (lihat `LICENSE` dan `NOTICE`)

## Tampilan

Palet poster Bauhaus:

| Warna | Hex |
|---|---|
| Merah | `#D62828` |
| Kuning | `#F4C300` |
| Biru | `#1F4E9C` |
| Krem | `#F2EBDD` |
| Tinta | `#111111` |

Tema terang dan gelap memakai sudut tegas (0 dp), garis tepi hitam 2–3 dp, kartu datar tanpa bayangan, header kuning solid di layar detail manga, serta tipografi Jost untuk seluruh teks aplikasi.

<p align="center">
  <img src="docs/images/maku-library-light.png" width="320" alt="Mockup layar Pustaka Maku, tema terang">
  <img src="docs/images/maku-library-dark.png" width="320" alt="Mockup layar Pustaka Maku, tema gelap">
</p>

*Mockup layar Pustaka (tema terang dan gelap) yang dirender ulang dari kode tema, font Jost, dan ikon Maku di repositori ini. Ini belum tangkapan layar perangkat asli.*

## Fitur

- Semua fitur inti Mihon: sumber ekstensi, perpustakaan, riwayat, pembaruan, unduhan, pelacakan, cadangan, dan pembaca manga.
- Antarmuka dan teks berbahasa Indonesia.
- Pemeriksa pembaruan mengarah ke rilis GitHub `RyuVault/Maku` (tidak ada telemetri).
- Tanpa kampanye donasi pihak ketiga; tautan dukungan mengarah ke repositori dan halaman Issues Maku.

## Build lokal

Prasyarat: JDK 21 dan Android SDK. Proyek memakai Gradle wrapper.

```bash
# APK debug
./gradlew assembleDebug -Pdist=local

# APK release bertanda tangan
export MAKU_RELEASE_SIGNING=true
export storeFile=/path/ke/to/maku-release.jks
export storePassword=...   # isi dari penyimpanan rahasia Anda
export keyAlias=maku
export keyPassword=...
./gradlew assembleRelease -Pdist=local -Penable-updater=true
```

Keluaran debug: `app/build/outputs/apk/debug/app-debug.apk`.
Keluaran release: `app/build/outputs/apk/release/`.

## CI

Workflow `.github/workflows/build.yml` membangun APK debug dan release bertanda tangan di setiap push ke `main`, tag `v*`, pull request, atau lewat `workflow_dispatch`.

Secret yang dipakai workflow:

- `KEYSTORE_BASE64` — isi berkas keystore yang di-encode base64
- `KEYSTORE_PASSWORD` — sandi penyimpanan keystore
- `KEY_ALIAS` — alias kunci (`maku`)
- `KEY_PASSWORD` — sandi kunci

Berkas keystore dan sandi tidak pernah disimpan di repositori.

## Atribusi

Maku adalah fork dari Mihon dan Tachiyomi. Kode asli serta seluruh kontribusinya tetap berada di bawah Apache License 2.0. Maku bukan produk resmi Mihon dan tidak berafiliasi dengan proyek tersebut.
