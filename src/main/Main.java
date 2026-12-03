package main;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import model.*;
public class Main {
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    static String today() {
        return LocalDate.now().format(DATE_FORMAT);
    }

    static Scanner input = new Scanner(System.in);
    static Student[] students = new Student[50];
    static Room[] rooms = {
        new Room("R001", "101", 2),
        new Room("R002", "102", 3),
        new Room("R003", "103", 1)
    };
    static RoomAllocation[] allocations = new RoomAllocation[50];
    static Complaint[] complaints = new Complaint[50];
    static HostelFee[] fees = new HostelFee[50];
    static int studentCount = 0;
    static int allocationCount = 0;
    static int complaintCount = 0;
    static int paymentCount = 0;
    public static void main(String[] args) {
        int choice = -1;
        while (choice != 0) {
            System.out.println("\n===== HOSTEL MANAGEMENT SYSTEM =====");
            System.out.println("1. Register Student");
            System.out.println("2. View Available Rooms");
            System.out.println("3. Allocate Room");
            System.out.println("4. Submit Complaint");
            System.out.println("5. View Complaints");
            System.out.println("6. Check Hostel Fee");
            System.out.println("7. Record Fee Payment");
            System.out.println("8. View Staff Duties");
            System.out.println("9. Cancel Room Allocation");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            if (input.hasNextInt()) {
                choice = input.nextInt();
                input.nextLine();
            } else {
                input.nextLine();
                System.out.println("Please enter a number.");
                continue;
            }
            switch (choice) {
                case 1: registerStudent(); break;
                case 2: viewRooms(); break;
                case 3: allocateRoom(); break;
                case 4: submitComplaint(); break;
                case 5: viewComplaints(); break;
                case 6: checkFee(); break;
                case 7: recordPayment(); break;
                case 8: viewStaffDuties(); break;
                case 9: cancelAllocation(); break;
                case 0: System.out.println("Goodbye!"); break;
                default: System.out.println("Invalid choice.");
            }
        }
        input.close();
    }

    static void registerStudent() {
        if (studentCount == students.length) {
            System.out.println("Student storage is full.");
            return;
        }
        System.out.print("Student name: ");
        String name = input.nextLine().trim();
        System.out.print("Phone number: ");
        String phone = input.nextLine().trim();
        if (name.isEmpty() || phone.isEmpty()) {
            System.out.println("Name and phone cannot be empty.");
            return;
        }
        String id = "ST" + String.format("%03d", studentCount + 1);
        students[studentCount] = new Student(id, name, phone);
        fees[studentCount] = new HostelFee(
                "F" + (studentCount + 1), id, 15000, LocalDate.now().plusMonths(1).format(DATE_FORMAT));
        studentCount++;
        System.out.println("Student registered. ID: " + id);
    }

    static void viewRooms() {
        System.out.println("\nAvailable Rooms:");
        boolean found = false;
        for (int i = 0; i < rooms.length; i++) {
            if (rooms[i].isAvailable()) {
                rooms[i].displayRoom();
                System.out.println();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No rooms available.");
        }
    }

    static Student findStudent(String id) {
        for (int i = 0; i < studentCount; i++) {
            if (students[i].getStudentId().equalsIgnoreCase(id)) {
                return students[i];
            }
        }
        return null;
    }

    static Room findRoom(String id) {
        for (int i = 0; i < rooms.length; i++) {
            if (rooms[i].getRoomId().equalsIgnoreCase(id)) {
                return rooms[i];
            }
        }
        return null;
    }

    static void allocateRoom() {
        if (allocationCount == allocations.length) {
            System.out.println("Allocation storage is full.");
            return;
        }
        System.out.print("Student ID: ");
        String studentId = input.nextLine().trim();
        Student student = findStudent(studentId);
        if (student == null) {
            System.out.println("Student not found.");
            return;
        }
        for (int i = 0; i < allocationCount; i++) {
            if (allocations[i].isActive()
                    && allocations[i].getStudent().getStudentId()
                    .equalsIgnoreCase(studentId)) {
                System.out.println("Student already has a room.");
                return;
            }
        }
        viewRooms();
        System.out.print("Room ID: ");
        Room room = findRoom(input.nextLine().trim());
        if (room == null) {
            System.out.println("Room not found.");
        } else if (!room.isAvailable()) {
            System.out.println("Room is not available.");
        } else {
            RoomAllocation allocation = new RoomAllocation(
                    "A" + (allocationCount + 1),
                    student, room, today());
            if (allocation.create()) {
                allocations[allocationCount] = allocation;
                allocationCount++;
                System.out.println(allocation.getDetails());
            }
        }
    }

    static void submitComplaint() {
        if (complaintCount == complaints.length) {
            System.out.println("Complaint storage is full.");
            return;
        }
        System.out.print("Student ID: ");
        String studentId = input.nextLine().trim();
        if (findStudent(studentId) == null) {
            System.out.println("Student not found.");
            return;
        }
        System.out.println("1. Facility complaint");
        System.out.println("2. Service complaint");
        System.out.print("Type: ");
        if (!input.hasNextInt()) {
            input.nextLine();
            System.out.println("Invalid type.");
            return;
        }
        int type = input.nextInt();
        input.nextLine();
        if (type != 1 && type != 2) {
            System.out.println("Invalid type.");
            return;
        }
        System.out.print("Description: ");
        String description = input.nextLine().trim();
        if (description.isEmpty()) {
            System.out.println("Description cannot be empty.");
            return;
        }
        System.out.print(type == 1 ? "Location: " : "Service name: ");
        String detail = input.nextLine().trim();
        String id = "C" + (complaintCount + 1);
        Complaint complaint;
        if (type == 1) {
            complaint = new FacilityComplaint(
                    id, description, today(), detail);
        } else {
            complaint = new ServiceComplaint(
                    id, description, today(), detail);
        }
        if (complaint.submit()) {
            complaints[complaintCount] = complaint;
            complaintCount++;
            System.out.println("Complaint ID: " + id);
        }
    }

    static void viewComplaints() {
        if (complaintCount == 0) {
            System.out.println("No complaints found.");
            return;
        }
        for (int i = 0; i < complaintCount; i++) {
            Reportable report = (Reportable) complaints[i];
            System.out.println("\n" + report.getReport());
        }
    }

    static HostelFee findFee(String studentId) {
        for (int i = 0; i < studentCount; i++) {
            if (fees[i].getStudentId().equalsIgnoreCase(studentId)) {
                return fees[i];
            }
        }
        return null;
    }

    static void checkFee() {
        System.out.print("Student ID: ");
        HostelFee fee = findFee(input.nextLine().trim());
        if (fee == null) {
            System.out.println("Fee record not found.");
            return;
        }
        fee.displayFee();
        if (fee.getAmountDue() > 0) {
            int paidPercentage = (int) (
                    fee.getAmountPaid() / fee.getAmountDue() * 100);
            System.out.println("Fee paid: " + paidPercentage + "%");
        }
    }

    static void recordPayment() {
        System.out.print("Student ID: ");
        HostelFee fee = findFee(input.nextLine().trim());
        if (fee == null) {
            System.out.println("Fee record not found.");
            return;
        }
        System.out.println("Balance: Rs. " + fee.calculateBalance());
        System.out.print("Payment amount: ");
        if (!input.hasNextDouble()) {
            input.nextLine();
            System.out.println("Invalid amount.");
            return;
        }
        double amount = input.nextDouble();
        input.nextLine();
        System.out.print("Payment method: ");
        String method = input.nextLine().trim();
        if (method.isEmpty()) {
            System.out.println("Payment method cannot be empty.");
            return;
        }
        Payment payment = new Payment(
                "P" + (paymentCount + 1),
                amount, today(), method, fee);
        if (payment.record()) {
            paymentCount++;
            System.out.println("Payment recorded successfully.");
            System.out.println(payment.receipt());
        } else {
            System.out.println("Payment failed. Check the amount.");
        }
    }

    static void cancelAllocation() {
        System.out.print("Student ID: ");
        String studentId = input.nextLine().trim();
        if (findStudent(studentId) == null) {
            System.out.println("Student not found.");
            return;
        }
        for (int i = 0; i < allocationCount; i++) {
            RoomAllocation allocation = allocations[i];
            if (allocation.isActive()
                    && allocation.getStudent().getStudentId()
                    .equalsIgnoreCase(studentId)) {
                System.out.print("Reason for cancellation: ");
                String reason = input.nextLine().trim();
                if (allocation.cancel(reason)) {
                    System.out.println("Room is now available for allocation.");
                }
                return;
            }
        }
        System.out.println("No active room allocation found.");
    }

    static void viewStaffDuties() {
        Staff[] staff = {
            new HostelAdministrator(
                    "AD001", "Ahmed", "ahmed@hostel.com", 1),
            new HostelWarden(
                    "WD001", "Usman", "usman@hostel.com", "Block A")
        };
        for (int i = 0; i < staff.length; i++) {
            staff[i].performDuty();
        }
    }
}
