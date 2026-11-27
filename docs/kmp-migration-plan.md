# CyberHub — Plan migracji do Kotlin Multiplatform (KMP)

> **Version:** 1.0 — 27.11.2026
> **Status:** proposed migration plan (planning deliverable). No source code is modified by this document.
> **Related:** [`../proludzka-platforma/architektura/tech-stack.md`](../proludzka-platforma/architektura/tech-stack.md) (KMP baseline), [`../proludzka-platforma/frontend/struktura.md`](../proludzka-platforma/frontend/struktura.md) (frontend structure & conflicts C1–C6).

---

## 1. Objective and scope

### 1.1 Objective

Migrate CyberHub from the current stack — Vue 3 + Vite frontend with an Express 5 RSS backend — to Kotlin Multiplatform targeting **Android, iOS, Web and Desktop**, while preserving current functionality.

### 1.2 Scope

**In scope:**

- Frontend migration: views, routing, state management, API/service layer, mock fallback, charts, date/number formatting, static content.
- Backend strategy: RSS aggregation endpoint(s).

**Out of scope:**

- New product features that are not present today.
- Authentication and persistence layers (today: none exist).

### 1.3 Non-goals

- No change of product behavior in this phase; the plan must map existing behavior, not invent new.

---

## 2. Current state (facts gathered from code)

### 2.1 Frontend — Vue 3 + Vite + Tailwind + Pinia + Vue Router + Chart.js

Facts from code:

- **Stack:** Vue 3.5 (Composition API, `<script setup>`), Vite 8, TypeScript, Tailwind CSS 4, Pinia 4, Vue Router 5, `lucide-vue-next`, Chart.js 4 + `vue-chartjs` 5, `express` 5, `rss-parser` 3. Package manager: pnpm. Engine: Node `^22.18.0 || >=24.12.0`.
- **API layer:** `src/services/articleService.ts` — `fetchArticles()` → `GET /api/articles`; `getArticlesWithFallback()` → falls back to `MOCK_ARTICLES`; `countByMonth()`; `growthPercent()`; `MOCK_YEAR_ARTICLES`; `getStatisticsArticles()`. `src/services/messageService.ts` — `MOCK_MESSAGES` + `Message`.
- **Types:** `src/types/article.ts` (`Article`: id, title, description, url, publishedAt, sourceId, sourceName, category, officialName?, platform?, cvss?), `src/types/category.ts` (`newsCategories` per section: polska / cyber).
- **Routing:** `/`, `/cve/:id`, `/wiadomosci`, `/manual`, `/polska`, `/cyber`, `/saved`, `/history`, `/sources`, `/settings`.
- **Views:** Dashboard (tabs `news`/`stats`, section toggle `polska`/`cyber`, category pills, search, `NewsCard`, `StatsPanel`); Cyber; Poland; Saved; History; Sources; Settings; Messages; Manual; Detail (`/cve/:id`).
- **State:** Pinia present, but the only store (`src/stores/counter.ts`) is unused boilerplate → no real client state today beyond local refs.
- **Charts:** Chart.js — bar chart (CVE submissions per month from January of current year, range 3/6/12 months, date bounds) + pie chart (platforms: Windows, Linux, Web, Language); summary cards (total, average monthly, peak month).
- **Formatting:** `Intl.DateTimeFormat('pl-PL', …)` for dates; number/date inputs for stats range.
- **Styling:** Tailwind CSS 4, dark theme (`#0b1120` / `#0b0e14` background, `#121722` card, `#171e2a` controls, red/blue/slate palette). Fonts: Inter, Space Grotesk.

### 2.2 Backend — Express 5 + rss-parser

- `server/index.ts`: Express app, `rss-parser`; feeds list with one entry (`the-hacker-news`, The Hacker News, Feedburner, category `cyber`); `GET /api/articles` aggregates all feeds, maps items to article shape, sorts by date; on per-feed error returns `[]`; fatal error → 500.
- Port 3001; Vite dev proxy `/api` → `http://localhost:3001`.

### 2.3 Existing Android baseline inside CyberHub (`app/` module)

- `:app` module, namespace `com.example.mycyberhub`, `minSdk 30`, compile/target SDK 37, Kotlin Compose plugin, Compose BOM, Material 3, Navigation Compose, Retrofit 2 + Gson converter, Lifecycle ViewModel Compose, Activity Compose.
- NVD integration: `NvdApi` (`GET cves/2.0` with `resultsPerPage`, `startIndex`, `keywordSearch`, `cveId`, `cweId`, `cvssV3Severity`; `getMonthlyCveCount` with `pubStartDate`, `pubEndDate`, `resultsPerPage`), `RetrofitClient` (baseUrl `https://services.nvd.nist.gov/rest/json/`), `CveRepository`, `MonthlyStats`, `CveViewModel` (StateFlow).
- Screens: `DashboardScreen`, `IntroScreen`, `NewsScreen`, `CVEListScreen`, `VulnScreen`; components `BottomNav`, `MainTopBar`, `VulnList`; `AppNavigation` (start `dashboard`; tabs `dashboard`, `vulns`, `news`, `intro`).

### 2.4 Current status

- Early-stage prototype. Dashboard shows placeholder; single RSS feed; no auth, no persistence. MVP to be implemented per owner spec (`docs/architecture.md`).

---

## 3. Target architecture (KMP)

### 3.1 Proposed module layout

```
cyberhub/
├── settings.gradle.kts        (rootProject.name = "MyCyberHub"; include(":app"))
├── build.gradle.kts
├── app/
│   ├── androidApp/             (Jetpack Compose + Material 3 + Navigation Compose)
│   ├── iosApp/                 (SwiftUI host via KMP framework)
│   ├── desktopApp/             (Compose Desktop, JVM)
│   └── webApp/                 (Compose Multiplatform web (HTML) OR React)
└── shared/
    └── src/commonMain/kotlin/.../    (api, domain, data, navigation, designsystem, mvi, observability)
```

### 3.2 Shared module boundaries

- **`api/`** — Ktor Client with platform engines (OkHttp on Android, Darwin on iOS, OkHttp/CIO on desktop JVM, fetch on web); DTOs (`Article`, `Cve*`); endpoints (`ArticlesApi`, `CvesApi`).
- **`domain/`** — use cases (get articles, get article by id, get messages, get statistics, refresh).
- **`data/`** — repository implementations; remote RSS/NVD + local cache + mock fallback.
- **`navigation/`** — route contracts and navigation state shared across hosts.
- **`designsystem/`** — design tokens, typography, styles (from current Tailwind/Compose theme).
- **`mvi/`** — state contracts (Orbit MVI, following the proludzka-platforma baseline).
- **`observability/`** — MVP metrics events (counts, stats), no adtech.

### 3.3 Platform hosts

- **Android** → existing Compose app (baseline already present in `app/`).
- **iOS** → SwiftUI via KMP framework.
- **Desktop** → Compose Desktop (JVM).
- **Web** → Compose Multiplatform (web: HTML) or React, sharing logic from KMP.

### 3.4 Backend strategy

- Keep Express RSS aggregator for the migration (minimal change, no product need to churn), or port to Ktor for consistency with the proludzka-platforma backend baseline.
- The RSS aggregation can stay behind the same API shape (`GET /api/articles`) so the shared `api` layer does not need to change between web and mobile.

---

## 4. Feature → screen mapping

| Current Vue feature / route | KMP target |
| --- | --- |
| Dashboard `/` — tabs news/stats, sections, categories, search, KPI cards, NewsCard list, StatsPanel | Dashboard screen in shared module; hosts per platform |
| Cyber `/cyber`, Poland `/polska` | Section/news screens (shared) |
| Detail `/cve/:id` | Vulnerability screen + CVE list/detail (shared, aligned with existing `VulnScreen`/`CVEListScreen`) |
| Messages `/wiadomosci` | Messages screen (shared) |
| Manual `/manual` | Static info screen (shared, content-only) |
| Saved `/saved`, History `/history`, Sources `/sources`, Settings `/settings` | Settings/library/info screens (shared) |
| Stats charts (bar + pie) | Charts in shared module (Compose Multiplatform charts / Accompanist or custom Canvas; web: keep chart capability via web-compatible approach) |

---

## 5. Phase-by-phase migration plan

### Phase 0 — Foundations (decision + scaffolding)

- Decide: web UI approach (Compose Multiplatform web/HTML vs React with shared logic); chart approach; state approach (Orbit MVI vs plain StateFlow — baseline suggests Orbit MVI from proludzka); backend approach (keep Express vs port to Ktor).
- Scaffold `shared` module with api/domain/data/navigation/designsystem/mvi layers.
- Carry over design tokens and typography.

### Phase 1 — Shared module + Android

- Move/align business logic into `shared`.
- Android host consumes shared module (reuse existing `app/` Compose screens where applicable, or refactor into shared + thin host).
- Wire NVD + RSS through shared `api`.

### Phase 2 — Web and Desktop

- Web host (Compose Multiplatform web or React) + Desktop host (Compose Desktop).
- Chart and formatting adaptation.

### Phase 3 — iOS

- SwiftUI host via KMP framework; navigation, state, design tokens.

### Phase 4 — Backend alignment (optional but recommended)

- Keep Express now; if backend unification is desired, port RSS aggregation to Ktor with the same endpoint contract.

### Phase 5 — Verification and cleanup

- Migrate/extend tests: unit tests in shared, platform tests per host; mock fallback parity; chart tests; formatting tests.

---

## 6. Risks and decisions

| Risk / decision | Notes |
| --- | --- |
| Compose Multiplatform web accessibility (WCAG 2.2 AA) vs Canvas | Follow proludzka-platforma resolution: prefer HTML-based web UI; audit before F1. |
| Chart.js on web vs native charts | Decide per platform; shared chart abstraction may be needed. |
| State management | Orbit MVI in shared (baseline) vs current lightweight ViewModel/StateFlow approach in CyberHub Android. |
| Backend (Express RSS vs Ktor) | Low functional risk either way; strategic consistency argues for Ktor later. |
| Date/number formatting (`pl-PL`) across platforms | Kotlin `Locale`/`DateFormat` equivalents. |
| Mock fallback behavior parity | Must be preserved across platforms. |

---

## 7. Rough scope estimate

- Shared module: significant new code (api, domain, data, navigation, design system, MVI).
- Hosts: Android already partially present (reuse); iOS, Web, Desktop greenfield.
- Backend: minimal (likely keep Express).

---

## 8. Definition of done

- All current views behave equivalently on Android, iOS, Web, Desktop.
- `/api/articles` contract preserved (or replaced coherently).
- Tests and mock fallbacks pass on all hosts.

---

## 9. Related documents

- [`../proludzka-platforma/architektura/tech-stack.md`](../proludzka-platforma/architektura/tech-stack.md)
- [`../proludzka-platforma/architektura/architektura.md`](../proludzka-platforma/architektura/architektura.md)
- [`../proludzka-platforma/frontend/struktura.md`](../proludzka-platforma/frontend/struktura.md)
- [`architecture.md`](./architecture.md)

---

**Report:** migration plan written to `/home/ebay05/projects/cyberhub/docs/kmp-migration-plan.md`; no source code modified.
