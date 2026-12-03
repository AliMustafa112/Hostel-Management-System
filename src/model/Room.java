
package model;

public class Room {

    private String roomId;
    private String roomNo;
    private int capacity;
    private int occupancy;
    private String status;

    public Room(String roomId, String roomNo, int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Room capacity must be positive.");
        }
        this.roomId = roomId;
        this.roomNo = roomNo;
        this.capacity = capacity;
        this.occupancy = 0;
        this.status = "AVAILABLE";
    }

    public Room(String roomId, String roomNo) {
        this(roomId, roomNo, 2);
    }

    public String getRoomId() {
        return roomId;
    }

    public String getRoomNo() {
        return roomNo;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getOccupancy() {
        return occupancy;
    }

    public String getStatus() {
        return status;
    }

    public void setRoomNo(String roomNo) {
        this.roomNo = roomNo;
    }

    public void setCapacity(int capacity) {
        if (capacity > 0 && capacity >= occupancy) {
            this.capacity = capacity;
            if (!status.equals("MAINTENANCE")) {
                status = occupancy == capacity ? "OCCUPIED" : "AVAILABLE";
            }
        }
    }

    public boolean isAvailable() {
        return status.equals("AVAILABLE")
                && occupancy < capacity;
    }

    public boolean updateStatus(String newStatus) {
        if (newStatus == null) {
            return false;
        }

        if (newStatus.equals("AVAILABLE")
                || newStatus.equals("OCCUPIED")
                || newStatus.equals("MAINTENANCE")) {
            if (newStatus.equals("AVAILABLE") && occupancy >= capacity) {
                return false;
            }
            status = newStatus;
            return true;
        }

        return false;
    }

    public int getOccupancyCount() {
        return occupancy;
    }

    public boolean allocateSpace() {
        if (isAvailable()) {
            occupancy++;

            if (occupancy == capacity) {
                status = "OCCUPIED";
            }

            return true;
        }

        return false;
    }
    

	public boolean releaseSpace() {
	    if (occupancy <= 0) {
	        return false;
	    }
	
	    occupancy--;
	
	    if (status.equals("OCCUPIED")) {
	        status = "AVAILABLE";
	    }
	
	    return true;
	}

    
    public void displayRoom() {
        System.out.println("Room ID: " + roomId);
        System.out.println("Room Number: " + roomNo);
        System.out.println("Capacity: " + capacity);
        System.out.println("Occupancy: " + occupancy);
        System.out.println("Status: " + status);
    }
}
