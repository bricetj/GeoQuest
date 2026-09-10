# GeoQuest

An Android location-based clue game. Players are presented with a series of clues and must physically navigate to each location; the app uses fine and/or coarse device location to verify proximity to the suspected clue site in real time.

[Code Files](https://github.com/bricetj/geoquest/blob/main/app/src/main/java/com/example/geoquest) · [Video Walkthrough](https://drive.google.com/file/d/1L1aXa5lDnD21guHO5hM3eKAQsxxNZQY_/view?usp=drive_link)

## Features

- Sequential, location-based clue delivery
- Real-time geospatial proximity checking (fine/coarse location)
- MVVM architecture for clean separation of UI, state, and location logic

## Tech Stack

| Layer | Technology |
|---|---|
| Language | Kotlin |
| UI Toolkit | Jetpack Compose |
| Architecture | MVVM (Model-View-ViewModel) |
| Build | Gradle (Kotlin DSL) |

## Getting Started

### Prerequisites

- Android Studio (recent stable release)
- Android SDK per `build.gradle.kts`
- A physical device or emulator with location services enabled

### Installation

```bash
git clone https://github.com/bricetj/geoquest.git
cd geoquest
```

Open the project in Android Studio, let Gradle sync, then run on a device/emulator with location permissions granted.

## Project Structure

```
geoquest/
├── app/                    # Main application module
├── gradle/                 # Gradle wrapper files
├── build.gradle.kts
├── settings.gradle.kts
└── README.md
```

## License

This project is for portfolio/demonstration purposes.

## Contact

Brice Jenkins — [github.com/bricetj](https://github.com/bricetj) — [linkedin.com/in/bricetj](https://linkedin.com/in/bricetj)
