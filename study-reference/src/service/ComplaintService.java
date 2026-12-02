package service;
import model.Complaint;
import java.util.ArrayList;
public class ComplaintService {
 private final StudentService students; private final ArrayList<Complaint> complaints=new ArrayList<>();
 public ComplaintService(StudentService students){this.students=students;}
 // OCP: a new creator can be passed without changing this method.
 public Complaint submitComplaint(String studentId,ComplaintCreator creator,String description,String detail){String id=students.activeStudent(studentId).getStudentId();StudentService.require(description,"Description");StudentService.require(detail,"Location / service detail");if(creator==null)throw new IllegalArgumentException("Choose a complaint category.");Complaint c=creator.create("C"+(complaints.size()+1),id,description.trim(),detail.trim());complaints.add(c);return c;}
 public Complaint[] all(){return complaints.toArray(new Complaint[0]);}
 public void advance(String id){for(Complaint c:complaints)if(c.getComplaintId().equalsIgnoreCase(id.trim())){String s=c.getStatus();if(s.equals("Pending"))c.updateStatus("In Progress");else if(s.equals("In Progress"))c.updateStatus("Resolved");else if(s.equals("Resolved"))c.updateStatus("Closed");else throw new IllegalArgumentException("Complaint already closed.");return;}throw new IllegalArgumentException("Complaint not found.");}
}
