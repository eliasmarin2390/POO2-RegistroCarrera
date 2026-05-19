# Implementation Plan - Academic Offer App Premium Overhaul

This plan outlines the transformation of the "RegistroCarrera" app into a high-end, professional Android application with a focus on Material 3 design, robust architecture (MVVM + Repository), and offline capabilities.

## User Review Required

> [!IMPORTANT]
> - **Endpoint Constraints**: The plan assumes we cannot change the backend. New UI fields like "Faculty" or "Modality" will be simulated or handled with default values if not provided by the API.
> - **Navigation**: We will introduce a `BottomNavigationBar` which requires a restructuring of the `MainActivity` to host a `NavHost`.

## Proposed Changes

### 1. Architecture & Data Layer (Simplified)
Restructuring into a modular package system using existing dependencies (Retrofit + StateFlow).

#### [CarreraViewModel.kt](file:///C:/Users/elias/OneDrive/Documentos/POO II/RegistroCarrera/app/src/main/java/ni/edu/uam/registrocarrera/viewmodel/CarreraViewModel.kt)
- Enhancing state management with more granular states (Searching, Filtering).
- Adding logic for local search and price filtering.

---

### 2. UI/UX Transformation (Material 3 Premium)

#### [CarreraScreen.kt](file:///C:/Users/elias/OneDrive/Documentos/POO II/RegistroCarrera/app/src/main/java/ni/edu/uam/registrocarrera/ui/CarreraScreen.kt)
- Implementation of a modern "Search Bar" and "Filter Chips".
- Advanced card design with icons, badges, and professional spacing.
- Animated state transitions using `AnimatedVisibility` and `Crossfade`.

#### [NEW] [CarreraDetailScreen.kt](file:///C:/Users/elias/OneDrive/Documentos/POO II/RegistroCarrera/app/src/main/java/ni/edu/uam/registrocarrera/ui/screens/CarreraDetailScreen.kt)
- A detailed view for each career, featuring a professional layout and high-quality typography.

#### [NEW] [Components Library](file:///C:/Users/elias/OneDrive/Documentos/POO II/RegistroCarrera/app/src/main/java/ni/edu/uam/registrocarrera/ui/components/)
- `PremiumCard.kt`: Reusable, highly stylized card component.

---

### 3. Navigation & Theme
#### [MainActivity.kt](file:///C:/Users/elias/OneDrive/Documentos/POO II/RegistroCarrera/app/src/main/java/ni/edu/uam/registrocarrera/MainActivity.kt)
- Implementing manual navigation between List, Detail, and Registration using state variables.
- Integrating a modern Bottom Navigation Bar.

#### [Theme.kt](file:///C:/Users/elias/OneDrive/Documentos/POO II/RegistroCarrera/app/src/main/java/ni/edu/uam/registrocarrera/ui/theme/Theme.kt)
- Refining the color palette and typography for the Premium look.

## Verification Plan

### Automated Tests
- N/A (Focus on UI/Architecture).

### Manual Verification
1. **Visual Audit**: Compare the new UI with the requested "Senior Design" requirements.
2. **Offline Test**: Turn off Wi-Fi/Data and verify that previously loaded careers are still visible (Room).
3. **Navigation Test**: Verify transitions between List and Detail screens.
4. **Performance**: Verify that animations are smooth and the Shimmer effect works correctly.
