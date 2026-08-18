# Implementation Plan - Financial Simulator for Couples (Firebase Edition)

Build a cross-platform simulator for couples to track finances manually, using **Firebase** for authentication and real-time synchronization.

## User Review Required

> [!IMPORTANT]
> We will use **Firebase** (Firestore and Auth) instead of a custom Ktor backend.
> **Priority Platform:** Android (initial focus).
> **Firebase Project:** `appfinance` (Already exists).

- **Infrastructure:**
    - **Authentication:** Firebase Auth (Email/Password).
    - **Database:** Cloud Firestore.
    - **Config:** Needs `google-services.json` in the `androidApp` module.

## Open Questions

1. **Firebase Project:** Do you already have a Firebase project created, or should I help you create one and set up the `google-services.json`?
2. **Platform Focus:** Should we prioritize Android and Desktop first, or do you need iOS/Web immediately? (Firebase KMP setup varies slightly by platform).

## Proposed Changes

### Core & Data Layer (`:core`)

#### [MODIFY] [libs.versions.toml](file:///D:/appfinance/gradle/libs.versions.toml)
- Add Firebase KMP dependencies (GitLive SDK).
- Add Kotlin Serialization.

#### [NEW] Data Models (Firestore Schema)
- `User`: `uid`, `name`, `coupleId`.
- `Couple`: `id`, `user1Id`, `user2Id`, `inviteCode`.
- `Entry`: `id`, `coupleId`, `label`, `amount`, `date`, `type` (Income/Expense), `category`, `createdBy`.
- `Goal`: `id`, `coupleId`, `name`, `target`, `current`, `deadline`.

#### [NEW] Repositories
- `AuthRepository`: Login, Logout, Pairing.
- `FinanceRepository`: CRUD for entries and goals, using Firestore snapshots for real-time updates.

### UI Layer (`:app:shared`)

#### [NEW] Screens
- **LoginScreen:** Email/Password login.
- **PairingScreen:** Enter an invite code or see your own code to share with your partner.
- **Dashboard:** Unified view of the couple's balance and recent simulator entries.
- **EntryForm:** Add/Edit income or expenses.
- **GoalsScreen:** Progress bars for shared financial targets.

### Project Cleanup
- **[DELETE]** The `:server` module will be deprecated as Firebase replaces its functionality.

## Verification Plan

### Automated Tests
- Unit tests for Repositories using a mock Firestore.
- Serialization tests for data models.

### Manual Verification
- Log in on two different devices (e.g., Android Emulator and Desktop).
- Add an entry on one and verify it appears instantly on the other.
- Verify offline behavior (add entry without internet, then reconnect).
