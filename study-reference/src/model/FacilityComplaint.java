package model;
public class FacilityComplaint extends Complaint {
 public FacilityComplaint(String id,String student,String description,String detail){super(id,student,description,detail);}
 @Override public String classify(){return "Facility";}
}
