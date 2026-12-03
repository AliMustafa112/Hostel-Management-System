package model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class HostelAdministrator extends Staff {

    private int adminLevel;
    private String username;
    private String permissions;

    public HostelAdministrator(String staffId, String name,
                               String email, int adminLevel) {
        super(staffId, name, email);
        this.adminLevel = adminLevel;
        this.username = staffId;
        this.permissions = "Student and Room Management";
    }

    public int getAdminLevel() {
        return adminLevel;
    }

    public String getUsername() {
        return username;
    }

    public String getPermissions() {
        return permissions;
    }

    public void setAdminLevel(int adminLevel) {
        this.adminLevel = adminLevel;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPermissions(String permissions) {
        this.permissions = permissions;
    }

    public boolean registerStudent(Student student) {
        if (student != null && student.getStatus().equals("ACTIVE")) {
            System.out.println("Student registered: " + student.getName());
            return true;
        }

        return false;
    }

    public RoomAllocation allocateRoom(Student student, Room room) {
        RoomAllocation allocation = new RoomAllocation(
                "A001", student, room,
                LocalDate.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy")));

        if (allocation.create()) {
            return allocation;
        }

        return null;
    }

    @Override
    public String viewDashboard() {
        return super.viewDashboard() + " - Administrator";
    }

    @Override
    public boolean performDuty() {
        System.out.println(getName() + " manages students and room allocations.");
        return true;
    }
}