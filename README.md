# QuestFirebase0253 (Data Firebase)

An Android application built with **Jetpack Compose**, **Material 3**, **MVVM**, and **Cloud Firestore** for managing student (*Siswa*) records with full CRUD (Create, Read, Update, Delete) operations.

## Screenshots

| Home Screen (Initial) | Tambah Siswa (Entry Form) | Home Screen (Data Loaded) |
| :---: | :---: | :---: |
| <img src="screenshots/01_home_empty.png" width="250" alt="Home Screen Initial" /> | <img src="screenshots/02_tambah_siswa.png" width="250" alt="Tambah Siswa Form" /> | <img src="screenshots/03_home_list.png" width="250" alt="Home Screen with Siswa Data" /> |

## Features

- **Read Students (`HalamanHome` / `HomeViewModel`)**: Fetches and displays student records from the Cloud Firestore `siswa` collection with `Loading`, `Success` (including empty-list prompt), and `Error` with retry states.
- **Create Student (`HalamanEntry` / `EntryViewModel`)**: Adds new student entries (`nama`, `alamat`, `telpon`) with real-time required-field validation before saving to Firestore.
- **Student Details & Delete (`HalamanDetail` / `DetailViewModel`)**: Loads an individual student record via `SavedStateHandle` (`idSiswa` passed as `NavType.StringType`), renders `Loading`/`Error`/detail card states, and deletes records via a confirmation `AlertDialog`.
- **Edit Student (`HalamanEdit` / `EditViewModel`)**: Pre-fills the student form from Firestore using `SavedStateHandle`, validates edits in real time inside a vertically scrollable screen, and updates the matching Firestore document.
- **Navigation (`PetaNavigasi`)**: Compose Navigation graph (`HostNavigasi`) wiring `DestinasiHome`, `DestinasiEntry`, `DestinasiDetail/{idSiswa}`, and `DestinasiEdit/{idSiswa}`.
- **Repository Layer (`FirebaseRepositorySiswa`)**: Complete Firestore implementation for `getDataSiswa`, `postDataSiswa`, `getSatuSiswa`, `editSatuSiswa`, and `hapusSatuSiswa`.

## Navigation Flow

```text
DestinasiHome ("home")
 ├── FAB (+) ──────────────────▶ DestinasiEntry ("item_entry")
 └── Tap ItemSiswa (idSiswa) ──▶ DestinasiDetail ("detail_siswa/{idSiswa}")
                                  ├── Delete (Confirm Dialog) ──▶ DestinasiHome
                                  └── FAB (Edit) ───────────────▶ DestinasiEdit ("item_edit/{idSiswa}")
```

## Tech Stack

- **Language:** Kotlin (`2.5.0`)
- **UI:** Jetpack Compose & Material 3 (Compose BOM `2026.02.01`, Material Icons Extended, Compose Previews)
- **Architecture:** MVVM with Manual Dependency Injection (`ContainerApp` / `DefaultContainerApp` / `AplikasiDataSiswa` / `PenyediaViewModel`)
- **Navigation:** `androidx.navigation:navigation-compose` (`2.10.2`)
- **Backend:** Firebase Cloud Firestore & Firebase Analytics (Firebase BOM `35.3.0`)
- **Async:** Kotlin Coroutines & `kotlinx-coroutines-play-services` (`1.11.0`)
- **Testing:** JUnit 4 (`4.13.2`) & `kotlinx-coroutines-test` (`1.11.0`)

## Project Structure

```text
app/src/
├── main/java/com/example/questfirebase0253/
│   ├── MainActivity.kt
│   ├── modeldata/
│   │   └── Siswa.kt
│   ├── repositori/
│   │   ├── ContainerApp.kt
│   │   └── RepositorySiswa.kt
│   ├── ui/theme/
│   │   ├── Color.kt
│   │   ├── Theme.kt
│   │   └── Type.kt
│   ├── view/
│   │   ├── HalamanDetail.kt
│   │   ├── HalamanEdit.kt
│   │   ├── HalamanEntry.kt
│   │   ├── HalamanHome.kt
│   │   ├── SiswaTopAppBar.kt
│   │   ├── controllNavigasi/
│   │   │   └── PetaNavigasi.kt
│   │   └── route/
│   │       ├── DestinasiDetail.kt
│   │       ├── DestinasiEdit.kt
│   │       ├── DestinasiEntry.kt
│   │       ├── DestinasiHome.kt
│   │       └── DestinasiNavigasi.kt
│   └── viewmodel/
│       ├── DetailViewModel.kt
│       ├── EditViewModel.kt
│       ├── EntryViewModel.kt
│       ├── HomeViewModel.kt
│       └── PenyediaViewModel.kt
└── test/java/com/example/questfirebase0253/
    ├── DetailViewModelTest.kt
    ├── EditViewModelTest.kt
    ├── EntryViewModelTest.kt
    ├── HomeViewModelTest.kt
    ├── NavigationRoutesTest.kt
    ├── SiswaModelTest.kt
    ├── fake/
    │   └── FakeRepositorySiswa.kt
    └── rules/
        └── MainDispatcherRule.kt
```

## Setup & Running

1. Clone this repository:
   ```bash
   git clone https://github.com/sazconf/QuestFirebase_0253.git
   ```
2. Open the project in **Android Studio**.
3. Ensure `app/google-services.json` is configured for your Firebase project with **Cloud Firestore** enabled.
4. Sync Gradle and run the `app` configuration on an Android emulator or physical device (minSdk 24).

## Running Tests

Execute the local JVM unit tests covering model mappers, navigation routes, and all four ViewModels (`HomeViewModel`, `EntryViewModel`, `DetailViewModel`, `EditViewModel`):

```bash
./gradlew :app:testDebugUnitTest
```
