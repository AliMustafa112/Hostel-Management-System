package service;
import model.*;
public class SecurityCreator implements ComplaintCreator {
 public String label(){return "Security";}
 public Complaint create(String id,String studentId,String description,String detail){return new SecurityComplaint(id,studentId,description,detail);}
 @Override public String toString(){return label();}
}
