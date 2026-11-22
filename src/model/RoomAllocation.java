
package model;

public class RoomAllocation {

    private String allocationId;
    private Student student;
    private Room room;
    private String allocatedOn;
    private String endDate;
    private boolean active;

    // Constructor
    public RoomAllocation(String allocationId, Student student,
                          Room room, String allocatedOn) {
        this.allocationId = allocationId;
        this.student = student;
        this.room = room;
        this.allocatedOn = allocatedOn;
        this.endDate = "Not Set";
        this.active = false;
    }

    // Getter methods
    public String getAllocationId() {
        return allocationId;
    }

    public Student getStudent() {
        return student;
    }

    public Room getRoom() {
        return room;
    }

    public String getAllocatedOn() {
        return allocatedOn;
    }

    public String getEndDate() {
        return endDate;
    }

    public boolean isActive() {
        return active;
    }

    // Setter method
    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    // Allocate the room to the student
    public boolean create() {

        if (active) {
            System.out.println("Allocation already exists.");
            return false;
        }

        if (student == null || room == null) {
            System.out.println("Student or room is missing.");
            return false;
        }

        if (!student.getStatus().equals("ACTIVE")) {
            System.out.println("Student is not eligible.");
            return false;
        }

        if (!room.isAvailable()) {
            System.out.println("Room is not available.");
            return false;
        }

        if (room.allocateSpace()) {
            active = true;
            System.out.println("Room allocated successfully.");
            return true;
        }

        return false;
    }

	public boolean cancel(String reason) {
	    if (!active) {
	        System.out.println("No active allocation found.");
	        return false;
	    }
	
	    if (reason == null || reason.trim().isEmpty()) {
	        System.out.println("Please provide a reason.");
	        return false;
	    }
	
	    if (!room.releaseSpace()) {
	        return false;
	    }
	
	    active = false;
	    endDate = "Cancelled";
	
	    System.out.println("Allocation cancelled successfully.");
	    System.out.println("Reason: " + reason);
	
	    return true;
	}

    public String getDetails() {

        return "Allocation ID: " + allocationId
                + "\nStudent: " + student.getName()
                + "\nRoom Number: " + room.getRoomNo()
                + "\nAllocated On: " + allocatedOn
                + "\nEnd Date: " + endDate
                + "\nActive: " + active;
    }
}