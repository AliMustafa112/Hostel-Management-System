# Hostel Management System — AI-assisted study reference

This folder contains the AI-assisted reconstructed Java Swing reference from the supplied study ZIP. It is not a verified line-by-line refactoring of Assignment 4, and it must not be represented as independently authored coursework. Use it only in accordance with the instructor's rules. The original console application and history are preserved on main.

## Run (JDK 17+)

From the study-reference directory on macOS or Linux:

```sh
mkdir -p out
javac -d out src/model/*.java src/service/*.java src/ui/*.java src/main/*.java
java -cp out main.Main
```

## Packages
- main: Main, application startup.
- model: Student, Room, RoomAllocation, Complaint, FacilityComplaint, ServiceComplaint, SecurityComplaint, Reportable, HostelFee, Payment, Staff, HostelAdministrator, HostelWarden.
- service: StudentStore, MemoryStudentStore, StudentService, AllocationService, ComplaintService, ComplaintCreator, FacilityCreator, ServiceCreator, SecurityCreator, FeeService.
- ui: HostelWindow, five Swing tabs.

## SOLID concepts
- SRP: GUI delegates operations to services.
- OCP: ComplaintService accepts ComplaintCreator implementations, including SecurityCreator.
- DIP: StudentService receives a StudentStore through its constructor.

## Test

```sh
javac -cp out -d out tests/ServiceTest.java tests/GuiTest.java
java -cp out ServiceTest
mkdir -p evidence
java -cp out GuiTest
```

The GUI test requires a graphical display and generates screenshots using sample data. The original local ZIP includes screenshots and a draft report; those binary files are not part of this code-only upload. No demo video is included. The prototype uses in-memory data and lacks authentication and role permissions.

