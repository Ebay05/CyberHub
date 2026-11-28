# CyberHub — Architecture & Technical Decisions

## Architecture

- Single-module Android app (app module).
- MVVM: ViewModel (CveViewModel) + StateFlow → Compose UI.
- Repository pattern: CveRepository, MonthlyStats.
- Navigation: Navigation Compose with NavHost.
- Data: Retrofit (NVD API) + MockData fallback.

## Key Decisions

1. **Jetpack Compose + Material3** for UI (modern, declarative).
2. **Retrofit + Gson** for NVD API (simple, well-supported).
3. **Mock data fallback** when API unavailable (rate limits, offline).
4. **Static data** for vulnerabilities categories and manual (no backend needed).
5. **No Docker** — native Android app, built via Gradle.

## Navigation

- BottomNav: Dashboard, Podatności, Aktualności, Instrukcja.
- Sub-screens (Detail, CVEList, ManualDetail, ManualList) hide bottom nav and logo.
- Back arrow in top bar on sub-screens.

## Data Flow

- CveViewModel.loadCves() → Retrofit NVD API → CveItem list (StateFlow).
- On error or empty → MockData.mockCves().
- Pagination: 20 per page, append on scroll.

## Screens

- DashboardScreen: monthly count + KPI + tabs (Zgłoszenia/Statystyki) + CVE list (sorted newest first, clickable → Detail).
- VulnerabilitiesScreen: categories (MITRE, OWASP, etc.) → CVE list → Detail.
- News/Aktualności: news list with site badges, detail on click.
- ManualScreen: categories → sub-screens (usage, tools, glossary).
- DetailScreen: CVE details with Polish explanation.

## Known Limitations

- RSS not parsed on Android (mock news data).
- No date picker in stats (range selector only).
- Some vulnerability categories show "Planowane" (planned) status.
EOF
echo done