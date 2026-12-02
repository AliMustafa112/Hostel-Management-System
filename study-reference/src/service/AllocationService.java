package service;
import model.*;
import java.util.ArrayList;
public class AllocationService {
 private final StudentService students; private final Room[] rooms; private final ArrayList<RoomAllocation> allocations=new ArrayList<>();
 public AllocationService(StudentService students,Room[] rooms){this.students=students;this.rooms=rooms.clone();}
 public Room[] rooms(){return rooms.clone();} public RoomAllocation[] allocations(){return allocations.toArray(new RoomAllocation[0]);}
 public RoomAllocation allocateRoom(String studentId,String roomId){Student s=students.activeStudent(studentId);for(RoomAllocation a:allocations)if(a.isActive()&&a.getStudent()==s)throw new IllegalArgumentException("Student already has a room.");StudentService.require(roomId,"Room ID");for(Room r:rooms)if(r.getRoomId().equalsIgnoreCase(roomId.trim())){if(!r.isAvailable())throw new IllegalArgumentException("Room is full.");RoomAllocation a=new RoomAllocation("A"+(allocations.size()+1),s,r);a.create();allocations.add(a);return a;}throw new IllegalArgumentException("Room not found.");}
 public void cancelAllocation(String studentId,String reason){Student s=students.findStudent(studentId);StudentService.require(reason,"Reason");for(RoomAllocation a:allocations)if(a.isActive()&&a.getStudent()==s){a.cancel(reason.trim());return;}throw new IllegalArgumentException("No active allocation.");}
}
