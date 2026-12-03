<div align="center">

# 🍃 ResQFood

**Selamatkan makanan sisa, hemat uangmu.**

Aplikasi Android untuk menemukan dan memesan makanan sisa berkualitas dari toko di sekitarmu dengan harga diskon. Lebih sedikit makanan terbuang, lebih banyak yang terselamatkan.

![Kotlin](https://img.shields.io/badge/Kotlin-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)
![Android](https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)
![Material Design 3](https://img.shields.io/badge/Material_Design_3-757575?style=for-the-badge&logo=materialdesign&logoColor=white)
![PHP](https://img.shields.io/badge/PHP-777BB4?style=for-the-badge&logo=php&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)

*Project Native Mobile Programming (1604C052) · Gasal 2026-2027 · Universitas Surabaya*

</div>

---

## 📖 Tentang Aplikasi

Setiap hari, toko roti, warung makan, dan kafe punya makanan layak makan yang tidak terjual. **ResQFood** mempertemukan toko yang punya makanan sisa dengan pengguna yang ingin makan enak dengan harga lebih hemat.

Cara kerjanya sederhana:

1. 🔍 **Temukan** makanan sisa dari toko-toko terdekat.
2. 🧾 **Pesan** (reservasi) dan pilih jam pengambilan.
3. 📍 **Ambil** makananmu di lokasi toko sebelum jam pengambilan berakhir.

---

## ✨ Fitur Utama

| Fitur | Penjelasan |
|---|---|
| 🔐 **Login & Register** | Daftar akun dan masuk. Sesi disimpan sehingga tidak perlu login ulang. |
| 🏠 **Home** | Ringkasan makanan sisa terbaru dari data server. |
| 🔎 **Explore + Filter** | Jelajahi semua makanan, dengan filter kategori (RadioButton: Semua, Makanan, Minuman) dan CheckBox "hanya yang stoknya tersedia". |
| 📄 **Detail Makanan** | Foto, deskripsi, harga asli dan harga diskon, stok, jam pengambilan, dan nama toko. |
| 🛒 **Reservasi** | Isi jumlah porsi, pilih jam pengambilan lewat Spinner, dan total harga dihitung otomatis. |
| 📦 **Riwayat Pesanan** | Daftar pesanan milik pengguna yang sedang login. |
| 👤 **Profil** | Info akun dan tombol keluar (logout). |
| 📤 **Bagikan** | Bagikan makanan ke aplikasi lain (Implicit Intent). |
| 🗺️ **Buka Lokasi** | Buka alamat toko langsung di Google Maps (Implicit Intent). |

---

## 🖼️ Tampilan Aplikasi

> Tambahkan screenshot di folder `docs/screenshots/` lalu ganti nama file di bawah.

| Login | Home | Explore | Detail | Reservasi |
|:---:|:---:|:---:|:---:|:---:|
| ![Login](docs/screenshots/login.png) | ![Home](docs/screenshots/home.png) | ![Explore](docs/screenshots/explore.png) | ![Detail](docs/screenshots/detail.png) | ![Reservasi](docs/screenshots/reservation.png) |

---

## 🧰 Teknologi

| Bagian | Yang digunakan |
|---|---|
| Bahasa | Kotlin |
| Antarmuka | XML Layout + ViewBinding |
| Desain | Material Design 3 (tema, palet warna, komponen Material) |
| Navigasi | Multi-Activity + Fragment dengan `BottomNavigationView` |
| Daftar data | `RecyclerView` + Adapter + `CardView` |
| Jaringan | **Volley** (`StringRequest`) |
| Format data | **JSON** (diparsing dengan `JSONObject` / `JSONArray`) |
| Gambar | **Picasso** |
| Backend | REST API buatan sendiri dengan **PHP** |
| Database | **MySQL / MariaDB** (`resqfood_db`) |
| SDK | minSdk 26 · targetSdk 37 |

---

## 🏗️ Arsitektur Singkat

```
┌─────────────────────┐   HTTP + JSON (Volley)   ┌──────────────────┐      ┌────────────┐
│  Aplikasi Android   │ ───────────────────────▶ │  REST API (PHP)  │ ───▶ │   MySQL    │
│  Kotlin + XML       │ ◀─────────────────────── │  resqfood-api/   │ ◀─── │ resqfood_db│
└─────────────────────┘                          └──────────────────┘      └────────────┘
```

### Endpoint API

| Endpoint | Method | Fungsi |
|---|---|---|
| `register.php` | POST | Mendaftarkan pengguna baru |
| `login.php` | POST | Masuk dan mengambil data pengguna |
| `get_foods.php` | GET | Mengambil semua makanan beserta data toko |
| `get_food_detail.php?id=` | GET | Mengambil detail satu makanan |
| `create_order.php` | POST | Membuat pesanan baru |
| `get_orders.php?user_id=` | GET | Mengambil riwayat pesanan pengguna |

### Struktur Project

```
ResQFood/
├── app/src/main/java/com/macnich/resqfood/
│   ├── activity/     # Login, Register, Main, FoodDetail, Reservation
│   ├── fragment/     # Home, Explore, Orders, Profile
│   ├── adapter/      # FoodAdapter, OrderAdapter (RecyclerView)
│   └── model/        # Food, Order, Merchant
├── app/src/main/res/ # Layout XML, tema, warna, drawable
└── backend/
    ├── resqfood_db.sql       # Struktur dan data awal database
    └── resqfood-api/         # Endpoint PHP
```

---

## 🚀 Cara Menjalankan

Server API berjalan lokal (belum di-deploy), jadi backend harus dinyalakan dulu.

### 1. Siapkan server dan database

1. Pasang **XAMPP** (atau Laragon), lalu nyalakan **Apache** dan **MySQL**.
2. Buka **phpMyAdmin** (`http://localhost/phpmyadmin`).
3. Buat database baru bernama `resqfood_db`, lalu **import** file `backend/resqfood_db.sql`.
4. Salin folder `backend/resqfood-api` ke folder web server:
   - XAMPP: `C:\xampp\htdocs\resqfood-api`
   - Laragon: `C:\laragon\www\resqfood-api`
5. Uji di browser: buka `http://localhost/resqfood-api/get_foods.php`. Jika muncul JSON dengan `"result":"SUCCESS"`, server sudah siap.

> Koneksi database di file PHP memakai `host: localhost`, `user: root`, `password: kosong`, `database: resqfood_db`. Sesuaikan jika konfigurasi MySQL-mu berbeda.

### 2. Jalankan aplikasi

1. Buka folder project di **Android Studio**, lalu tunggu Gradle sync selesai.
2. Jalankan di **emulator Android**. Alamat server di kode adalah `http://10.0.2.2/resqfood-api/...`, yaitu alamat khusus emulator untuk mengakses `localhost` laptop.
3. Daftar akun baru di halaman Register, lalu login.

### 📱 Menjalankan di HP asli

`10.0.2.2` hanya bekerja di emulator. Untuk HP asli:

1. Sambungkan HP dan laptop ke **Wi-Fi yang sama**.
2. Cek IP laptop (`ipconfig` di Windows, misalnya `192.168.1.10`).
3. Ganti `10.0.2.2` dengan IP tersebut di semua URL Volley (cari teks `10.0.2.2` di project).
4. Pastikan firewall mengizinkan koneksi masuk ke Apache.

---

## 🤖 Deklarasi Penggunaan AI

Sesuai aturan project, berikut deklarasi penggunaan AI generatif:

| Tool | Digunakan untuk |
|---|---|
| **ChatGPT (GPT)** | Membantu import/dependensi dan memberi arahan serta kerangka (boilerplate) kode |
| **Google Gemini** | Membantu import/dependensi dan memberi arahan serta kerangka (boilerplate) kode |
| **Claude (Anthropic)** | Mengecek kesesuaian kode dengan materi kuliah dan dokumen ketentuan project, serta menyusun daftar perbaikan |

---

## 👥 Tim

| NRP | Nama | GitHub |
|---|---|---|
| [160424086] | [Vicky Michael Ken Santoso] | [@ich145](https://github.com/ich145) |
| [160424085] | [Avista Vidia] | [@AvistaVidia](https://github.com/AvistaVidia) |
| [160424088] | [Yudhistira Satriawira Yudha] | [@ydxstr](https://github.com/ydxstr) |

**Nama kelompok:** [Terserah]
---

<div align="center">

Dibuat dengan ☕ dan semangat mengurangi makanan terbuang 🌱

</div>
