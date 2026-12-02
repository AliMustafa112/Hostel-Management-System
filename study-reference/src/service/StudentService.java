package service;
import model.Student;
public class StudentService {
 private final StudentStore store;
 // DIP: the caller supplies the storage implementation.
 public StudentService(StudentStore store){this.store=store;}
 public Student registerStudent(String name,String phone){require(name,"Name");require(phone,"Phone");if(!phone.trim().matches("[0-9+ -]{7,20}"))throw new IllegalArgumentException("Enter a valid phone number.");Student s=new Student(String.format("ST%03d",store.all().length+1),name.trim(),phone.trim());store.add(s);return s;}
 public Student findStudent(String id){require(id,"Student ID");Student s=store.find(id.trim());if(s==null)throw new IllegalArgumentException("Student not found.");return s;}
 public Student activeStudent(String id){Student s=findStudent(id);if(!s.isActive())throw new IllegalArgumentException("Student is inactive.");return s;}
 public Student[] all(){return store.all();}
 public static void require(String value,String field){if(value==null||value.trim().isEmpty())throw new IllegalArgumentException(field+" is required.");}
}
