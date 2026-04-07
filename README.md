# Consultas Médicas

> Android application for scheduling and managing medical appointments, developed as part of the Mobile Device Programming (PDM) course at the University of Beira Interior (UBI).

---

## Author

| Field       | Value                                      |
|-------------|--------------------------------------------|
| Name        | José Marques                               |
| Username    | Lenhas                                     |
| Institution | Universidade da Beira Interior (UBI) — DI  |
| Course      | Programação de Dispositivos Móveis (PDM)   |

---

## Overview

Consultas Médicas is a native Android application that allows patients and doctors to manage medical appointments through a shared SQLite database stored on the device.

The app supports two distinct user roles — **Patient** and **Doctor** — each with their own login flow, registration, and feature set. Patients can browse available doctors by specialty, schedule appointments, view their upcoming consultations, and cancel them. Doctors can log in to see their full appointment schedule with patient details.

The system automatically removes expired appointments (past date/hour) every time the app launches, keeping the database clean without manual intervention.

---

## How It Works / Architecture

The application follows a simple Activity-based Android architecture:

1. **MainActivity** — Entry point. Presents two options: access as Patient or as Doctor. Also triggers removal of expired appointments on startup.
2. **Authentication** — Both `Paciente` and `Medico` activities handle login via username/password. Registration is handled by `Paciente_registro_activity` and `Medico_registro_activity`.
3. **Patient Menu (`Menu_paciente`)** — After login, patients can:
   - Add a new appointment (`adicionar_consulta`)
   - Choose a doctor by specialty (`Escolher_medico`)
   - View scheduled appointments
   - Remove a consultation (`Remover_consulta`)
   - Send an email confirmation (`Email`)
4. **Doctor Menu (`Menu_medico`)** — Doctors see their full appointment list with patient names, fetched via an SQL JOIN.
5. **DataBaseHelper** — Central class extending `SQLiteOpenHelper` that manages all database operations (create, read, insert, delete) across three tables: `pacientes`, `medicos`, and `compromissos`.

---

## Database Schema

| Table         | Columns                                                                 |
|---------------|-------------------------------------------------------------------------|
| `pacientes`   | `username_paciente` (PK), `nome_paciente`, `email`, `password`         |
| `medicos`     | `username_medico` (PK), `nome_medico`, `especialidade`, `password`     |
| `compromissos`| `id` (PK, AUTOINCREMENT), `username_paciente`, `username_medico`, `dia`, `mes`, `ano`, `horas` |

---

## Project Structure

```
Projeto_PDM/
├── app/
│   ├── build.gradle                  # App-level Gradle config
│   ├── proguard-rules.pro
│   └── src/main/
│       ├── AndroidManifest.xml       # Activity declarations
│       ├── java/pt/ubi/di/pmd/consultas_medicas/
│       │   ├── MainActivity.java         # Entry point
│       │   ├── DataBaseHelper.java       # All DB operations (SQLite)
│       │   ├── Paciente.java             # Patient login screen
│       │   ├── Paciente_registro_activity.java
│       │   ├── Paciente_tabela.java      # Patient data model
│       │   ├── Menu_paciente.java        # Patient main menu
│       │   ├── adicionar_consulta.java   # Schedule appointment
│       │   ├── Escolher_medico.java      # Browse doctors by specialty
│       │   ├── CustomAdaptar_Paciente.java
│       │   ├── Remover_consulta.java     # Cancel appointment
│       │   ├── Email.java                # Email confirmation
│       │   ├── Medico.java               # Doctor login screen
│       │   ├── Medico_registro_activity.java
│       │   ├── Medico_tabela.java        # Doctor data model
│       │   ├── Menu_medico.java          # Doctor main menu
│       │   ├── CustomAdaptar_Medico.java
│       │   └── Compromisso_tabela.java   # Appointment data model
│       └── res/
│           ├── layout/                   # XML layout files
│           ├── drawable/                 # Images and drawables
│           ├── values/                   # Strings, colors, themes
│           └── mipmap-*/                 # App icons
├── build.gradle                      # Project-level Gradle config
├── gradle.properties
├── gradlew / gradlew.bat
└── settings.gradle
```

---

## Setup

### Prerequisites

- Android Studio (Arctic Fox or later)
- Android SDK 31 (Android 12)
- Java 8
- Minimum device/emulator: Android 5.0 (API 21)

### Installation

```bash
# Clone the repository
git clone https://github.com/Lenhas/consultas-medicas-android.git
cd consultas-medicas-android
```

1. Open the project in **Android Studio**.
2. Let Gradle sync automatically.
3. Connect a device or start an emulator (API 21+).
4. Click **Run**.

> **Important:** The database is empty on first launch. You must register at least one patient and one doctor before testing appointment scheduling.

---

## Usage

### As a Patient

1. Open the app → tap **Paciente**
2. Register a new account or log in with existing credentials
3. From the menu:
   - **Adicionar Consulta** — enter date, time, and medical specialty; choose an available doctor
   - **Ver Consultas** — list all upcoming appointments
   - **Remover Consulta** — cancel an existing appointment

### As a Doctor

1. Open the app → tap **Médico**
2. Register a new account or log in
3. View the list of all scheduled appointments with patient names and times

---

## Dependencies

| Package                                     | Version | Purpose                    |
|---------------------------------------------|---------|----------------------------|
| `androidx.appcompat:appcompat`              | 1.3.1   | AppCompat support library  |
| `com.google.android.material:material`      | 1.4.0   | Material Design components |
| `androidx.constraintlayout:constraintlayout`| 2.1.1   | Flexible layouts           |
| `junit:junit`                               | 4.+     | Unit testing               |
| `androidx.test.ext:junit`                   | 1.1.3   | Android instrumented tests |
| `androidx.test.espresso:espresso-core`      | 3.4.0   | UI testing                 |

---

## Limitations

- Passwords are stored in plain text in the local SQLite database — no encryption or hashing.
- No network connectivity; all data is local to the device.
- No reminder or push notification system for upcoming appointments.
- Date validation relies on manual integer parsing instead of a date picker.

---

## Future Work

- Implement password hashing (e.g. bcrypt or SHA-256).
- Add push notifications for appointment reminders.
- Replace manual date input with a `DatePickerDialog`.
- Introduce a backend/cloud database to support multiple devices.

---

## License

No license specified.
