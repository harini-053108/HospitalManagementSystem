# 🏥 Hospital Management System

A console-based **Hospital Management System** built in **Java** using **JDBC** and **MySQL**, developed as part of my internship task at **Devrise**. The application allows hospital staff to manage patients, doctors, and appointments through a simple, menu-driven command-line interface.

---

## 📋 Table of Contents

- [Overview](#-overview)
- [Features](#-features)
- [Tech Stack](#-tech-stack)
- [Project Structure](#-project-structure)
- [Database Schema](#-database-schema)
- [Getting Started](#-getting-started)
- [Usage](#-usage)
- [Demo](#-demo)
- [Future Improvements](#-future-improvements)
- [Author](#-author)

---

## 🩺 Overview

The Hospital Management System is a CRUD (Create, Read, Update, Delete) application that simulates core hospital operations:

- Managing **patient** records
- Managing **doctor** records
- Booking, viewing, and cancelling **appointments**

It follows a simple **DAO (Data Access Object)** design pattern to separate database logic from the model classes, making the codebase clean and easy to extend.

---

## ✨ Features

### Patient Management
- Add a new patient
- View patient details by ID
- Update patient information
- Delete a patient record

### Doctor Management
- Add a new doctor
- View doctor details by ID
- Update doctor information
- Delete a doctor record

### Appointment Management
- Book an appointment (linking a patient and a doctor)
- View appointment details by ID
- Cancel an appointment

All operations are accessible through an interactive, numbered console menu.

---

## 🛠️ Tech Stack

| Component        | Technology              |
|-------------------|--------------------------|
| Language          | Java (Core Java, JDBC)   |
| Database          | MySQL                    |
| DB Driver         | MySQL Connector/J 9.7.0  |
| Design Pattern    | DAO (Data Access Object) |
| IDE               | Any Java IDE / VS Code   |

---

## 📁 Project Structure

```
HospitalManagementSystem/
│
├── Main.java              # Entry point with the console menu
│
├── Patient.java            # Patient model (POJO)
├── PatientDAO.java         # CRUD operations for patients
│
├── Doctor.java              # Doctor model (POJO)
├── DoctorDAO.java           # CRUD operations for doctors
│
├── Appointment.java         # Appointment model (POJO)
├── AppointmentDAO.java      # Booking/viewing/cancelling appointments
│
├── DBConnection.java        # Handles the MySQL database connection
│
└── mysql-connector-j-9.7.0.jar   # JDBC driver dependency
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
- `mysql-connector-j-9.7.0.jar` (already included in this project)

### 1. Clone or Download the Project
```bash
git clone <your-repository-url>
cd HospitalManagementSystem
```

### 2. Set Up the Database
Run the SQL commands from the [Database Schema](#-database-schema) section in your MySQL client.

### 3. Configure the Database Connection
Update your credentials in `DBConnection.java`:

```java
private static final String URL = "jdbc:mysql://localhost:3306/hospital_db";
private static final String USER = "root";
private static final String PASSWORD = "your_password";
```

> ⚠️ **Security Note:** Avoid hardcoding credentials in production code. Consider using environment variables or a configuration file (see [Future Improvements](#-future-improvements)).

### 4. Compile the Project
```bash
javac -cp mysql-connector-j-9.7.0.jar *.java
```

### 5. Run the Application
```bash
java -cp .:mysql-connector-j-9.7.0.jar Main       # macOS/Linux
java -cp .;mysql-connector-j-9.7.0.jar Main       # Windows
```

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

Simply enter the number corresponding to the operation you want to perform and follow the on-screen prompts.

---

## 🎥 Demo

A demo video walkthrough of the application is available here:
[Watch Demo](https://drive.google.com/file/d/10w11DjyAAIHnKPQFtAMalbCj6bBxyGU7/view?usp=sharing)

---

## 🔮 Future Improvements

- [ ] Move database credentials to a `.properties` or environment-based config file
- [ ] Add input validation and better error handling
- [ ] Add search functionality (by name, specialization, date range, etc.)
- [ ] Implement a GUI using JavaFX or Swing
- [ ] Add appointment scheduling conflict checks
- [ ] Introduce logging (e.g., using SLF4J/Log4j) instead of `printStackTrace()`
- [ ] Write unit tests for DAO classes

---

## 👤 Author

Developed as part of the **Devrise Internship Program**.

Feel free to reach out with feedback or suggestions!
