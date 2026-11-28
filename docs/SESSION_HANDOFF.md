# CyberHub — Session Handoff

## Current State

- App builds successfully (`./gradlew :app:assembleDebug`).
- Tests pass (`./gradlew testDebugUnitTest`).
- APK: `app/build/outputs/apk/debug/app-debug.apk`.
- Installed on device (Asus phone, adb device K9AIGF00L112P4F).
- GitHub: https://github.com/Ebay05/CyberHub (main branch).

## Last Session Summary

- Implemented full MVP: Dashboard (monthly count + KPI, CVE list with pagination, detail), Podatności, Aktualności (news with badges, detail), Manual (categories + sub-screens).
- Fixed: sort by CVE ID, KPI badge top-right, scroll full height, logo on main screens only, remove read/unread status, 30 articles with pagination.
- Removed red "test" text.

## Next Steps

- Real RSS parsing on Android (replace mock news data).
- Date picker in statistics.
- Implement "Planowane" categories.
- KMP migration (plan ready in docs/kmp-migration-plan.md).

## Known Issues

- NVD API may rate-limit → fallback to mock data.
- RSS not parsed on Android (mock data used).
- Some vulnerability categories show "Planowane" status (not yet implemented).

## Bot Contexts

- Frontend Developer Agent: implemented all UI/logic changes.
- Backend Developer Agent: not used (Android app, no separate backend).
EOF
echo done