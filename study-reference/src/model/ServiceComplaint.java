package model;
public class ServiceComplaint extends Complaint {
 public ServiceComplaint(String id,String student,String description,String detail){super(id,student,description,detail);}
 @Override public String classify(){return "Service";}
}
