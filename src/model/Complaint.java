package model;

public abstract class Complaint {

    private String complaintId;
    private String description;
    private String status;
    private String createdOn;

    public Complaint(String complaintId, String description, String createdOn) {
        this.complaintId = complaintId;
        this.description = description;
        this.createdOn = createdOn;
        this.status = "PENDING";
    }

    public String getComplaintId() {
        return complaintId;
    }

    public String getDescription() {
        return description;
    }

    public String getStatus() {
        return status;
    }

    public String getCreatedOn() {
        return createdOn;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean submit() {
        if (description == null || description.trim().isEmpty()) {
            return false;
        }

        System.out.println("Complaint submitted successfully.");
        return true;
    }

    public boolean updateStatus(String newStatus) {
        if (newStatus == null) {
            return false;
        }

        if (newStatus.equals("PENDING")
                || newStatus.equals("IN PROGRESS")
                || newStatus.equals("RESOLVED")) {
            status = newStatus;
            return true;
        }

        return false;
    }

    public abstract String classify();
}