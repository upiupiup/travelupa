# Travelupa (Individual Project PAPB)

Travelupa adalah aplikasi Android berbasis Jetpack Compose yang dirancang untuk membantu pengguna menyimpan, mengelola, dan merekomendasikan tempat wisata secara sederhana. Aplikasi ini mengintegrasikan penyimpanan data berbasis cloud menggunakan Firebase serta penyimpanan lokal menggunakan Room Database untuk mendukung penggunaan secara offline.

## Deskripsi Proyek

Travelupa dikembangkan sebagai proyek pembelajaran pengembangan aplikasi Android. Aplikasi ini memungkinkan pengguna untuk:
- Melakukan autentikasi pengguna
- Menambahkan data tempat wisata beserta gambar
- Mengelola gambar secara lokal
- Menampilkan daftar tempat wisata
- Menggunakan kamera atau galeri untuk memilih gambar

Aplikasi dirancang dengan pendekatan modern Android Development menggunakan arsitektur yang modular dan mudah dikembangkan.

## Fitur Utama

- Autentikasi pengguna menggunakan Firebase Authentication
- Halaman Greeting dan Login sebagai alur awal aplikasi
- Penambahan tempat wisata dengan nama, deskripsi, dan gambar
- Pemilihan gambar melalui galeri atau kamera
- Penyimpanan data tempat wisata ke Firebase Firestore
- Penyimpanan gambar secara lokal menggunakan Room Database
- GalleryScreen untuk menampilkan dan mengelola koleksi gambar lokal
- Dukungan offline untuk data gambar
- UI berbasis Jetpack Compose

## Struktur Proyek
```
app/
├── ui/
│ ├── GreetingScreen.kt
│ ├── LoginScreen.kt
│ ├── RekomendasiTempatScreen.kt
│ ├── TambahTempatWisataDialog.kt
│ ├── GalleryScreen.kt
│ └── ImageDetailDialog.kt
│
├── data/
│ ├── local/
│ │ ├── entity/
│ │ │ └── ImageEntity.kt
│ │ ├── dao/
│ │ │ └── ImageDao.kt
│ │ └── AppDatabase.kt
│
├── model/
│ └── TempatWisata.kt
│
└── MainActivity.kt
```

## Kontributor

- Aufii Fathin Nabila (235150200111002) - Teknik Informatika
  Fakultas Ilmu Komputer
