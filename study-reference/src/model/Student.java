package model;
public class Student {
 private final String studentId; private String name, phone; private boolean active = true;
 public Student(String id,String name){this(id,name,"");}
 public Student(String id,String name,String phone){this.studentId=id;this.name=name;this.phone=phone;}
 public String getStudentId(){return studentId;} public String getName(){return name;} public String getPhone(){return phone;}
 public boolean isActive(){return active;} public void setActive(boolean active){this.active=active;}
 public void updateProfile(String phone){this.phone=phone;} public void updateProfile(String name,String phone){this.name=name;this.phone=phone;}
}
