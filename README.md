# 🏥 Hospital Management System

A console-based **Hospital Management System** built in **Java** using **JDBC** and **MySQL**, developed for **Task 3 (Final Project)** of the **DevRise Internship Program — Batch 1 (2026), Java Development track**.

The application allows hospital staff to manage patients, doctors, and appointments through a validated, menu-driven command-line interface.

---

## 📋 Table of Contents

- [Overview](#-overview)
- [Features](#-features)
- [Tech Stack](#-tech-stack)
- [Project Structure](#-project-structure)
- [Database Schema](#-database-schema)
- [Getting Started](#-getting-started)
- [Usage](#-usage)
- [Design Decisions & Standards](#-design-decisions--standards)
- [Demo](#-demo)
- [Future Improvements](#-future-improvements)
- [Author](#-author)

---

## 🩺 Overview

The Hospital Management System is a CRUD (Create, Read, Update, Delete) application that simulates core hospital operations:

- Managing **patient** records
- Managing **doctor** records
- Booking, viewing, and cancelling **appointments**

It follows a layered architecture — **model → dao → db → main** — using the **DAO (Data Access Object)** design pattern to separate database logic from the model classes, with a shared **validation/input-safety layer** so the console never crashes on bad input.

---

## ✨ Features

### Patient Management
- Add a new patient (name, age, gender, and phone are validated before insert)
- View patient details by ID
- Update patient information (checks the patient exists first)
- Delete a patient record

### Doctor Management
- Add a new doctor (name, specialization, and phone are validated before insert)
- View doctor details by ID
- Update doctor information (checks the doctor exists first)
- Delete a doctor record

### Appointment Management
- Book an appointment, with the **patient ID and doctor ID verified against the database before insert** (no more raw foreign-key stack traces)
- Appointment date is validated as a real calendar date and must not be in the past
- View appointment details by ID
- Cancel an appointment

All operations are accessible through an interactive, numbered console menu that **re-prompts on invalid input instead of crashing.**

---

## 🛠️ Tech Stack

| Component        | Technology              |
|-------------------|--------------------------|
| Language          | Java (Core Java, JDBC)   |
| Database          | MySQL                    |
| DB Driver         | MySQL Connector/J 9.7.0  |
| Design Pattern    | DAO (Data Access Object) |
| Config            | External `db.properties` (not hardcoded) |
| IDE               | Any Java IDE / VS Code   |

---

## 📁 Project Structure

```
HospitalManagementSystem/
│
├── src/com/hospital/
│   ├── model/
│   │   ├── Patient.java          # Patient POJO
│   │   ├── Doctor.java           # Doctor POJO
│   │   └── Appointment.java      # Appointment POJO
│   │
│   ├── dao/
│   │   ├── PatientDAO.java       # CRUD + existence check for patients
│   │   ├── DoctorDAO.java        # CRUD + existence check for doctors
│   │   └── AppointmentDAO.java   # Booking/viewing/cancelling appointments
│   │
│   ├── db/
│   │   └── DBConnection.java     # Loads credentials from db.properties
│   │
│   ├── util/
│   │   ├── ValidationUtil.java   # Field-level validation rules
│   │   └── InputHelper.java      # Crash-proof Scanner input loops
│   │
│   └── main/
│       └── Main.java             # Console menu / entry point
│
├── lib/
│   └── mysql-connector-j-9.7.0.jar   # JDBC driver dependency
│
├── db.properties.example         # Template — copy to db.properties and fill in
├── .gitignore                    # Excludes db.properties and compiled classes
└── README.md
```

---

## 🗄️ Database Schema

Create a database named `hospital_db` and the following tables before running the application:

```sql
CREATE DATABASE hospital_db;
USE hospital_db;

CREATE TABLE patients (
    patient_id INT AUTO_INCREMENT PRIMARY KEY,
    name       VARCHAR(100) NOT NULL,
    age        INT NOT NULL,
    gender     VARCHAR(10),
    phone      VARCHAR(15)
);

CREATE TABLE doctors (
    doctor_id      INT AUTO_INCREMENT PRIMARY KEY,
    name           VARCHAR(100) NOT NULL,
    specialization VARCHAR(100),
    phone          VARCHAR(15)
);

CREATE TABLE appointments (
    appointment_id   INT AUTO_INCREMENT PRIMARY KEY,
    patient_id       INT,
    doctor_id        INT,
    appointment_date VARCHAR(20),
    FOREIGN KEY (patient_id) REFERENCES patients(patient_id),
    FOREIGN KEY (doctor_id)  REFERENCES doctors(doctor_id)
);
```

---

## 🚀 Getting Started

### Prerequisites
- Java JDK 8 or above installed
- MySQL Server installed and running
- `mysql-connector-j-9.7.0.jar` (included in `lib/`)

### 1. Clone or Download the Project
```bash
git clone <your-repository-url>
cd HospitalManagementSystem
```

### 2. Set Up the Database
Run the SQL commands from the [Database Schema](#-database-schema) section in your MySQL client.

### 3. Configure the Database Connection
Copy the example config and fill in your own credentials — **this file is git-ignored so real credentials never get committed:**

```bash
cp db.properties.example db.properties
```

Edit `db.properties`:
```properties
db.url=jdbc:mysql://localhost:3306/hospital_db
db.user=root
db.password=your_password_here
```

### 4. Compile the Project
```bash
javac -d bin -cp lib/mysql-connector-j-9.7.0.jar $(find src -name "*.java")
```

### 5. Run the Application
```bash
java -cp "bin:lib/mysql-connector-j-9.7.0.jar" com.hospital.main.Main       # macOS/Linux
java -cp "bin;lib/mysql-connector-j-9.7.0.jar" com.hospital.main.Main       # Windows
```

> Run the `java` command from the project root so it can find `db.properties`.

---

## 💻 Usage

Upon running, you'll see a menu like this:

```
========== Hospital Management System ==========
1. Add Patient
2. View Patient
3. Update Patient
4. Delete Patient
5. Add Doctor
6. View Doctor
7. Update Doctor
8. Delete Doctor
9. Book Appointment
10. View Appointment
11. Cancel Appointment
12. Exit
Enter your choice:
```

Simply enter the number corresponding to the operation you want to perform and follow the on-screen prompts. If you enter something invalid (text instead of a number, an empty name, a malformed date, etc.), the app explains what's wrong and asks again instead of crashing.

---

## 🧱 Design Decisions & Standards

This section maps directly to the Task 3 evaluation criteria:

- **OOP Principles** — Each entity (`Patient`, `Doctor`, `Appointment`) is a self-contained POJO with encapsulated fields; each DAO has a single responsibility (data access only, no console I/O logic mixed into SQL code beyond what's needed for prompts).
- **Exception Handling** — All JDBC resources (`Connection`, `PreparedStatement`, `ResultSet`) use **try-with-resources**, so they're closed automatically even if an exception occurs. `SQLException` messages are surfaced as readable text instead of raw stack traces, and a top-level `catch` in `Main` prevents any unexpected exception from killing the whole program.
- **Code Modularity** — Code is split into `model`, `dao`, `db`, `util`, and `main` packages instead of one flat folder.
- **Input Validation** — `ValidationUtil` centralizes all field-level rules (name format, age range, gender, phone digits, future-dated appointments), and `InputHelper` loops on invalid input instead of throwing `InputMismatchException`. Appointment booking additionally verifies that the referenced patient and doctor IDs actually exist before touching the database.

---

## 🎥 Demo

A demo video walkthrough of the application is available here:
[Watch Demo](https://drive.google.com/file/d/10w11DjyAAIHnKPQFtAMalbCj6bBxyGU7/view?usp=sharing)

---

## 🔮 Future Improvements

- [ ] Add search functionality (by name, specialization, date range, etc.)
- [ ] Implement a GUI using JavaFX or Swing
- [ ] Add appointment scheduling conflict checks (same doctor, overlapping time)
- [ ] Introduce structured logging (e.g., SLF4J/Log4j) instead of console `println`
- [ ] Write unit tests for DAO and validation classes (JUnit + an in-memory/test DB)
- [ ] Migrate to Spring Boot + Spring Data JPA + REST APIs for the 8-Week track extension

---

## 👤 Author

Developed as part of the **DevRise Internship Program — Batch 1 (2026)**.

Feel free to reach out with feedback or suggestions!
