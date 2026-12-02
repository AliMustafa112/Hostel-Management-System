package service;
import model.Student;
import java.util.Arrays;
public class MemoryStudentStore implements StudentStore {
 private final Student[] students=new Student[50]; private int count;
 public void add(Student student){if(count==students.length)throw new IllegalArgumentException("Student storage is full.");students[count++]=student;}
 public Student find(String id){for(int i=0;i<count;i++)if(students[i].getStudentId().equalsIgnoreCase(id))return students[i];return null;}
 public Student[] all(){return Arrays.copyOf(students,count);}
}
