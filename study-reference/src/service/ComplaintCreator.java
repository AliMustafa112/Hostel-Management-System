package service;
import model.Complaint;
public interface ComplaintCreator { String label(); Complaint create(String id,String studentId,String description,String detail); }
