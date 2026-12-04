This is a Kotlin Multiplatform project targeting Android, Desktop (JVM).

* [/shared](./shared/src) is for code that will be shared across your Compose Multiplatform applications.
  It contains several subfolders:
  - [commonMain](./shared/src/commonMain/kotlin) is for code that’s common for all targets.
  - Other folders are for Kotlin code that will be compiled for only the platform indicated in the folder name.
    For example, if you want to use Apple’s CoreCrypto for the iOS part of your Kotlin app,
    the [iosMain](./shared/src/iosMain/kotlin) folder would be the right place for such calls.
    Similarly, if you want to edit the Desktop (JVM) specific part, the [jvmMain](./shared/src/jvmMain/kotlin)
    folder is the appropriate location.

## Alamat API

Aplikasi memakai API publik JSONPlaceholder: `https://jsonplaceholder.typicode.com`
(endpoint yang dipakai: `GET /posts`, `GET /posts/{id}`, `POST /posts`).

## Penyimpanan lokal dan offline-first

Aplikasi menyimpan laporan di SQLite lewat SQLDelight, jadi daftar terakhir tetap tampil
saat mode pesawat. Jaringan hanya menyegarkan isi database.

- Skema: `shared/src/commonMain/sqldelight/com/dimas/laporkampus/db/Laporan.sq` (tabel
  `LaporanEntity`) dan `Draf.sq` (tabel `Draf`).
- Driver: Android memakai `AndroidSqliteDriver`, desktop memakai berkas `laporkampus.db`.
- Alur: `SumberLaporanOffline.pantauSemua()` membaca database sebagai Flow, lalu
  `segarkan()` mengambil data server dan menulisnya ke database dalam satu transaksi.
- Draf form disimpan otomatis 500 ms setelah berhenti mengetik.
- Uji offline: buka aplikasi sekali saat online, tutup, nyalakan mode pesawat, lalu buka
  lagi. Daftar terakhir tetap tampil dengan pesan "Offline. Menampilkan data terakhir."

![Mode pesawat, daftar terakhir tetap tampil](screenshot-p7-offline.png)

## Fitur khusus platform

Kebutuhan ditulis di `commonMain`, caranya ditulis per platform. Android memakai implementasi
asli, desktop memakai versi sederhana supaya alurnya tetap bisa diuji.

| Fitur | commonMain | Android | Desktop |
| --- | --- | --- | --- |
| Kamera | `rememberAmbilFoto` (expect composable, hasil `ByteArray?`) | izin `CAMERA` lalu `TakePicturePreview` | memilih berkas foto |
| Lokasi | `PenyediaLokasi`, `gedungTerdekat` | `LocationManager` setelah izin lokasi | mengembalikan `null`, pilih manual |
| Notifikasi | `Pemberitahu` | channel `status` + `NotificationCompat` | mencetak ke konsol |

- Izin dideklarasikan di `androidApp/src/main/AndroidManifest.xml`: `CAMERA`,
  `ACCESS_FINE_LOCATION`, `ACCESS_COARSE_LOCATION`, `POST_NOTIFICATIONS`, dan `VIBRATE`.
- Izin diminta saat tombolnya ditekan. Kalau ditolak, form tetap bisa dikirim tanpa foto,
  lokasi diisi manual, dan status tetap terlihat di layar detail.
- Setelah izin kamera ditolak, form menampilkan tombol **Buka Pengaturan**.
- Implementasi dibuat di titik masuk: `MainActivity` dan `desktopApp/main.kt`, lalu diberikan
  ke `App` lewat constructor.
- Versi palsu `PemberitahuPalsu` dan `PenyediaLokasiPalsu` dipakai untuk pengujian tanpa
  kamera atau GPS.

![Form dengan tombol Ambil foto bukti dan Gedung terdekat](screenshot-p8-form.png)

## Peta navigasi

```
Beranda (RuteBeranda)
  -> ketuk kartu -----> Detail (RuteDetail(id))   membawa id laporan
  -> tombol + --------> Form (RuteForm)
  -> tab Asisten -----> Asisten (RuteAsisten)
  -> tab Profil ------> Profil (RuteProfil)

Detail -> Kembali  : popBackStack ke Beranda
Form   -> terkirim : popBackStack ke Beranda (form dibuang dari tumpukan)
Tab bawah          : popUpTo(start) + saveState + launchSingleTop + restoreState
```

Lima rute wajib Bank Proyek: daftar, detail, form, fitur AI (Asisten), dan profil.

### Running the apps

Use the run configurations provided by the run widget in your IDE's toolbar. You can also use these commands and options:

- Android app: `./gradlew :androidApp:assembleDebug`
- Desktop app:
  - Hot reload: `./gradlew :desktopApp:hotRun --auto`
  - Standard run: `./gradlew :desktopApp:run`

### Running tests

Use the run button in your IDE's editor gutter, or run tests using Gradle tasks:

- Android tests: `./gradlew :shared:testAndroidHostTest`
- Desktop tests: `./gradlew :shared:jvmTest`

---

Learn more about [Kotlin Multiplatform](https://www.jetbrains.com/help/kotlin-multiplatform-dev/get-started.html)…
