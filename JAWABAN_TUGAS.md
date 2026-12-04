# Tugas Praktikum Minggu 1 — Jawaban

Nama: Dimas Zhafran Adiwiyoto
NIM: 124140029

## Bagian 1: Hasil kerja

### 1. Tautan commit dan target yang dijalankan

- Repository: https://github.com/Dimas331/LaporKampus
- Commit: https://github.com/Dimas331/LaporKampus/commit/3f53c0b
- Target yang dijalankan: **Desktop (JVM)** dengan perintah `./gradlew :desktopApp:run`
- Tampilan saat berjalan: lihat `screenshot-desktop.png`

Aplikasi menampilkan teks:

> Halo, Dimas Zhafran Adiwiyoto! NIM 124140029 - Desktop (Java ...)

### 2. Error yang ditemui dan cara memperbaikinya

Saat mencoba build target Android muncul error:

```
Could not determine the dependencies of task ':androidApp:compileDebugJavaWithJavac'.
> Failed to find target with hash string 'android-37.1' in:
  C:\Users\lenovo\AppData\Local\Android\Sdk
```

Penyebab: paket **Android SDK Platform 37.1** di komputer belum ter-install lengkap —
folder `platforms\android-37.1` tidak berisi `android.jar`, sehingga Gradle/AGP tidak
menemukan target `android-37.1`.

Perbaikan: buka **Android Studio > SDK Manager > SDK Platforms**, lalu install ulang
**Android SDK Platform 37 (API 37)** hingga selesai (atau jalankan
`sdkmanager "platforms;android-37"`). Setelah `android.jar` ada, build Android
(`./gradlew :androidApp:assembleDebug`) bisa berjalan. Karena tugas cukup satu target,
saya tetap menjalankan target **Desktop** yang tidak membutuhkan Android SDK.

## Bagian 2: Pemahaman

### 1. Dua kode di `commonMain` dan dua di folder platform

**Yang masuk `commonMain` (dipakai semua target):**
1. `shared/src/commonMain/kotlin/com/dimas/laporkampus/App.kt` — berisi UI Compose
   (tampilan sapaan) yang sama untuk Android dan Desktop.
2. `shared/src/commonMain/kotlin/com/dimas/laporkampus/Greeting.kt` — berisi logika
   sapaan "Halo, ..." beserta NIM dan nama platform.

**Yang masuk folder platform:**
1. `shared/src/androidMain/kotlin/com/dimas/laporkampus/Platform.android.kt` — berisi
   `actual` untuk Android, memakai `android.os.Build` untuk mendapatkan versi Android.
2. `shared/src/jvmMain/kotlin/com/dimas/laporkampus/Platform.jvm.kt` — berisi `actual`
   untuk Desktop/JVM, memakai `System.getProperty("java.version")`.

**Kenapa compiler menolak build kalau `actual` untuk satu target hilang?**

Kata kunci `expect` di `commonMain` hanya sebuah **janji/alamat** bahwa implementasinya
akan disediakan oleh setiap platform. Compiler belum tahu isi fungsinya, jadi ia
menunggu pasangan `actual` di tiap target (androidMain, jvmMain, dan seterusnya). Kalau
salah satu target tidak punya `actual`, compiler di target itu tidak punya implementasi
nyata untuk dipanggil sehingga muncul error "no actual declaration" / unresolved
reference, dan build untuk target tersebut gagal. Karena itu jumlah dan nama `expect`
harus selalu cocok dengan `actual` di setiap target.
