# Tawasol | تواصل

An Android app for **Tawasol Charity Association** (Shuha village, Mansoura, Egypt — registered in 2021).
It lets people discover the charity's projects and donate easily from their phone.
The app is Arabic-first (RTL) and supports Dark Mode.

> 🚧 **Status:** Work in progress. Screens are being built with **static data**; the backend integration comes last.

---

## 📱 Screens

| Screen | Status | Description |
|---|---|---|
| Home | ✅ Done | Header with a notifications button, a day banner (shows today's name in Arabic + donate button), a random featured project card with quick amounts, category grid, impact stats and charity info |
| Projects | ✅ Done | List of all the charity's projects; each card shows the project type and a funding progress bar when it has a goal |
| Project Details | ✅ Done | Project image with back & share buttons, donation amount selector, about section, donation breakdown, privacy & registration notes, and a bottom donate bar |
| Donation sheet | ✅ Done | Bottom sheet opened from Home and Project Details: monthly / one-time toggle, amount grid with a custom amount, anonymous switch, payment methods (Vodafone Cash, WE Cash, InstaPay), transfer number and a send-receipt section |
| My Donations | ✅ Done | Summary card (total, projects, donations), active monthly sponsorship, filter chips (All / Receipts / Project updates) and donation cards with confirmed / pending status. Buttons (receipt PDF, donate again, stop) are placeholders |
| Donate | ⏳ Not started | Placeholder for now |

### Project types
- **Monthly:** e.g. orphan sponsorship, food bag, patient card.
- **Seasonal:** e.g. winter blankets — has a goal and an end date.
- **Funding Goal:** e.g. the charity hospital — has a target amount and a progress bar.

---

## 🛠️ Tech Stack

| | |
|---|---|
| Language | Kotlin |
| UI | Jetpack Compose + Material 3 |
| Navigation | Navigation 3 (`NavKey` + `NavDisplay`) with a Bottom Navigation (the 5-tab layout comes later) |
| State | `ViewModel` + `StateFlow` (`collectAsStateWithLifecycle`), Kotlin Coroutines & `Flow` |
| Dependency Injection | Hilt (with KSP) + `hilt-lifecycle-viewmodel-compose` for `hiltViewModel()` |
| Serialization | kotlinx.serialization (for nav keys) |
| Font | IBM Plex (`res/font/ibmfont.ttf`) |
| Min SDK / Target SDK | 30 / 37 |

---

## 🗂️ Project Structure

```
com.nawa.tawasol
├── TawasolApp.kt            # @HiltAndroidApp Application class
├── MainActivity.kt          # @AndroidEntryPoint entry point → TawasolTheme + AppNav
├── di/                      # RepositoryModule (@Binds: repository interface → implementation)
├── navigation/
│   ├── AppNavigation.kt     # Scaffold + NavigationBar + NavDisplay
│   └── DestinationsKeys.kt  # HomeKey, ProjectsKey, DonateKey, MyDonationsKey, ProjectDetailKey(id)
├── screens/                 # Home, Projects, ProjectDetails, MyDonations (Route + Screen), Donate
├── components/              # Reusable composables (cards, header, chips, donation sheet...)
├── data/                    # Project, Donation, MonthlySponsorship, PaymentMethod + static data
├── repository/              # Projects/Donations repositories (interfaces) + their Fake implementations
└── ui/                      # @HiltViewModel ViewModels (Donation, MyDonations, Projects) + UI states, theme (light & dark)
```

- **screens:** each screen lives in its own file with Light and Dark previews.
- **components:** reusable UI pieces (e.g. `ProjectCard`, `AmountSelectorCard`, `DonateBottomBar`) shared across screens.
- **data:** static data for now (`ProjectsData.kt`, `Category.kt`); all texts live in `strings.xml` (Arabic in `values-ar`).
- **ProjectDetailsScreenRoute:** takes the `id` from the nav key, finds the project and holds the state (selected amount), while `ProjectDetailsScreen` is stateless and only renders.
- **Route / Screen split:** `MyDonationsRoute` reads the `ViewModel`, while `MyDonationsScreen` is stateless and previewable.
- **Repository pattern:** the `ViewModel` depends on the `DonationsRepository` / `ProjectsRepository` interfaces, so the fake data source can later be replaced by Room or Firebase without touching the UI.
- **Dependency injection (Hilt):** `RepositoryModule` binds each repository interface to its implementation, and ViewModels receive them through their constructor (`@HiltViewModel` + `@Inject`). Swapping the data source later means changing one line in the module.
- **`ProjectsViewModel`** needs the category id from the navigation key, so it uses assisted injection (`@AssistedInject` + `@AssistedFactory`) and is created with `hiltViewModel(creationCallback = ...)` inside the Navigation 3 entry.
- **Derived values** (total amount, projects count, filtered list) are computed from the donations list instead of being stored in the UI state.

---

## 🗺️ Roadmap

- [x] Project setup, theme and Arabic font
- [x] Bottom Navigation with Navigation 3
- [x] Projects screen
- [x] Project Details screen
- [x] Home screen
- [x] Donation sheet (with `ViewModel`)
- [x] My Donations screen (with `Flow` + Repository)
- [x] Dependency injection (Hilt)
- [ ] Local database (Room) and notifications
- [ ] Donate screen
- [ ] Remaining screens (5-tab Bottom Navigation)
- [ ] **Backend (Firebase):** Firestore for texts & numbers, Cloud Storage for images, Authentication + Security Rules for the admin — so the charity can add its own projects
- [ ] Publish on Google Play

### ⚠️ Known Issues
- When going back from Project Details to Projects, the main bottom bar shows for a moment before the details bar disappears. Will be fixed with the 5-tab task.
- The donation sheet `ViewModel` is shared across screens, so a typed custom amount stays when the sheet is opened from another screen. Will be fixed with the 5-tab task.
- My Donations is reachable through a temporary tab with a placeholder icon until the 5-tab layout is done.
- Project images are static drawables for now and will come from Firebase Storage.

---

## ▶️ Getting Started

1. Clone the repo.
2. Open it in the latest **Android Studio**.
3. Wait for Gradle sync, then run on an emulator or device (Android 11+).

---

## 💳 Current donation methods
Vodafone Cash • WE Cash • InstaPay
