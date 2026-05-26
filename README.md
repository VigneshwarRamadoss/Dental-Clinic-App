# 🦷 DentaLux — Your Smile, Our Expertise

DentaLux is a state-of-the-art, premium dental patient care mobile application built with **Android Jetpack Compose** and modern **Material Design 3**. Designed to be incredibly beautiful, sleek, and alive with fluid micro-animations, DentaLux provides a premium portal that bridges the gap between dental clinics and patients.

---

## 👥 Who Is This For?

DentaLux is meticulously crafted for two primary audiences:

### 1. Modern Dental Patients
*   **Seamless Scheduling:** Individuals looking for a frictionless, visual way to manage appointments without typing or looking up numbers.
*   **Health Access:** Patients who want instantaneous, on-demand access to their clinical intake forms, active allergen warnings (e.g., Penicillin, Latex), and dental histories.
*   **Digital Diagnostic Vault:** A safe home to review full-mouth panoramic X-rays (PDF format) and customized guidelines (e.g., Invisalign wear schedules).

### 2. Premium Dental Practices & Clinics
*   **Elevated Brand Presence:** Modern clinics seeking to offer a state-of-the-art digital experience that reflects clinical excellence.
*   **Lower Administrative Overhead:** Streamlines routine bookings and information sharing, allowing front-desk teams to focus on patient comfort.
*   **High Engagement:** Keeps patients on track with clear, visually prominent next-appointment reminders.

---

## ⚙️ How the App Works

DentaLux operates as a local-first, exceptionally secure client portal. Every interaction is designed to feel fluid, premium, and intuitive.

```mermaid
graph TD
    A[Welcome Greeting Screen] --> B{Has Upcoming Appointment?}
    B -- Yes --> C[Upcoming Appointment Card]
    B -- No --> D[Empty Appointment Banner]
    
    A --> E[Quick Actions Hub]
    E --> F[Book Session Dialog]
    E --> G[Health Profile Dialog]
    E --> H[Clinical Team Bio Dialog]

    F -->|Visual Selectors Only| I[Room DB Persistence]
    I -->|Live StateFlow| A
```

### 1. The Visual Quick-Actions Hub
At the heart of the app is a curated dashboard presenting immediate access to key workflows.
*   **Booking Portal (Zero Keyboard Required):** Enables the patient to choose a specialized practitioner, select a clinical treatment, choose an optimized calendar date, and pick a time slot. Everything is selected using interactive Material chips—no keyboard input needed.
*   **My Records & Diagnostics:** Loads the patient's medical intake profile, displays active diagnostics/prescriptions, and hosts panoramic mouth X-rays.
*   **Our Clinical Team:** Hosts a rich bio sheet highlighting practitioners' backgrounds, degrees, and clinical specializations.

### 2. Live Data Engine (Room DB Architecture)
The application leverages a modern Android Room database architecture (`AppDatabase.kt`) to ensure that appointments are persisted safely, loaded instantly, and updated dynamically.
*   **Dao Layer:** Manages high-performance Room transactions with fully reactive `StateFlow` bindings.
*   **Persistence:** Booking confirmation or cancellation is reflected immediately across the UI with smooth transition animations.

### 3. Integrated Crash Diagnostics System
To maintain institutional-grade reliability, the app features an uncaught exception handler that intercepts unexpected failures, writes them to a local log, and launches a dedicated diagnostics dashboard. This allows quick debugging and keeps developers aligned with app health.

---

## 🛠️ Technical Stack & Architecture

*   **UI Architecture:** Jetpack Compose (Kotlin) with harmonized custom theme palettes (`com.example.ui.theme`).
*   **Database:** SQLite powered by Room ORM.
*   **Concurrency:** Kotlin Coroutines and Flow for reactive, non-blocking asynchronous data pipelines.
*   **Architecture Pattern:** Modern MVVM (Model-View-ViewModel) with structured ViewModel factories.

---

## 🚀 Running Locally

### Prerequisites
*   **Android Studio** (Koala or newer recommended)
*   An Android Virtual Device (AVD) running API level 24 or higher

### Steps to Run
1.  Open Android Studio.
2.  Select **Open** and select the directory containing this project.
3.  Let Android Studio import the Gradle configurations.
4.  Create a file named `.env` in the project root and configure your Gemini API Key:
    ```env
    GEMINI_API_KEY=your_gemini_api_key_here
    ```
5.  Launch the app on a connected emulator or physical Android device!

---

## ⚖️ License & Rights

© 2026 **THE DOT** Company. All Rights Reserved.

DentaLux and all associated assets, source code, designs, and documentation are the exclusive intellectual property of **THE DOT** Company. Unauthorized reproduction, distribution, modification, or commercial use of any part of this application without explicit written permission from **THE DOT** Company is strictly prohibited.

> *"Crafted with care. Protected by rights. Powered by THE DOT."*
