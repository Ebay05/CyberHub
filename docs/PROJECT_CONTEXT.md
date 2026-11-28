# CyberHub — Project Context

## Overview

CyberHub is an Android cybersecurity intelligence app (Jetpack Compose, Material3). It aggregates CVEs from NVD API, displays news from Polish cybersecurity sources, and provides a manual/glossary of tools and concepts.

## Stack

- Kotlin, Jetpack Compose, Material3
- Retrofit + Gson (NVD API)
- ViewModel + StateFlow
- Navigation Compose
- Android SDK 37, minSdk 30, targetSdk 37
- Gradle 9.6.0, JDK 25

## Modules

- `app/src/main/java/com/example/mycyberhub/` — main app
  - `screens/` — Dashboard, News, Vuln, CVEList, Detail, Messages, Manual, Vulnerabilities
  - `components/` — BottomNav, MainTopBar, VulnList
  - `data/` — Cve, MockData, repository
  - `network/` — RetrofitClient, NvdApi
  - `viewmodel/` — CveViewModel
  - `navigation/` — AppNavigation
  - `ui/theme/` — Color, Theme, Type

## Key Files

- `data/Cve.kt` — CVE model (id, published, descriptions, officialName, cvss)
- `data/MockData.kt` — mock CVEs, messages, official names
- `data/repository/CveRepository.kt` — monthly count, growth %
- `data/repository/MonthlyStats.kt` — monthly stats
- `network/NvdApi.kt` — NVD API interface
- `viewmodel/CveViewModel.kt` — state management, pagination

## Conventions

- Dark theme, terminal aesthetic
- Polish UI text
- BottomNav: 4 tabs (Dashboard, Podatności, Aktualności, Instrukcja)
- Main screens show "CyberHub" logo (Cyber white, Hub cyan) in top bar
- Sub-screens hide bottom nav and logo

## Build

- `./gradlew :app:assembleDebug` — debug APK
- `./gradlew :app:assembleRelease` — release (requires signing)
- APK output: `app/build/outputs/apk/debug/app-debug.apk`

## Deploy

- No Docker needed; native Android app.
- Install via adb or manual transfer.

## Notes

- NVD API may rate-limit; fallback to mock data.
- RSS not parsed on Android (mock news data used).
EOF
echo done