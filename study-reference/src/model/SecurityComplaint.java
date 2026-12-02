package model;
public class SecurityComplaint extends Complaint {
 public SecurityComplaint(String id,String student,String description,String detail){super(id,student,description,detail);}
 @Override public String classify(){return "Security";}
}
