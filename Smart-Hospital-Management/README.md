# Smart Hospital Appointment Management System

A console-based Java application that lets hospital staff view doctors, search patients, book and cancel appointments, and generate hospital reports (including an asynchronous report).

Built with **Core Java only** (Java 17+), with no external libraries.

## Features

### Module 1: Doctor & Patient Management
- Display all doctors
- Search doctors by specialization
- Search patient by Patient ID
- Filter doctors with fee above Rs.600
- Sort doctors by consultation fee
- Predefined data stored using `List.of()` and `Map.of()`

### Module 2: Appointment Booking & Management
- Book an appointment using Patient ID and Doctor ID
- Consultation fee calculated automatically
- Search an appointment by Appointment ID
- Display all appointments and today's appointments
- Cancel an appointment
- Duplicate booking prevention (same doctor, same date, same time)
- Invalid Patient and Doctor IDs handled using `Optional`

### Module 3: Analytics & Async Report
- Total, booked and cancelled appointment counts
- Total revenue from booked appointments
- Doctor with the highest number of appointments
- Appointments grouped by doctor
- Asynchronous report using two parallel tasks (statistics and revenue)

## Java Concepts Used

| Area | Concepts |
|------|----------|
| Data modelling | Records, Enum, Sealed Interface |
| Functional programming | Lambda, Predicate, Function, Consumer, Supplier, Method References |
| Collections and streams | Stream API, Collectors (`groupingBy`, `counting`, `toMap`, `joining`), `List.of()`, `Map.of()` |
| Null safety | `Optional` |
| Date and time | `LocalDate`, `LocalTime`, `DateTimeFormatter` |
| Modern syntax | Switch Expressions, Pattern Matching, Text Blocks, `var` |
| Strings | `strip()`, `isBlank()` |
| Concurrency | `Callable`, `Future`, `ExecutorService`, `CompletableFuture` (`thenApply`, `thenAccept`) |

## Project Structure

```
Smart-Hospital-Management/
 ├── src/
 │    └── Main.java      (Main class + all supporting classes)
 ├── README.md
 └── .gitignore
```

`Main.java` contains the `Main` class at the top, followed by: `Doctor`, `Patient`, `Appointment`, `AppointmentStatus`, `BookingResult`, `HospitalData`, `DoctorService`, `AppointmentService` and `ReportService`.

## How to Run

**Requirements:** JDK 17 or higher.

```bash
cd src
javac Main.java
java Main
```

## Predefined Data

**Doctors**

| ID | Name | Specialization | Fee |
|----|------|----------------|-----|
| 101 | Dr. Amit | Cardiologist | 800 |
| 102 | Dr. Priya | Dermatologist | 600 |
| 103 | Dr. Rahul | Neurologist | 1000 |
| 104 | Dr. Neha | Dentist | 500 |
| 105 | Dr. Karan | Orthopedic | 700 |

**Patients**

| ID | Name |
|----|------|
| 201 | Rahul |
| 202 | Sneha |
| 203 | Vikram |
| 204 | Anjali |
| 205 | Rohan |

## Menu

```
1. Display All Doctors
2. Search Doctor By Specialization
3. Search Patient By ID
4. Book Appointment
5. Display All Appointments
6. Search Appointment By ID
7. Cancel Appointment
8. Display Today's Appointments
9. Generate Hospital Report
10. Generate Async Report
11. Exit
```

Option 1 also offers a sub-menu for doctors with fee above Rs.600 and doctors sorted by fee.

## Sample Run

**Booking an appointment**

```
Enter Patient ID: 201
Enter Doctor ID: 101
Enter Date (yyyy-MM-dd): 2026-12-10
Enter Time (HH:mm): 10:30
========== CONFIRMATION ==========
Appointment ID  : 5001
Patient Name    : Rahul
Doctor Name     : Dr. Amit
Appointment     : 10-12-2026
Time            : 10:30 AM
Consultation Fee: Rs.800
Status          : BOOKED
Appointment booked successfully!
```

**Hospital report**

```
========== HOSPITAL REPORT ==========
Total Appointments  : 3
Booked Appointments : 2
Cancelled           : 1
Total Revenue       : Rs.1400
...
```

## Design Notes

- Records are immutable, so cancelling an appointment replaces it with a new record whose status is `CANCELLED`.
- A cancelled appointment frees its time slot for another booking.
- Booking results use a sealed interface (`Success` / `Failure`), so the compiler checks that every outcome is handled.
- All report values are calculated dynamically from the appointment list.
- Date format: `yyyy-MM-dd`. Time format: 24-hour `HH:mm`.

## Author
Kapil Yadav
Github Link: https://github.com/KapilYadav11/HCLTech-training/tree/main/Smart-Hospital-Management202