# Tawasol | تواصل

An Android app for **Tawasol Charity Association** (Shuha village, Mansoura, Egypt — registered in 2021).
It lets people discover the charity's projects and donate easily from their phone.
The app is Arabic-first (RTL) and supports Dark Mode.

> 🚧 **Status:** Work in progress. Screens are being built with **static data**; the backend integration comes last.

---

## 📱 Screens

| Screen | Status | Description |
|---|---|---|
| Home | ✅ Done | Header (logo, greeting, location, notifications), a day banner with today's name, a random featured project card (progress, remaining amount, end date or a catchy tagline, amount chips and a donate button), a donation-categories grid (4×2), impact stats, and a registered-charity info card |
| Projects | ✅ Done | List of all the charity's projects; each card shows the project type and a funding progress bar when it has a goal |
| Project Details | ✅ Done | Project image with back & share buttons, donation amount selector, about section, donation breakdown, privacy & registration notes, and a bottom donate bar |
| Donation Sheet | ⏳ Next | Bottom sheet for choosing the amount, donation type and transfer method (first `ViewModel` + `StateFlow`) |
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
| Navigation | Navigation 3 (`NavKey` + `NavDisplay`) with a 3-tab Bottom Navigation |
| Serialization | kotlinx.serialization (for nav keys) |
| Font | IBM Plex (`res/font/ibmfont.ttf`) |
| Min SDK / Target SDK | 30 / 37 |

---

## 🗂️ Project Structure

```
com.nawa.tawasol
├── MainActivity.kt          # Entry point → TawasolTheme + AppNav
├── navigation/
│   ├── AppNavigation.kt     # Scaffold + NavigationBar + NavDisplay
│   └── DestinationsKeys.kt  # HomeKey, ProjectsKey, DonateKey, ProjectDetailKey(id)
├── screens/                 # Home, Projects, ProjectDetails (+ Route), Donate
├── components/              # Reusable composables (cards, header, chips, bars...)
├── data/                    # Project, ProjectType, Category + static data
└── ui/theme/                # Colors, Typography, Theme (light & dark)
```

- **screens:** each screen lives in its own file with Light and Dark previews.
- **components:** reusable UI pieces (e.g. `ProjectCard`, `AmountSelectorCard`, `DonateBottomBar`) shared across screens.
- **data:** static data for now (`ProjectsData.kt`, `Category.kt`); all texts live in `strings.xml` (Arabic in `values-ar`).
- **ProjectDetailsScreenRoute:** takes the `id` from the nav key, finds the project and holds the state (selected amount), while `ProjectDetailsScreen` is stateless and only renders.

---

## 🗺️ Roadmap

- [x] Project setup, theme and Arabic font
- [x] Bottom Navigation with Navigation 3
- [x] Projects screen
- [x] Project Details screen
- [x] Home screen
- [ ] Donate screen
- [ ] Remaining screens (5-tab Bottom Navigation)
- [ ] **Backend (Firebase):** Firestore for texts & numbers, Cloud Storage for images, Authentication + Security Rules for the admin — so the charity can add its own projects
- [ ] Publish on Google Play

### ⚠️ Known Issues
- When going back from Project Details to Projects, the main bottom bar shows for a moment before the details bar disappears. Will be fixed with the 5-tab task.

---

## ▶️ Getting Started

1. Clone the repo.
2. Open it in the latest **Android Studio**.
3. Wait for Gradle sync, then run on an emulator or device (Android 11+).

---

## 💳 Current donation methods
Vodafone Cash • WE Cash • InstaPay
