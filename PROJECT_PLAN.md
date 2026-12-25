# Plantpedia — Project Plan

## Tahap 1: Analisis dan rancangan (sekarang)

- [x] Periksa struktur project, package, Gradle, manifest, Activity, layout, dan resource.
- [x] Pastikan project Kotlin dengan XML Views; tidak menggunakan Jetpack Compose.
- [x] Catat dependency yang tersedia dan dependency yang belum tersedia.
- [x] Rancang struktur package dan layar.
- [x] Buat checklist persyaratan UAS.
- [ ] Tinjau dan setujui rencana sebelum masuk ke implementasi.

## Ringkasan kondisi project saat ini

- Root project: `Plantpedia`, satu modul aplikasi: `:app`.
- Namespace dan application ID: `com.plantpedia.app`.
- Bahasa: Kotlin; UI saat ini menggunakan XML Views.
- `MainActivity` dan `activity_main.xml` masih berupa layar awal Hello World.
- Manifest baru mendaftarkan `MainActivity` sebagai launcher.
- Dependency yang tersedia: AndroidX Activity KTX, AppCompat, ConstraintLayout, Core KTX, Material, JUnit, dan Espresso.
- AndroidX RecyclerView dan CardView belum dideklarasikan.
- Resource saat ini berisi ikon launcher dan tema dasar; aset tanaman lokal belum ada.
- Konfigurasi aplikasi yang ditemukan: minSdk 24, targetSdk 37, compileSdk 37, Java 11. Tahap implementasi perlu mempertahankan konfigurasi ini kecuali ada alasan kompatibilitas yang terverifikasi.

## Rancangan struktur project

Struktur berikut adalah target implementasi. Folder dan file fitur belum dibuat pada tahap ini.

```text
app/src/main/
├── AndroidManifest.xml
├── java/com/plantpedia/app/
│   ├── MainActivity.kt
│   ├── SplashActivity.kt
│   ├── DetailActivity.kt
│   ├── AboutActivity.kt
│   ├── data/
│   │   └── PlantDataSource.kt
│   ├── model/
│   │   └── Plant.kt
│   └── adapter/
│       └── PlantAdapter.kt
└── res/
    ├── drawable/                 # Ilustrasi/foto lokal tanaman dan bentuk UI
    ├── layout/
    │   ├── activity_splash.xml
    │   ├── activity_main.xml
    │   ├── activity_detail.xml
    │   ├── activity_about.xml
    │   └── item_plant.xml
    ├── values/
    │   ├── colors.xml
    │   ├── strings.xml
    │   └── themes.xml
    └── values-land/              # Layout alternatif hanya bila dibutuhkan
```

Resource foto tanaman akan disimpan lokal di `drawable` dengan nama resource yang konsisten. Layout utama akan menggunakan XML Views, RecyclerView, CardView, dan ScrollView sesuai kebutuhan. Perubahan struktur final dapat mengikuti konvensi yang telah ada setelah implementasi mulai dilakukan.

## Rancangan data dan navigasi

- `Plant` menjadi Kotlin data class dengan identitas, nama, kategori, ringkasan, deskripsi lengkap, karakteristik, manfaat, habitat/asal, panduan perawatan, dan referensi drawable.
- `PlantDataSource` menyediakan sekurangnya 12 entri: Monstera, Lidah Mertua, Sirih Gading, Kaktus, Sukulen, Lidah Buaya, Lavender, Mawar, Anggrek, Melati, Kemangi, dan Rosemary.
- `PlantAdapter` menampilkan gambar, nama, kategori, dan ringkasan pada setiap CardView serta meneruskan tanaman yang dipilih melalui callback.
- Main ke detail menggunakan explicit Intent. Detail menerima ID tanaman dan mencari data dari data source agar semua konten tetap konsisten.
- Tombol berbagi membentuk teks dari tanaman yang sedang dibuka dan membuka Android Sharesheet melalui `Intent.ACTION_SEND`.
- Main menyediakan akses About dengan view ber-ID `about_page`.
- Manifest akan mendaftarkan Splash, Main, Detail, dan About. Splash menjadi launcher dan meneruskan pengguna ke Main.
- About memakai data anggota placeholder yang mudah diganti, termasuk foto, nama, dan NIM.

## Tahapan pengembangan

1. **Persiapan dependency dan resource**
   - Verifikasi kompatibilitas versi RecyclerView dan CardView dengan konfigurasi Android Gradle Plugin, compileSdk, dan minSdk yang ada.
   - Tambahkan hanya dependency yang diperlukan melalui version catalog dan modul app, tanpa upgrade Gradle/AGP yang tidak terkait.
   - Siapkan tema, warna, teks, drawable botanical, dan aset lokal untuk 12 tanaman.
2. **Model dan data lokal**
   - Buat data class `Plant` dan data source 12 tanaman dengan informasi yang berbeda dan relevan.
3. **Home dan daftar tanaman**
   - Bangun layout home dan item card dalam XML.
   - Implementasikan adapter RecyclerView, listener item, dan navigasi ke detail.
4. **Detail dan berbagi**
   - Bangun halaman ScrollView yang menampilkan seluruh kolom data tanaman.
   - Implementasikan `action_share` dan Sharesheet.
5. **About dan Splash**
   - Buat About dengan profil placeholder.
   - Buat SplashActivity berdesain botanical dan atur transisi ke MainActivity.
   - Lengkapi manifest dan pastikan About dapat dibuka melalui `about_page`.
6. **Pemeriksaan hasil**
   - Tinjau konsistensi ID, resource lokal, alur Intent, keterbacaan portrait/landscape, dan ketentuan UAS.
   - Jalankan pemeriksaan build/sync serta pemeriksaan interaksi sesuai kebutuhan proyek setelah implementasi.

## Status implementasi

- Model, data lokal 12 tanaman, RecyclerView, Detail, About, Splash, Intent navigasi, dan Share sudah diimplementasikan.
- Dua belas ilustrasi tanaman berbentuk vector drawable tersedia offline di `app/src/main/res/drawable/`.
- Build terakhir: `gradlew.bat :app:assembleDebug` berhasil.
- Foto asli dua anggota kelompok masih menunggu data dari pengguna. Saat tersedia, simpan sebagai `member_1.jpg` dan `member_2.jpg` di `app/src/main/res/drawable/`, lalu ubah referensi placeholder pada `AboutActivity.kt`.

## Checklist ketentuan UAS

- [x] RecyclerView memuat 12 item tanaman berbeda.
- [x] Setiap card memakai CardView dan menampilkan judul, ilustrasi, kategori, serta ringkasan.
- [x] Setiap item memiliki click listener.
- [x] Detail menampilkan data sesuai tanaman terpilih, termasuk ilustrasi dan semua informasi yang diminta.
- [x] Detail menggunakan ScrollView.
- [ ] About sudah memiliki dua slot profil dan placeholder; foto anggota asli menunggu ditambahkan.
- [x] Akses About memiliki ID `about_page`.
- [x] Tombol share memiliki ID `action_share` dan membagikan informasi tanaman aktif.
- [x] Terdapat SplashActivity dengan kata “Splash” pada nama Activity.
- [x] Layout menggunakan ukuran fleksibel dan halaman panjang dapat digulir pada portrait maupun landscape.
- [x] Ilustrasi utama 12 tanaman tersedia lokal dan tidak memerlukan internet.
- [x] Tidak menggunakan Jetpack Compose.
- [x] Dependency RecyclerView dan CardView telah diperiksa dan dibatasi pada kebutuhan fitur.
