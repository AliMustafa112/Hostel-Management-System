
package model;

public class Student {

    private String studentId;
    private String name;
    private String phone;
    private String status;

    public Student(String studentId, String name, String phone) {
        this.studentId = studentId;
        this.name = name;
        this.phone = phone;
        this.status = "ACTIVE";
    }

    public Student(String studentId, String name) {
        this(studentId, name, "Not Provided");
    }

    public String getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public String getStatus() {
        return status;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public boolean updateProfile(String phone) {
        if (phone == null || phone.length() == 0) {
            return false;
        }

        this.phone = phone;
        return true;
    }

    public boolean updateProfile(String name, String phone) {
        if (name == null || name.length() == 0 ||
            phone == null || phone.length() == 0) {
            return false;
        }

        this.name = name;
        this.phone = phone;
        return true;
    }

    public String viewRoomStatus() {
        return "Room allocation information is not available yet.";
    }

    public void displayStudent() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("Phone: " + phone);
        System.out.println("Status: " + status);
    }
}