package model;

public abstract class Staff {

    private String staffId;
    private String name;
    private String email;
    private boolean active;

    public Staff(String staffId, String name, String email) {
        this.staffId = staffId;
        this.name = name;
        this.email = email;
        this.active = true;
    }

    public String getStaffId() {
        return staffId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public boolean isActive() {
        return active;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public boolean login(String user, String pass) {
        return active && user != null && pass != null
                && user.equals(staffId) && pass.length() > 0;
    }

    public String viewDashboard() {
        return "Dashboard opened for " + name;
    }

    public abstract boolean performDuty();
}