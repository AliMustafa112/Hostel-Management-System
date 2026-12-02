package model;
public class RoomAllocation {
 private final String allocationId; private final Student student; private final Room room; private boolean active; private String cancellationReason="";
 public RoomAllocation(String id,Student student,Room room){this.allocationId=id;this.student=student;this.room=room;}
 public void create(){if(active)throw new IllegalArgumentException("Allocation already active.");room.occupy();active=true;}
 public void cancel(String reason){if(!active)throw new IllegalArgumentException("No active allocation.");room.releaseSpace();active=false;cancellationReason=reason;}
 public String getAllocationId(){return allocationId;} public Student getStudent(){return student;} public Room getRoom(){return room;} public boolean isActive(){return active;} public String getCancellationReason(){return cancellationReason;}
}
