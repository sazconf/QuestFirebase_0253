# QuestFirebase0253 (Data Firebase)

An Android application built with **Jetpack Compose**, **Material 3**, **MVVM**, and **Cloud Firestore** for managing student (*Siswa*) records with full CRUD operations.

## Screenshots

| Home Screen (Initial) | Tambah Siswa (Entry Form) | Home Screen (Data Loaded) |
| :---: | :---: | :---: |
| <img src="screenshots/01_home_empty.png" width="250" alt="Home Screen Initial" /> | <img src="screenshots/02_tambah_siswa.png" width="250" alt="Tambah Siswa Form" /> | <img src="screenshots/03_home_list.png" width="250" alt="Home Screen with Siswa Data" /> |

## Features

- **Read Students (`HalamanHome`)**: Fetches and displays student records from Cloud Firestore (`siswa` collection) with loading and error/retry states.
- **Create Student (`HalamanEntry`)**: Add new student entries (`nama`, `alamat`, `telpon`) with real-time required-field validation.
- **Student Details & Delete (`HalamanDetail`)**: View full student details and delete records with a confirmation dialog.
- **Edit Student (`HalamanEdit`)**: Update existing student records in Firestore.
- **Navigation (`PetaNavigasi`)**: Type-safe Compose Navigation across `DestinasiHome`, `DestinasiEntry`, `DestinasiDetail`, and `DestinasiEdit`.

## Tech Stack

- **Language:** Kotlin (`2.5.0`)
- **UI:** Jetpack Compose & Material 3 (Compose BOM `2026.02.01`, Material Icons Extended)
- **Architecture:** MVVM with Manual Dependency Injection (`ContainerApp` / `AplikasiDataSiswa` / `PenyediaViewModel`)
- **Navigation:** `androidx.navigation:navigation-compose` (`2.10.2`)
- **Backend:** Firebase Cloud Firestore & Firebase Analytics (Firebase BOM `35.3.0`)
- **Async:** Kotlin Coroutines & `kotlinx-coroutines-play-services` (`1.11.0`)

## Project Structure

```text
app/src/main/java/com/example/questfirebase0253/
├── MainActivity.kt
├── modeldata/
│   └── Siswa.kt
├── repositori/
│   ├── ContainerApp.kt
│   └── RepositorySiswa.kt
├── ui/theme/
│   ├── Color.kt
│   ├── Theme.kt
│   └── Type.kt
├── view/
│   ├── HalamanDetail.kt
│   ├── HalamanEdit.kt
│   ├── HalamanEntry.kt
│   ├── HalamanHome.kt
│   ├── SiswaTopAppBar.kt
│   ├── controllNavigasi/
│   │   └── PetaNavigasi.kt
│   └── route/
│       ├── DestinasiDetail.kt
│       ├── DestinasiEdit.kt
│       ├── DestinasiEntry.kt
│       ├── DestinasiHome.kt
│       └── DestinasiNavigasi.kt
└── viewmodel/
    ├── DetailViewModel.kt
    ├── EditViewModel.kt
    ├── EntryViewModel.kt
    ├── HomeViewModel.kt
    └── PenyediaViewModel.kt
```

## Setup & Running

1. Clone this repository:
   ```bash
   git clone https://github.com/sazconf/QuestFirebase_0253.git
   ```
2. Open the project in **Android Studio**.
3. Ensure `app/google-services.json` is configured for your Firebase project with **Cloud Firestore** enabled.
4. Sync Gradle and run the `app` configuration on an Android emulator or physical device (minSdk 24).
