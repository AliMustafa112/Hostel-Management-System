package main;

import model.*;

public class Main {

    public static void main(String[] args) {

        System.out.println("===== HOSTEL MANAGEMENT SYSTEM =====");

        HostelAdministrator admin = new HostelAdministrator(
                "AD001", "Ahmed", "ahmed@hostel.com", 1);

        HostelWarden warden = new HostelWarden(
                "WD001", "Usman", "usman@hostel.com", "Block A");

        Student student = new Student(
                "ST001", "Ali", "03001234567");

        Room room1 = new Room("R001", "101", 2);
        Room room2 = new Room("R002", "102", 3);

        System.out.println("\n===== STUDENT REGISTRATION =====");
        admin.registerStudent(student);

        System.out.println("\n===== AVAILABLE ROOMS =====");

        Room[] rooms = {room1, room2};

        for (int i = 0; i < rooms.length; i++) {
            if (rooms[i].isAvailable()) {
                rooms[i].displayRoom();
                System.out.println();
            }
        }

        System.out.println("\n===== ROOM ALLOCATION =====");

        RoomAllocation allocation = admin.allocateRoom(student, room1);

        if (allocation != null) {
            System.out.println(allocation.getDetails());
        }

        System.out.println("\n===== STAFF DUTIES =====");

        Staff[] staff = {admin, warden};

        for (int i = 0; i < staff.length; i++) {
            staff[i].performDuty();
        }

        System.out.println("\n===== TOTAL OCCUPANCY =====");
        System.out.println("Occupied spaces: " + warden.checkOccupancy(rooms));

        System.out.println("\n===== COMPLAINT MANAGEMENT =====");

        FacilityComplaint complaint1 = new FacilityComplaint(
                "C001", "Fan is not working", "22-11-2026", "Room 101");

        ServiceComplaint complaint2 = new ServiceComplaint(
                "C002", "Laundry is delayed", "22-11-2026", "Laundry");

        Complaint[] complaints = {complaint1, complaint2};

        for (int i = 0; i < complaints.length; i++) {
            complaints[i].submit();
        }

        complaint1.updateStatus("IN PROGRESS");

        Reportable[] reports = {complaint1, complaint2};

        for (int i = 0; i < reports.length; i++) {
            System.out.println("\n" + reports[i].getReport());
        }

        System.out.println("\n===== HOSTEL FEE MANAGEMENT =====");

        HostelFee fee = new HostelFee(
                "F001", "ST001", 15000, "30-11-2026");

        fee.displayFee();

        Payment payment = new Payment(
                "P001", 5000, "22-11-2026", "Cash", fee);

        if (payment.record()) {
            System.out.println("\nPayment recorded successfully.");
            System.out.println(payment.receipt());
        }

        System.out.println("\n===== UPDATED FEE DETAILS =====");
        fee.displayFee();

        System.out.println("\n===== PROGRAM FINISHED =====");
    }
}