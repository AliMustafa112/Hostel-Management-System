# Hostel Management System

**Software Design and Analysis – Assignment 4**

**Student:** Ali Mustafa  
**Registration No.:** 22P-9225

## About the project

This is a console-based Hostel Management System developed in Java. It continues the design work from my previous Software Design and Analysis assignments. The program lets hostel staff register students, check room availability, allocate rooms, manage complaints, and record hostel fee payments.

## Features

- Register students and generate student IDs
- View available hostel rooms and their occupancy
- Allocate rooms to registered students
- Cancel room allocations and release occupied space
- Submit and view facility or service complaints
- Check student fee balances
- Record payments and reject invalid amounts
- Display the duties of hostel staff

## Java classes

The project uses two packages: `main` and `model`.

| Class or interface | Purpose |
| --- | --- |
| `Main` | Runs the interactive console menu |
| `Student` | Stores student details |
| `Room` | Keeps room details and availability |
| `RoomAllocation` | Connects a student with an allocated room |
| `Staff` | Abstract parent class for hostel staff |
| `HostelAdministrator` | Handles student registration and room allocation |
| `HostelWarden` | Handles hostel supervision and occupancy checks |
| `Complaint` | Abstract parent class for complaints |
| `FacilityComplaint` | Represents complaints about hostel facilities |
| `ServiceComplaint` | Represents complaints about hostel services |
| `Reportable` | Interface for displaying complaint reports |
| `HostelFee` | Stores fee details and calculates balances |
| `Payment` | Validates and records hostel fee payments |

## Concepts used

The project demonstrates classes and objects, encapsulation, constructors, constructor and method overloading, inheritance, abstract classes, interfaces, method overriding, runtime polymorphism, arrays, object references, decision structures, and console input.

## How to run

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

- `src/`: the console application described above.
- `tests/`: console model regression tests and a scripted menu session.
- `study-reference/`: a separate AI-assisted Swing study reference with services
  and tests. See [the reference notes](study-reference/README.md) for its scope.

Compile these applications separately because they use the same package and class
names. Eclipse currently includes only the root `src` directory.

## Notes

This is a basic console application created for coursework. Records are stored in arrays while the program is running and are not saved after exiting. The rooms and hostel fee amount are set in the source code for demonstration purposes. New allocations, complaints, and payments use the computer's current date; fees are due one calendar month after registration.
