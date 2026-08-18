# Tasks - Financial Simulator for Couples

## Phase 1: Setup & Firebase Integration
- [x] Add Firebase dependencies to `libs.versions.toml`
- [x] Configure Google Services plugin
- [x] Configure Firebase SDK in `app:shared` and `core`
- [x] Fix dependency resolution for Android Native SDKs

## Phase 2: Domain Models & Logic
- [x] Create `Entry` and `Goal` data models in `:core`
- [x] Implement `AuthRepository` for login/pairing (Real-time snapshots)
- [x] Implement `FinanceRepository` for Firestore CRUD

## Phase 3: UI Implementation (FlexiPay Style)
- [x] Custom Theme implementation (`Color`, `Shape`, `Theme`)
- [x] `LoginScreen` (Modern redesign)
- [x] `PairingScreen` (Invite Code system)
- [x] `DashboardScreen` (Balance Summary + Recent Entries)
- [x] `EntryFormScreen` (Income/Expense toggle)
- [x] `GoalsScreen` (Progress tracking)
- [x] Navigation Container in `App.kt`

## Phase 4: Final Polish
- [x] Unify Bottom Navigation
- [ ] Verify sync between two devices (Pending manual build fix)
