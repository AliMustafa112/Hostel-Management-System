package service;
import model.*;
public class ServiceCreator implements ComplaintCreator {
 public String label(){return "Service";}
 public Complaint create(String id,String studentId,String description,String detail){return new ServiceComplaint(id,studentId,description,detail);}
 @Override public String toString(){return label();}
}
