# CyberHub — Architecture & Analysis

## Overview

CyberHub is a personal cybersecurity intelligence center (Vue 3 + Vite). It aggregates cybersecurity news (Poland & Cyber sections), with views for Dashboard, Saved, History, Sources, Settings. Backend: Express 5 RSS aggregator (port 3001) fetching The Hacker News. Frontend: Vue 3 Composition API, Tailwind CSS 4, Pinia, Vue Router 5, Lucide icons.

## Tech Stack

- **Frontend:** Vue 3 (Composition API, `<script setup>`), Vite 8, TypeScript, Tailwind CSS 4, Pinia, Vue Router 5, Lucide Vue.
- **Backend:** Express 5 (Node.js) RSS aggregator (`server/index.ts`), port 3001, `rss-parser`.
- **Tooling:** pnpm, Vitest, ESLint (oxlint + eslint), Prettier, vue-tsc.
- **Styling:** Tailwind CSS 4, dark theme (`#0b1120`).

## Architecture

- SPA (Vue 3) served by Vite; production build static.
- Separate Express server aggregates RSS feeds → `/api/articles`.
- Frontend fetches via `fetchArticles()` in `src/services/articleService.ts`.
- State via Pinia. Routing: 7 routes (dashboard, poland, cyber, saved, history, sources, settings).

## Views

- DashboardView — main dashboard: section toggle (Polska/Cyber), category filter pills, search, article list (placeholder "Brak wiadomości").
- PolandView, CyberView — section-specific.
- SavedView, HistoryView, SourcesView, SettingsView — auxiliary.

## Types

- Article: id, title, description, url, publishedAt, sourceId, sourceName, category.
- NewsCategory: id, label, icon. Categories per section (polska: politics, economy, technology, science, security, law; cyber: cve, exploits, malware, incidents, threat-intel, cert, advisories, ai-security, systems, web-security).

## MVP Scope (per owner request)

Dashboard with:
- Count of submissions in current month + KPI % vs last month.
- Tabs: "Aktualności" (active) and "Statystyki".
- Statistics: chart of CVE submissions from January of current year, with time range + date picker. Plus pie chart by type (Windows, Linux, site, language).
- Cards with official assigned name (e.g. "PHP2Shell").
- Detail view for specific vulnerability (improved appearance + Polish translations).
- Messages tab with site-name badges (first badge "all").
- Manual tab completeness/correctness check.

## Build & Test

- `pnpm dev` — dev server.
- `pnpm build` — type-check + build.
- `pnpm test:unit` — Vitest.
- `pnpm lint` — oxlint + eslint.
- `pnpm server` — start RSS server.

## Status

Early-stage prototype. Dashboard shows placeholder. Single RSS feed (The Hacker News). No auth, no persistence. MVP to be implemented per owner spec.
EOF
echo done