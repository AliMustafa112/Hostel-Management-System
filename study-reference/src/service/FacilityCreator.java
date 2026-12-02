package service;
import model.*;
public class FacilityCreator implements ComplaintCreator {
 public String label(){return "Facility";}
 public Complaint create(String id,String studentId,String description,String detail){return new FacilityComplaint(id,studentId,description,detail);}
 @Override public String toString(){return label();}
}
