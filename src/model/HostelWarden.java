package model;

public class HostelWarden extends Staff {

    private String blockName;
    private String shift;
    private String contactNo;
    private String assignedHostel;

    public HostelWarden(String staffId, String name, String email,
                        String blockName) {
        super(staffId, name, email);
        this.blockName = blockName;
        this.shift = "Morning";
        this.contactNo = "Not Provided";
        this.assignedHostel = "Main Hostel";
    }

    public String getBlockName() {
        return blockName;
    }

    public String getShift() {
        return shift;
    }

    public String getContactNo() {
        return contactNo;
    }

    public String getAssignedHostel() {
        return assignedHostel;
    }

    public void setBlockName(String blockName) {
        this.blockName = blockName;
    }

    public void setShift(String shift) {
        this.shift = shift;
    }

    public void setContactNo(String contactNo) {
        this.contactNo = contactNo;
    }

    public void setAssignedHostel(String assignedHostel) {
        this.assignedHostel = assignedHostel;
    }

    public int checkOccupancy(Room[] rooms) {
        int total = 0;

        for (int i = 0; i < rooms.length; i++) {
            total = total + rooms[i].getOccupancy();
        }

        return total;
    }

    @Override
    public String viewDashboard() {
        return super.viewDashboard() + " - Warden";
    }

    @Override
    public boolean performDuty() {
        System.out.println(getName() + " supervises hostel rooms and residents.");
        return true;
    }
}
