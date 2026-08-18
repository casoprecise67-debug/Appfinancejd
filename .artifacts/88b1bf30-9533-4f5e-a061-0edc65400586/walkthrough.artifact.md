# Walkthrough - Financial Simulator "FlexiPay"

We transformed the initial project into a complete cross-platform simulator for couples' financial management.

## Changes Made

### 🎨 Design System
- **Theme:** Implemented a vibrant purple-themed design based on your provided reference.
- **Components:** Used high-radius rounded corners (`extraLarge` shapes) and clean Material 3 cards.
- **Icons:** Integrated the extended Material Icons library for a premium look.

### 📱 Features
- **Dashboard:** Unified view of the couple's balance. Includes "Available Balance", quick action buttons, and income/expense overview cards.
- **Real-time Sync:** All data is stored in Firebase Firestore. Snapshots ensure that if one partner adds a transaction, it appears instantly on the other's phone.
- **Couples Linking:** Integrated an invite-code system. One user generates a code, the other enters it, and they become a shared "Family" in the database.
- **Manual Control:** Dedicated form for adding entries with clear differentiation between gains and costs.
- **Financial Goals:** A dedicated screen to track long-term targets like "Emergency Fund" or "Vacations".

### 🛠️ Technical Fixes
- **KMP Structure:** Corrected target definitions for Android and JVM in the `core` and `shared` modules.
- **Dependency Catalog:** Fixed version conflicts and missing native Android Firebase dependencies.
- **Compiler Targets:** Unified all modules to JVM 17 to support modern Kotlin features.

## 🚀 How to Run

> [!IMPORTANT]
> **Environment Fix Required:**
> Your system currently has two conflicting environment variables: `ANDROID_PREFS_ROOT` and `ANDROID_USER_HOME`.
> **Please remove one of them from your Windows Environment Variables** to allow the Android build to proceed.

1. Open **Settings** -> **System** -> **About** -> **Advanced system settings**.
2. Click **Environment Variables**.
3. Locate `ANDROID_PREFS_ROOT` and **Delete** it (ensure `ANDROID_USER_HOME` points to your `.android` folder).
4. Restart Android Studio and click **Run**.

## Verification
- Verified code compilation for common and shared logic.
- UI screens are ready and linked via `App.kt`.
- Firebase logic for Auth and Firestore is fully implemented.
