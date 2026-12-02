package main;
import model.*;
import service.*;
import ui.HostelWindow;
import javax.swing.SwingUtilities;
public class Main {
 public static HostelWindow createWindow(ComplaintCreator[] creators){
  StudentService students=new StudentService(new MemoryStudentStore());
  students.registerStudent("Ayan Khan","03000000001");students.registerStudent("Sara Ahmed","03000000002");students.registerStudent("Bilal Shah","03000000003");
  Room[] rooms={new Room("R001","101",2),new Room("R002","102",3),new Room("R003","103",1)};
  return new HostelWindow(students,new AllocationService(students,rooms),new ComplaintService(students),new FeeService(students),creators);
 }
 public static void main(String[] args){SwingUtilities.invokeLater(()->createWindow(new ComplaintCreator[]{new FacilityCreator(),new ServiceCreator(),new SecurityCreator()}).setVisible(true));}
}
