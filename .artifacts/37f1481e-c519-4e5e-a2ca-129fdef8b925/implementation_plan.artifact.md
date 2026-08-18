# Product Definition & Feature Roadmap

This plan defines the core purpose and the functional roadmap for **AppFinance**. The app is designed to be a shared financial management tool for couples, focusing on transparency, shared goals, and collaborative saving.

## Core Value Proposition
**"Financial harmony for couples through real-time shared visibility and collaborative goal tracking."**

## Feature Roadmap

### Phase 1: Shared Foundation (Current Focus)
- **Shared Ledger:** Every transaction (income or expense) is tagged with a `coupleId`. When one partner adds an entry, it appears instantly on both devices.
- **Categorization:** Proper categorization of spending (using the icons we designed in the "Payment List") to allow for better tracking.
- **Shared Balance:** A central "Available Balance" that represents the couple's current financial state.

### Phase 2: Collaborative Goals
- **Shared Saving Pots:** Couples can create goals (e.g., "Our First Trip", "Emergency Fund").
- **Visual Progress:** Real-time progress bars showing how close they are to the target.
- **Contribution History:** See who contributed what to which goal.

### Phase 3: Insights & Notifications
- **Spending Breakdown:** Charts showing which categories are consuming the most budget.
- **Activity Feed:** A dedicated tab to see a history of all actions performed by both partners.
- **Push Notifications:** Alerting a partner when a transaction is added or a goal is reached.

---

## Proposed Technical Changes (Next Steps)

### [Component] Data Models & Repository

#### [MODIFY] [Transaction.kt](file:///D:/appfinance/core/src/commonMain/kotlin/com/example/appfinance/core/model/Transaction.kt)
- Add more metadata if needed (e.g., `userName` of the person who added it).

#### [MODIFY] [FinanceRepository.kt](file:///D:/appfinance/core/src/commonMain/kotlin/com/example/appfinance/core/repository/FinanceRepository.kt)
- Ensure all queries are strictly filtered by `coupleId`.
- Add methods for updating and deleting transactions.

### [Component] UI Screens

#### [NEW] [HistoryScreen.kt](file:///D:/appfinance/app/shared/src/commonMain/kotlin/com/example/appfinance/ui/screens/HistoryScreen.kt)
- Replace the current placeholder with a full list of past transactions with filtering by month/category.

#### [MODIFY] [GoalsScreen.kt](file:///D:/appfinance/app/shared/src/commonMain/kotlin/com/example/appfinance/ui/screens/GoalsScreen.kt)
- Connect it to the real `FinanceRepository` (currently using mock data).
- Add a form to create new goals.

#### [MODIFY] [EntryFormScreen.kt](file:///D:/appfinance/app/shared/src/commonMain/kotlin/com/example/appfinance/ui/screens/EntryFormScreen.kt)
- Add a category selector that matches the icons on the Home screen.

## User Review Required

> [!IMPORTANT]
> Does this roadmap align with your vision for the app? Should we prioritize any specific feature (like Goals over History) for the next implementation step?

## Verification Plan
- **Manual Verification:** Test real-time synchronization by adding a transaction on one device (or emulator) and seeing it appear on another.
