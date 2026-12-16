# UAS - Sistem Manajemen Wisata (Android Kotlin + Retrofit)

Aplikasi Mobile Android berbasis **Kotlin + Retrofit** yang terhubung ke **REST API Sistem Manajemen Wisata (UTS)** untuk pengelolaan data kategori wisata, destinasi wisata, dan pemesanan tiket.

## 1. Anggota Kelompok

| No. | NIM | Nama | Tugas |
|---|---|---|---|
| 1 | 2511500085 | Irsya | Setup project, `ApiConfig`, `ApiInterface`, model response, modul Kategori (`KategoriActivity`, `FormKategoriActivity`, `KategoriAdapter`) |
| 2 | 2511500047 | Pika | Modul Destinasi Wisata (`MainActivity`, `TambahWisataActivity`, `EditWisataActivity`, `WisataAdapter`) |
| 3 | 2511500083 | Salsa | Modul Pemesanan Tiket (`PemesananActivity`, `FormPemesananActivity`, `PemesananAdapter`) & validasi input |
| 4 | 2511500086 | Dedi | Desain UI/UX (`drawable` & `layout`), integrasi API, pengujian aplikasi & dokumentasi |

## 2. Teknologi
- **Bahasa Pemrograman:** Kotlin
- **IDE:** Android Studio
- **Minimum SDK:** API 24 (Android 7.0) | **Target SDK:** API 34/35
- **Networking & JSON Parsing:** Retrofit 2, Converter Gson, OkHttp Logging Interceptor
- **Komponen UI:** XML Layout, Material Design, RecyclerView, CardView, NumberFormat (`id-ID` Rupiah)
- **Backend API (Lanjutan UTS):** PHP 8.1+ Native REST API + MySQL/MariaDB (`db_wisata`)
- **Version Control:** Git + GitHub (`https://github.com/2511500086-DediFitrianto/PDCS_ANDROIDSTUDIO_2511500086`)

## 3. Arsitektur & Alur Sistem

```mermaid
flowchart LR
    A[Activity & Adapter<br/>com.gachorr.wisata] -->|Request HTTP<br/>GET/POST/PUT/DELETE| B[ApiConfig & ApiInterface<br/>Retrofit + Gson]
    B -->|JSON over HTTP<br/>10.0.2.2 / IP Lokal| C[REST API PHP<br/>uts-wisata/api/]
    C -->|Prepared Statement| D[(Database MySQL<br/>db_wisata)]
    D -->|Result Set| C
    C -->|Response JSON<br/>status, message, data| B
    B -->|Update RecyclerView| A
```

## 4. Fitur Aplikasi
1. **Manajemen Destinasi Wisata (`MainActivity`, `TambahWisataActivity`, `EditWisataActivity`)**
   - Menampilkan daftar destinasi wisata lengkap dengan kode wisata, nama, lokasi, dan format harga Rupiah (`Rp`).
   - Fitur pencarian destinasi wisata (`Cari` & `Reset`) serta filter cepat berdasarkan kategori melalui chip (`Semua`, `Wisata Alam`, `Sejarah & Budaya`, `Kuliner`).
   - Menambah destinasi wisata baru (`+ Wisata`), mengubah data wisata (`Edit`), dan menghapus wisata (`Hapus`).
2. **Manajemen Kategori Wisata (`KategoriActivity`, `FormKategoriActivity`)**
   - Menampilkan daftar kategori wisata (`GET`), pencarian kategori, tambah kategori baru (`POST`), ubah kategori (`PUT`), dan hapus kategori (`DELETE`).
3. **Manajemen Pemesanan Tiket (`PemesananActivity`, `FormPemesananActivity`)**
   - Menampilkan daftar transaksi pemesanan tiket (`GET`), pencarian pemesanan, buat pemesanan tiket baru (`POST`), ubah data/status pemesanan (`pending`, `lunas`, `batal`) via `PUT`, dan hapus data (`DELETE`).

## 5. Struktur Folder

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
├── screenshot/
│   └── README.txt
├── build.gradle.kts
├── gradle.properties
├── gradlew
├── gradlew.bat
├── settings.gradle.kts
├── link-video.txt
├── README.md
└── .gitignore
```

## 6. Cara Menjalankan

### A. Menjalankan Server Backend API (UTS)
1. Jalankan **Apache** dan **MySQL** melalui XAMPP / Laragon.
2. Pastikan folder backend **`uts-wisata`** sudah berada di `htdocs` / `www` dan database **`db_wisata`** sudah di-import dari `database/schema.sql`.
3. Uji akses API melalui browser di `http://localhost/uts-wisata/api/wisata.php`.

### B. Menjalankan Aplikasi Android
1. Clone repository atau buka folder proyek di **Android Studio**:
   ```bash
   git clone https://github.com/2511500086-DediFitrianto/PDCS_ANDROIDSTUDIO_2511500086.git
   ```
2. Tunggu proses **Gradle Sync** hingga seluruh library (`Retrofit`, `Gson`, `OkHttp`) selesai dimuat.
3. Sesuaikan `BASE_URL` di dalam file `app/src/main/java/com/gachorr/wisata/api/ApiConfig.kt`:
   - **Android Emulator:** `http://10.0.2.2/uts-wisata/`
   - **Perangkat HP Fisik (satu jaringan Wi-Fi):** `http://<IP-LAPTOP>/uts-wisata/`
4. Pastikan izin `INTERNET` dan `android:usesCleartextTraffic="true"` telah aktif di `AndroidManifest.xml`.
5. Jalankan aplikasi dengan menekan **Run (`Shift + F10`)**.

## 7. Integrasi Endpoint API (`ApiInterface.kt`)

Base URL Emulator: `http://10.0.2.2/uts-wisata/`

| Modul | Method | Endpoint | Activity Terkait |
|---|---|---|---|
| Wisata | `GET` | `api/wisata.php` / `?search=` | `MainActivity` |
| Wisata | `POST` | `api/wisata.php` | `TambahWisataActivity` |
| Wisata | `PUT` | `api/wisata.php?id={id}` | `EditWisataActivity` |
| Wisata | `DELETE` | `api/wisata.php?id={id}` | `MainActivity` (`WisataAdapter`) |
| Kategori | `GET` | `api/kategori.php` / `?search=` | `KategoriActivity` |
| Kategori | `POST` | `api/kategori.php` | `FormKategoriActivity` |
| Kategori | `PUT` | `api/kategori.php?id={id}` | `FormKategoriActivity` |
| Kategori | `DELETE` | `api/kategori.php?id={id}` | `KategoriActivity` (`KategoriAdapter`) |
| Pemesanan | `GET` | `api/pemesanan.php` / `?search=` | `PemesananActivity` |
| Pemesanan | `POST` | `api/pemesanan.php` | `FormPemesananActivity` |
| Pemesanan | `PUT` | `api/pemesanan.php?id={id}` | `FormPemesananActivity` |
| Pemesanan | `DELETE` | `api/pemesanan.php?id={id}` | `PemesananActivity` (`PemesananAdapter`) |

## 8. Penanganan Response & Status HTTP
Seluruh model response (`KategoriResponse.kt`, `WisataResponse.kt`, `PemesananResponse.kt`) memetakan format JSON dari backend UTS:

```json
{
  "status": true,
  "message": "Pesan response",
  "data": {}
}
```

- **200 OK / 201 Created:** Menampilkan `Toast` berhasil dan memperbarui list adapter (`updateData()`).
- **400 Bad Request:** Menampilkan pesan validasi input tidak valid dari server.
- **404 Not Found:** Menampilkan notifikasi data tidak ditemukan.
- **409 Conflict:** Menampilkan peringatan data unik duplikat (`kode_kategori`, `kode_wisata`, `kode_pemesanan`, `email`).
- **onFailure (Network Error):** Menampilkan notifikasi gagal terhubung ke server lokal.

## 9. Pengujian
Jalankan aplikasi pada Emulator / perangkat Android dan simpan hasil tangkapan layar ke folder `screenshot/`:
1. Halaman utama daftar destinasi wisata (`MainActivity`), filter chip kategori, & fitur pencarian.
2. Tambah wisata (`TambahWisataActivity` - HTTP 201) & edit wisata (`EditWisataActivity` - HTTP 200).
3. Halaman kategori wisata (`KategoriActivity` & `FormKategoriActivity`).
4. Halaman pemesanan tiket (`PemesananActivity` & `FormPemesananActivity`).
5. Konfirmasi hapus data (`DELETE`) dan penanganan validasi error (`400` / `409`).

## 10. GitHub
Repository: `https://github.com/2511500086-DediFitrianto/PDCS_ANDROIDSTUDIO_2511500086`

```bash
git add README.md
git commit -m "Add UAS README documentation"
git push origin master
```

## 11. Video Presentasi
Seluruh anggota kelompok tampil dengan wajah dan suara jelas untuk mendemonstrasikan aplikasi Android yang terhubung dengan REST API, serta menjelaskan bagian kode yang dikerjakan. Upload video ke Google Drive yang sama dan masukkan link ke `link-video.txt`:
`https://drive.google.com/drive/folders/1gO5V74ec7pDbDtdV6fbdmoo7EdGvwVIt?usp=sharing`
