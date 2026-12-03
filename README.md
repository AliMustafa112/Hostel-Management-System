# Hostel Management System

**Software Design and Analysis – Hostel Management Project**

**Student:** Ali Mustafa  
**Registration No.:** 22P-9225

## About the project

This Java project includes a console application in `src/` and a Swing desktop GUI in `study-reference/src/`. Hostel staff can register students, check room availability, allocate rooms, manage complaints, and record hostel fee payments. The GUI has five tabs: Students, Rooms & allocation, Complaints, Fees, and Staff duties.

The Swing version is an AI-assisted study reference. See [the reference notes](study-reference/README.md) for its origin and scope.

## Features

- Register students and generate student IDs
- View available hostel rooms and their occupancy
- Allocate rooms to registered students
- Cancel room allocations and release occupied space
- Submit and view facility or service complaints
- Check student fee balances
- Record payments and reject invalid amounts
- Display the duties of hostel staff

## Packages and classes

The Swing application uses four packages under `study-reference/src/`:

| Package | Classes and interfaces | Responsibility |
| --- | --- | --- |
| `main` | `Main` | Creates services, sample records, and the Swing window |
| `model` | `Student`, `Room`, `RoomAllocation`, `HostelFee`, `Payment` | Student, room, allocation, and payment records |
| `model` | `Complaint`, `FacilityComplaint`, `ServiceComplaint`, `SecurityComplaint`, `Reportable` (interface) | Complaint categories and reports |
| `model` | `Staff`, `HostelAdministrator`, `HostelWarden` | Staff roles and duties |
| `service` | `StudentStore` (interface), `MemoryStudentStore`, `StudentService` | Student storage, registration, and lookup |
| `service` | `AllocationService`, `ComplaintService`, `FeeService` | Allocation, complaint, and fee operations |
| `service` | `ComplaintCreator` (interface), `FacilityCreator`, `ServiceCreator`, `SecurityCreator` | Creates complaints by category |
| `ui` | `HostelWindow` | Swing forms, action buttons, and record displays |

The console application uses `main.Main` and the same model class names except
`SecurityComplaint`. It has no `service` or `ui` package. The two applications
have separate implementations and must be compiled separately.

## SOLID summary

- **Single Responsibility (SRP):** `HostelWindow` handles presentation while
  `StudentService`, `AllocationService`, `ComplaintService`, and `FeeService`
  handle their respective operations.
- **Open/Closed (OCP):** `ComplaintService` accepts a `ComplaintCreator`.
  `SecurityCreator` adds a complaint category without changing the submission method.
- **Liskov Substitution (LSP):** Facility, service, and security complaints can be
  used through `Complaint`; administrator and warden objects through `Staff`.
- **Interface Segregation (ISP):** `Reportable` exposes only `getReport()`;
  `StudentStore` focuses on student storage operations.
- **Dependency Inversion (DIP):** `StudentService` receives the `StudentStore`
  interface through its constructor; startup supplies `MemoryStudentStore`.

## Concepts used

The project demonstrates classes and objects, encapsulation, constructors, constructor and method overloading, inheritance, abstract classes, interfaces, method overriding, runtime polymorphism, arrays, object references, decision structures, and console input.

## How to run the GUI

Install **JDK 17 or newer** and use a desktop session with a graphical display.
From the repository root on Linux or macOS:

```bash
mkdir -p study-reference/out
javac -d study-reference/out study-reference/src/model/*.java study-reference/src/service/*.java study-reference/src/ui/*.java study-reference/src/main/*.java
java -cp study-reference/out main.Main
```

The window opens with three sample students and three rooms. Select a tab to
register a student, allocate a room, submit a complaint, or record a payment.

For Eclipse, create a separate Java project with JDK 17+, import the contents of
`study-reference/src/` into its source folder, then run `main.Main` as a Java
Application. The existing repository Eclipse project points to the console
`src/` directory. Keep the GUI sources in their own project to avoid duplicate
class names.

## GUI screenshots

These screenshots use sample records and are embedded from the repository's
`imgs/` folder.

### Student registration and lookup

![Students tab showing three registered students](imgs/01_students.png)

### Room allocation

![Rooms tab showing ST001 allocated to room R003 and its updated occupancy](imgs/05_allocate_result.png)

### Complaint management

![Complaints tab showing a pending facility complaint for a broken fan](imgs/09_complaints.png)

### Fee payment

![Fees tab showing a PKR 5000 payment and a PKR 10000 remaining balance](imgs/12_payment_result.png)

## How to run the console application

### In Eclipse

1. Open Eclipse IDE for Java Developers.
2. Select **File > Import > General > Existing Projects into Workspace**.
3. Select the `HostelManagementSystem` project folder.
4. Finish the import.
5. Open `src/main/Main.java`.
6. Click **Run** or select **Run As > Java Application**.
7. Enter a number from the console menu to use the system.

### From the terminal

Run these commands from the project's root folder:

```bash
mkdir -p out
javac -d out src/model/*.java src/main/Main.java
java -cp out main.Main
```

A JDK 17 or newer is required. If Java is not on your PATH, set `JAVA_HOME`
to your JDK directory and use `$JAVA_HOME/bin/javac` and `$JAVA_HOME/bin/java`.

## Verify the project

From the project root, run:

```bash
bash scripts/verify.sh
```

The script compiles both applications separately, runs console payment and room
regression tests, exercises a complete console session, and runs the Swing
reference's service tests. It uses temporary build folders and removes them when
finished. It accepts `JAVA_HOME` and checks Java 17 source compatibility.
The reference's GUI screenshot test must be run separately with a graphical
display; see [its instructions](study-reference/README.md).

## Project layout

- `src/`: the console application.
- `tests/`: console model regression tests and a scripted menu session.
- `imgs/`: GUI screenshots used in this README.
- `study-reference/`: a separate AI-assisted Swing study reference with services
  and tests. See [the reference notes](study-reference/README.md) for its scope.

Compile these applications separately because they use the same package and class
names. Eclipse currently includes only the root `src` directory.

## Notes

Both applications store records in memory and do not save them after exiting. The console version uses arrays; the Swing services use in-memory stores. The GUI is a prototype without authentication or role permissions. The rooms and hostel fee amount are set in the source code for demonstration purposes. New allocations, complaints, and payments use the computer's current date; fees are due one calendar month after registration.
