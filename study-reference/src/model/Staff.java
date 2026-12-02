package model;
public abstract class Staff {
 private final String staffId,name,email;
 public Staff(String id,String name,String email){this.staffId=id;this.name=name;this.email=email;}
 public String getStaffId(){return staffId;} public String getName(){return name;} public String getEmail(){return email;} public abstract String performDuty();
}
