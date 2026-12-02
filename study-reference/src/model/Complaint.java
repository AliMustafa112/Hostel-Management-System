package model;
public abstract class Complaint implements Reportable {
 private final String complaintId, studentId, description, detail; private String status="Pending";
 public Complaint(String id,String studentId,String description,String detail){this.complaintId=id;this.studentId=studentId;this.description=description;this.detail=detail;}
 public String getComplaintId(){return complaintId;} public String getStudentId(){return studentId;} public String getDescription(){return description;} public String getDetail(){return detail;} public String getStatus(){return status;}
 public void updateStatus(String status){this.status=status;} public abstract String classify();
 public String getReport(){return complaintId+" | "+studentId+" | "+classify()+" | "+description+" | "+detail+" | "+status;}
}
