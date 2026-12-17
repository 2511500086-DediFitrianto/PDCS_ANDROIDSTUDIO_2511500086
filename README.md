# UAS - Sistem Manajemen Wisata (Android Kotlin + Retrofit)

Aplikasi Mobile Android berbasis **Kotlin + Retrofit** yang terhubung ke **REST API Sistem Manajemen Wisata (UTS)** untuk mengimplementasikan operasi CRUD (`GET`, `POST`, `PUT`, `DELETE`), pencarian, detail data, serta penanganan error jaringan dan validasi server.

- **Tema:** Sistem Manajemen Wisata
- **Package Name:** `com.gachorr.wisata`
- **Repository REST API (Backend UTS):** `https://github.com/2511500086-DediFitrianto/uts-wisata` *(sesuaikan dengan link repo API kelompok)*
- **Repository Android (UAS):** `https://github.com/2511500086-DediFitrianto/PDCS_ANDROIDSTUDIO_2511500086`
- **Endpoint Utama yang Digunakan:** `api/wisata.php` (didukung endpoint relasi `api/kategori.php` dan `api/pemesanan.php`)

---

## 1. Anggota Kelompok & Pembagian Tugas (Implementasi & Presentasi)

| No. | NIM | Nama | Peran & Tugas UAS Sesuai Modul |
|---|---|---|---|
| 1 | 2511500086 | Dedi | **Tema, Database, Koneksi & Dokumentasi:** Menjelaskan Tema Sistem Manajemen Wisata, ERD & `database/schema.sql`, endpoint utama (`api/wisata.php`), `BASE_URL`, demo koneksi + Logcat `GET 200 OK`, penyusunan `README.md`, `screenshots/`, serta kesimpulan presentasi |
| 2 | 2511500085 | Irsya | **GET (List, Search, Detail & RecyclerView):** Implementasi dan demo menampilkan daftar data (`MainActivity`, `KategoriActivity`, `PemesananActivity`), pencarian (`GET ?search=`), detail data (`GET ?id=`), `Adapter`, `RecyclerView`, loading, dan empty state |
| 3 | 2511500047 | Pika | **POST (Tambah Data):** Implementasi dan demo form tambah (`TambahWisataActivity`, `FormKategoriActivity`, `FormPemesananActivity`), validasi input client, serta demo response `201 Created`, `409 Conflict`, dan `404 Not Found` |
| 4 | 2511500083 | Salsa | **PUT & DELETE (Edit & Hapus Data):** Implementasi dan demo form edit (`EditWisataActivity`, `PUT ?id=`), dialog konfirmasi hapus (`DELETE ?id=`), pembacaan `errorBody`, pengecekan `status == true`, dan auto-refresh list |

---

## 2. Teknologi & Stack Android
- **IDE:** Android Studio
- **Bahasa:** Kotlin (`viewBinding = true`)
- **Minimum SDK:** API 24 | **Target SDK:** API 34/35
- **Networking & Async:** Retrofit 2, Converter Gson, Kotlin Coroutines (`lifecycleScope` + `Dispatchers.IO`), OkHttp Logging Interceptor
- **UI & Komponen:** Material Design, `RecyclerView`, `CardView`, `NumberFormat` (`id-ID`)
- **Backend API:** PHP 8.1+ Native REST API + MySQL/MariaDB (`db_wisata`)

---

## 3. Arsitektur Database (ERD) & Pemetaan Field Endpoint Utama

### A. Relasi Database (`db_wisata`)
- `kategori.id_kategori` (PK) **1 : N** `wisata.id_kategori` (FK)
- `wisata.id_wisata` (PK) **1 : N** `pemesanan.id_wisata` (FK)

### B. Tabel Mapping Field (`api/wisata.php`)
Sesuai kontrak REST API kelompok, berikut pemetaan 3 peran field pada endpoint utama `api/wisata.php`:

| Peran Field | Nama Field API | Tipe Data | Keterangan & Penggunaan di Android |
|---|---|---|---|
| **Field Utama (Teks)** | `nama_wisata` | `VARCHAR` | Ditampilkan paling menonjol pada setiap item kartu `RecyclerView` (`item_wisata.xml`) |
| **Field Unik** | `kode_wisata` | `VARCHAR (UNIQUE)` | Kode unik destinasi (contoh: `WS100`, `WST-006`). Tidak boleh duplikat; digunakan untuk pengujian error `409 Conflict` |
| **Field Foreign Key (FK)** | `id_kategori` (kirim) / `nama_kategori` (tampil) | `INT (FK)` / `VARCHAR` | Saat `POST` dan `PUT`, aplikasi mengirim angka ID (`id_kategori`). Saat `GET`, server melakukan `JOIN` ke tabel `kategori` sehingga tampil nama relasinya (`nama_kategori`) |

> **Catatan Edit (`PUT`):** Apabila response `GET` hanya menampilkan `nama_kategori` tanpa `id_kategori`, pengguna menginput ID kategori secara manual sesuai data master pada tabel `kategori` (contoh: `1` = Wisata Alam, `2` = Sejarah & Budaya, `3` = Kuliner).

---

## 4. Konfigurasi `BASE_URL` & Perangkat

Pengaturan koneksi server terdapat pada `app/src/main/java/com/gachorr/wisata/api/ApiConfig.kt`:

- **Perangkat Uji:** Android Emulator (Medium Phone API 37.0)
- **BASE_URL Emulator:**
  ```kotlin
  private const val BASE_URL = "http://10.0.2.2/uts-wisata/api/"
  ```
- **BASE_URL HP Fisik (Opsional, satu jaringan Wi-Fi):**
  ```kotlin
  private const val BASE_URL = "http://192.168.1.10/uts-wisata/api/" // Sesuaikan IP LAN laptop
  ```
- **Izin Jaringan (`AndroidManifest.xml`):**
  - `<uses-permission android:name="android.permission.INTERNET" />`
  - `<uses-permission android:name="android.permission.ACCESS_NETWORK_STATE" />`
  - `android:usesCleartextTraffic="true"`

---

## 5. Struktur Folder Proyek

```text
PDCS_ANDROIDSTUDIO_2511500086/
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/gachorr/wisata/
│   │       │   ├── adapter/
│   │       │   │   ├── KategoriAdapter.kt
│   │       │   │   ├── PemesananAdapter.kt
│   │       │   │   └── WisataAdapter.kt
│   │       │   ├── api/
│   │       │   │   ├── ApiConfig.kt
│   │       │   │   └── ApiInterface.kt
│   │       │   ├── model/
│   │       │   │   ├── KategoriResponse.kt
│   │       │   │   ├── PemesananResponse.kt
│   │       │   │   └── WisataResponse.kt
│   │       │   ├── EditWisataActivity.kt
│   │       │   ├── FormKategoriActivity.kt
│   │       │   ├── FormPemesananActivity.kt
│   │       │   ├── KategoriActivity.kt
│   │       │   ├── MainActivity.kt
│   │       │   ├── PemesananActivity.kt
│   │       │   └── TambahWisataActivity.kt
│   │       ├── res/
│   │       │   ├── drawable/
│   │       │   │   ├── bg_banner_gradient.xml
│   │       │   │   ├── bg_chip_brown.xml
│   │       │   │   ├── bg_search_rounded.xml
│   │       │   │   ├── ic_launcher_background.xml
│   │       │   │   └── ic_launcher_foreground.xml
│   │       │   ├── layout/
│   │       │   │   ├── activity_edit_wisata.xml
│   │       │   │   ├── activity_form_kategori.xml
│   │       │   │   ├── activity_form_pemesanan.xml
│   │       │   │   ├── activity_kategori.xml
│   │       │   │   ├── activity_main.xml
│   │       │   │   ├── activity_pemesanan.xml
│   │       │   │   ├── activity_tambah_wisata.xml
│   │       │   │   ├── item_kategori.xml
│   │       │   │   ├── item_pemesanan.xml
│   │       │   │   └── item_wisata.xml
│   │       │   ├── mipmap/
│   │       │   ├── values/
│   │       │   └── xml/
│   │       └── AndroidManifest.xml
│   └── build.gradle.kts
├── gradle/
├── screenshots/
│   ├── 01-koneksi.png
│   ├── 02-list.png
│   ├── 03-search-atau-detail.png
│   ├── 04-form-tambah.png
│   ├── 05-post-201.png
│   ├── 06-put-200.png
│   ├── 07-delete-200.png
│   └── 08-gagal.png
├── build.gradle.kts
├── gradle.properties
├── gradlew
├── gradlew.bat
├── settings.gradle.kts
├── README.md
└── .gitignore
```

---

## 6. Cara Menjalankan Aplikasi

### Langkah 1: Jalankan Server Backend API
1. Buka **XAMPP** atau **Laragon**, lalu jalankan service **Apache** dan **MySQL**.
2. Pastikan folder proyek backend **`uts-wisata`** berada di direktori `htdocs` (XAMPP) atau `www` (Laragon).
3. Pastikan database **`db_wisata`** sudah dibuat dan di-import dari file `database/schema.sql`.
4. Verifikasi API berjalan dengan membuka `http://localhost/uts-wisata/api/wisata.php` di browser dan pastikan muncul response JSON dengan `"status": true`.

### Langkah 2: Jalankan Aplikasi Android
1. Clone repository ini:
   ```bash
   git clone https://github.com/2511500086-DediFitrianto/PDCS_ANDROIDSTUDIO_2511500086.git
   ```
2. Buka proyek di **Android Studio** dan tunggu proses **Gradle Sync** selesai.
3. Pastikan `BASE_URL` pada `ApiConfig.kt` sudah mengarah ke `http://10.0.2.2/uts-wisata/api/` (untuk Emulator).
4. Pilih perangkat **Android Emulator** dan tekan tombol **Run (`Shift + F10`)**.

---

## 7. Daftar Bukti Screenshot (`screenshots/`)

Seluruh bukti pengujian CRUD dan Logcat OkHttp tersimpan di dalam folder `screenshots/`:

| No. | Nama File | Keterangan Bukti Pengujian |
|---|---|---|
| 1 | `01-koneksi.png` | Koneksi awal aplikasi ke API kelompok + Logcat OkHttp `GET .../wisata.php 200 OK` |
| 2 | `02-list.png` | Tampilan `RecyclerView` daftar destinasi wisata yang terisi data dari database `db_wisata` |
| 3 | `03-search-atau-detail.png` | Hasil pencarian wisata menggunakan keyword (`GET ?search=`) / tampilan detail data (`GET ?id=`) |
| 4 | `04-form-tambah.png` | Tampilan form `TambahWisataActivity` yang sudah diisi data valid sebelum tombol Simpan ditekan |
| 5 | `05-post-201.png` | Logcat `POST .../wisata.php 201 Created`, muncul `Toast` berhasil, dan list otomatis bertambah |
| 6 | `06-put-200.png` | Form `EditWisataActivity` + Logcat `PUT .../wisata.php?id=... 200 OK` + `Toast` berhasil & data list berubah |
| 7 | `07-delete-200.png` | Dialog konfirmasi hapus data + Logcat `DELETE .../wisata.php?id=... 200 OK` + item terhapus dari list |
| 8 | `08-gagal.png` | Pengujian validasi error (`409 Conflict` / `404 Not Found`) beserta tampilan `Toast` pesan error dari server |

### Penjelasan Kasus Gagal (`08-gagal.png`)
Permintaan `POST` gagal dengan kode status **409 Conflict** karena `kode_wisata` yang diinput sudah terdaftar di database (`UNIQUE constraint`), sehingga server menolak penyimpanan duplikat dan aplikasi menampilkan pesan error dari `errorBody` melalui `Toast`.

---
