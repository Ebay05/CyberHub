# Frontend Developer Agent — Context (CyberHub Android)

## Role

Implemented the full CyberHub Android MVP (Jetpack Compose, Material3, Kotlin) based on user specs and docs/kolejne-kroki-cyberhub.md.

## Key Decisions

1. **MVVM + StateFlow** — CveViewModel holds CVE list, loading, error states; screens collect via collectAsStateWithLifecycle.
2. **Mock fallback** — MockData.mockCves() used when NVD API fails or returns empty; ensures app works offline.
3. **Pagination** — 20 records per page, append on scroll (snapshotFlow on LazyListState).
4. **Navigation** — Navigation Compose with NavHost; BottomNav visible only on 4 main screens (Dashboard, Podatności, Aktualności, Instrukcja). Sub-screens hide nav and logo.
5. **Material3 theme** — dark theme, terminal aesthetic, cyan accent (#00BFFF-ish) for "Hub" in logo.
6. **Text logo** — CyberHubLogo composable using AnnotatedString with SpanStyle (Cyber=white, Hub=cyan).

## Main Files Modified/Created

- `screens/dashboard/DashboardScreen.kt` — monthly count card + KPI badge (top right, growth/decline icon), 2 tabs (Zgłoszenia/Statystyki), CVE list (sorted newest first, 20/page, clickable → Detail), scroll full-height animation.
- `screens/vuln/VulnScreen.kt`, `CVEListScreen.kt` — category list → CVE list → Detail.
- `screens/news/NewsScreen.kt` / `MessagesScreen.kt` — news list with site badges (first "Wszystkie"), detail on click, no read/unread status.
- `screens/manual/ManualScreen.kt`, `ManualListScreen.kt`, `ManualDetailScreen.kt` — categories only → sub-screens (usage, tools, glossary).
- `screens/vuln/DetailScreen.kt` (or DetailView) — CVE details with Polish explanation, official name, CVSS, link.
- `components/MainTopBar.kt` — CyberHubLogo composable.
- `components/BottomNav.kt` — 4-tab navigation.
- `navigation/AppNavigation.kt` — NavHost with conditional top bar / bottom nav.
- `data/MockData.kt` — mock CVEs, messages, official names, vulnerability groups.
- `data/Cve.kt` — Cve model with officialName, cvss.
- `data/repository/CveRepository.kt` — monthly count, growth %.
- `viewmodel/CveViewModel.kt` — state management, pagination, fallback.
- `network/NvdApi.kt` — NVD API interface.

## Known Limitations / TODO

- RSS not parsed on Android (mock news data).
- No date picker in statistics (range selector only).
- Some vulnerability categories show "Planowane" status.
- NVD API may rate-limit → fallback to mock.
- No unit tests for all screens (only 5 test files).

## Patterns

- Compose + Material3, dark theme.
- Polish UI text throughout.
- AnnotatedString for colored text (CyberHub logo).
- AnimatedVisibility for show/hide with fade + shrink.
- LazyColumn with snapshotFlow for pagination.
EOF
echo done