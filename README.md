**Nama** : An Nisa Putri Cendana
**NIM**  : 230104040120
**Kelas**: TI23A

# Praktikum MP #6 – Menggunakan Database Lokal (SQLite – Room ORM)

## 📱 Deskripsi Proyek

Proyek **Praktikum Mobile Programming Week 6** ini berfokus pada penerapan **database lokal (SQLite)** menggunakan **Room ORM** pada aplikasi Android berbasis **Kotlin + Jetpack Compose**. Aplikasi bernama **Minda** berfungsi sebagai jurnal harian (diary) yang bekerja **offline**, menerapkan arsitektur modern (Repository, ViewModel, Navigation Compose), serta onboarding berbasis **DataStore Preferences**.

---

## 🎯 Tujuan Praktikum

* Mengimplementasikan penyimpanan data lokal offline dengan **Room (SQLite)**.
* Menerapkan operasi **CRUD** (Create, Read, Update, Delete) pada database.
* Menghubungkan UI Compose dengan database melalui **Repository**.
* Menggunakan **Navigation Compose** untuk alur Home → Detail → Edit.
* Menyimpan preferensi user (nama & status onboarding) menggunakan **DataStore**.
* Membangun alur **onboarding multi-step** dengan start screen dinamis.
* Menerapkan prinsip **privacy-by-design** (data hanya tersimpan di device).

---

## 🧩 Fitur Aplikasi

### 1. Onboarding (First Launch)

* Welcome screen
* Input nama user
* Konfirmasi personalisasi
* Onboarding hanya muncul **sekali** (DataStore)

### 2. Home (Diary List)

* Menampilkan seluruh catatan diary dari Room
* Menyapa user: **“Hi, <nama>”**
* Floating Action Button (FAB) untuk tambah catatan baru

### 3. Diary Detail

* Menampilkan detail catatan:

    * Judul
    * Isi
    * Mood
    * Timestamp
* AppBar Actions:

    * Back
    * Edit
    * Delete (dengan dialog konfirmasi)

### 4. Edit & New Entry

* Edit judul dan isi catatan
* Simpan perubahan ke database
* CRUD lengkap berjalan offline

### 5. Skeleton Screen (Placeholder)

* Calendar
* Insights
* Settings

---

## 🛠️ Teknologi yang Digunakan

* **Kotlin**
* **Android Studio Narwhal (2025.1.1)**
* **Jetpack Compose**
* **Material 3**
* **Room ORM (SQLite)**
* **Navigation Compose**
* **ViewModel & Lifecycle**
* **DataStore Preferences**
* **Coroutines**

---

## ⚙️ Konfigurasi Project

* **Min SDK** : 24
* **Target SDK** : 34
* **Compile SDK** : 34
* **JDK** : 17
* **Database** : minda.db (Room)
* **Build Tools** : Kotlin + KAPT (Room Compiler)

---

## 📁 Struktur Project (Ringkas)

```
app/
 ├── data/
 │   ├── DiaryEntry.kt        # Entity
 │   ├── DiaryDao.kt          # DAO CRUD
 │   ├── DiaryRepository.kt   # Repository
 │   ├── MindaDatabase.kt     # RoomDatabase
 │   └── UserPrefsRepository.kt
 ├── ui/
 │   ├── HomeScreen.kt
 │   ├── NoteDetailScreen.kt
 │   ├── EditEntryScreen.kt
 │   ├── NewEntryScreen.kt
 │   └── OnboardingScreens.kt
 ├── util/DateFormatter.kt
 └── MainActivity.kt
```

---

## ▶️ Cara Menjalankan Aplikasi

1. Buka project di **Android Studio**.
2. Pastikan **JDK 17** dan **Gradle sync** berhasil.
3. (Windows) Pastikan folder `C:\temp\sqlite` tersedia.
4. Jalankan aplikasi di emulator atau device fisik.

---

## ✅ Checklist Hasil Akhir

* [x] Room Database berjalan offline
* [x] CRUD lengkap (Create, Read, Update, Delete)
* [x] Navigasi antar screen berfungsi
* [x] Onboarding muncul satu kali
* [x] Data user tersimpan dengan DataStore
* [x] UI Compose responsif & modern

---

## 👤 Informasi Akademik

* **Mata Kuliah** : Mobile Programming
* **Modul** : Praktikum #6 – Menggunakan Database Lokal
* **Dosen Pengampu** : Muhayat, M.IT

---

✨ *Minda — Your mind, in one place.*
