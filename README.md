# Job Search Application (Android / Kotlin)

A mobile Job Search and Recruitment Application developed using **Kotlin** and **Jetpack Compose**, designed to connect job seekers (workers) and employers on a unified platform.

> **Repository Note:** To protect private backend API keys (Supabase) and keep the repository lightweight, this repository showcases the core UI screens and feature modules written in Kotlin / Jetpack Compose rather than the full Gradle build environment.

## Key Modules Included
- **Authentication & Onboarding**:
  - `LoginRegisterScreen.kt` — User login and account registration interface.
  - `RoleSelectionScreen.kt` — Role selection flow allowing users to choose between Job Seeker (Worker) and Employer modes.
  - `ProfileScreen.kt` — User profile viewing and management screen.
- **Job Seeker (Worker) Features**:
  - `JobSearchScreen.kt` — Interactive job listing browser, search, and application interface.
- **Employer Features**:
  - `EmployerScreen.kt` — Dashboard for employers to post job openings and manage applicants.
  - `CompanyDetailsScreen.kt` — Company profile setup and business details management.
- **Core Feature Implementation**:
  - `MyResponsiblePart.kt` — Dedicated feature module implementing core user workflows and state handling.

## Tech Stack
- **Language:** Kotlin
- **UI Toolkit:** Jetpack Compose (Material 3)
- **Backend Integration:** Supabase (Authentication & Cloud Database)
- **Architecture:** MVVM (Model-View-ViewModel)
