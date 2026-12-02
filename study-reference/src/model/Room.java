package model;
public class Room {
 private final String roomId, roomNo; private final int capacity; private int occupancy;
 public Room(String id,String no){this(id,no,1);} public Room(String id,String no,int capacity){if(capacity<1)throw new IllegalArgumentException("Capacity must be positive.");this.roomId=id;this.roomNo=no;this.capacity=capacity;}
 public String getRoomId(){return roomId;} public String getRoomNo(){return roomNo;} public int getCapacity(){return capacity;} public int getOccupancy(){return occupancy;}
 public boolean isAvailable(){return occupancy<capacity;} public void occupy(){if(!isAvailable())throw new IllegalArgumentException("Room is full.");occupancy++;}
 public void releaseSpace(){if(occupancy>0)occupancy--;}
}
