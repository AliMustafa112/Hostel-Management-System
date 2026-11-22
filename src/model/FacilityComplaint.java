package model;

public class FacilityComplaint extends Complaint implements Reportable {

    private String location;
    private String facilityType;
    private boolean urgent;

    public FacilityComplaint(String complaintId, String description,
                             String createdOn, String location) {
        super(complaintId, description, createdOn);
        this.location = location;
        this.facilityType = "General";
        this.urgent = false;
    }

    public String getLocation() {
        return location;
    }

    public String getFacilityType() {
        return facilityType;
    }

    public boolean isUrgent() {
        return urgent;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setFacilityType(String facilityType) {
        this.facilityType = facilityType;
    }

    public void setUrgent(boolean urgent) {
        this.urgent = urgent;
    }

    @Override
    public String classify() {
        return "Facility Complaint";
    }

    @Override
    public String getReport() {
        return "Complaint ID: " + getComplaintId()
                + "\nType: " + classify()
                + "\nDescription: " + getDescription()
                + "\nLocation: " + location
                + "\nStatus: " + getStatus();
    }
}