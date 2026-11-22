package model;

public class ServiceComplaint extends Complaint implements Reportable {

    private String serviceName;
    private String department;
    private int priority;

    public ServiceComplaint(String complaintId, String description,
                            String createdOn, String serviceName) {
        super(complaintId, description, createdOn);
        this.serviceName = serviceName;
        this.department = "Hostel Services";
        this.priority = 1;
    }

    public String getServiceName() {
        return serviceName;
    }

    public String getDepartment() {
        return department;
    }

    public int getPriority() {
        return priority;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setPriority(int priority) {
        if (priority >= 1 && priority <= 3) {
            this.priority = priority;
        }
    }

    @Override
    public String classify() {
        return "Service Complaint";
    }

    @Override
    public String getReport() {
        return "Complaint ID: " + getComplaintId()
                + "\nType: " + classify()
                + "\nDescription: " + getDescription()
                + "\nService: " + serviceName
                + "\nStatus: " + getStatus();
    }
}