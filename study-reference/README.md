# Hostel Management System

**Software Design and Analysis — Assignment 5**

**Name:** Ali Mustafa

**Registration number:** 22P-9225

## About

This folder contains the Java Swing version of the Hostel Management System.
It has screens for student registration, room allocation, complaints, hostel
fees, and staff duties. Records stay in memory while the program is running
and are cleared when it closes.

The console version from Assignment 4 is in the repository's root `src/`
folder. This folder has its own `src/` directory for the GUI version.

## Features

- Register students and find them by student ID.
- View room availability, allocate a room, and cancel an allocation.
- Submit facility, service, or security complaints and update their status.
- Check fee balances and record payments by cash or bank transfer.
- View administrator and warden duties.
- Show validation messages for missing fields, invalid payments, and full rooms.

The program starts with three sample students and three rooms for testing.

## Packages and classes

| Package | Classes and interfaces | Purpose |
| --- | --- | --- |
| `main` | `Main` | Sets up sample data and services, then opens the GUI |
| `model` | `Student`, `Room`, `RoomAllocation` | Student details, room capacity, and allocation records |
| `model` | `HostelFee`, `Payment` | Fee balances and payment receipts |
| `model` | `Complaint`, `FacilityComplaint`, `ServiceComplaint`, `SecurityComplaint`, `Reportable` (interface) | Complaint records, categories, and reports |
| `model` | `Staff`, `HostelAdministrator`, `HostelWarden` | Staff roles and duties |
| `service` | `StudentStore` (interface), `MemoryStudentStore`, `StudentService` | Student storage, registration, and lookup |
| `service` | `AllocationService`, `ComplaintService`, `FeeService` | Room, complaint, and payment operations |
| `service` | `ComplaintCreator` (interface), `FacilityCreator`, `ServiceCreator`, `SecurityCreator` | Creates each category of complaint |
| `ui` | `HostelWindow` | Main Swing window with five tabs |

## How to run the GUI

Use JDK 17 or newer and a desktop session with a graphical display.

### From a terminal

Open a terminal in this `study-reference` folder and run:

```sh
mkdir -p out
javac -d out src/model/*.java src/service/*.java src/ui/*.java src/main/*.java
java -cp out main.Main
```

If the terminal is at the repository root, run `cd study-reference` first.
If Java is not on your PATH, set `JAVA_HOME` to your JDK directory and use
`"$JAVA_HOME/bin/javac"` and `"$JAVA_HOME/bin/java"` for the commands above.

### In Eclipse

1. Create a separate Java project using JDK 17 or newer.
2. Import the contents of this folder's `src/` directory into the new project's source folder.
3. Open `main/Main.java` and select **Run As > Java Application**.

Keep this project's sources separate from the root console sources because
both versions use some of the same package and class names. The existing
repository Eclipse project runs the console version.

## SOLID summary

The main examples in this version are SRP, OCP, and DIP:

- **SRP:** The console `Main` handles input and operations together in methods
  such as `registerStudent()`, `allocateRoom()`, and `recordPayment()`.
  In the GUI version, `HostelWindow` collects input and displays results,
  while the service classes handle these operations.
- **OCP:** The console `Main.submitComplaint()` selects the complaint class
  using an `if/else`. The GUI version passes a `ComplaintCreator` to
  `ComplaintService.submitComplaint()`. `SecurityComplaint` and
  `SecurityCreator` provide another category using the same submission method.
  Available creators are supplied when the window is created.
- **DIP:** The console `Main` stores students directly in an array.
  `StudentService` instead receives a `StudentStore` through its constructor.
  `Main` supplies `MemoryStudentStore`, so student operations depend on the
  storage interface.

LSP and ISP are not claimed as separate refactorings here. There is no
identified child-class substitution problem or large interface that needed
splitting. The report still needs to explain these choices and show the
before-and-after code for the three selected principles.

## GUI screenshots

### Students

The Students tab shows registered students and provides registration and search fields.

![Student registration and lookup](../imgs/01_students.png)

### Rooms and allocation

Student ST001 has been allocated to R003, and the room occupancy is updated.

![Room allocation result](../imgs/05_allocate_result.png)

### Complaints

A facility complaint about a broken fan is listed with a Pending status.

![Complaint submission result](../imgs/09_complaints.png)

### Fees

A payment of PKR 5,000 leaves a balance of PKR 10,000 for ST001.

![Fee balance and payment receipt](../imgs/12_payment_result.png)

## Tests

After compiling the application, run the service tests from this folder:

```sh
javac -cp out -d out tests/ServiceTest.java tests/GuiTest.java
java -cp out ServiceTest
```

To run the GUI test and save screenshots, use a graphical desktop session:

```sh
mkdir -p evidence
java -cp out GuiTest
```

The GUI test opens the window and checks allocation, a full-room error,
complaint submission, and payment. It saves screenshots in `evidence/`.
To check both the console and GUI service code from the repository root, run
`bash scripts/verify.sh`.

## Notes

This is an in-memory prototype without login or role permissions. The GUI
version was developed with AI assistance, as recorded in the Git history.
