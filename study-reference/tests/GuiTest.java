import main.Main;
import service.*;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;
import java.util.ArrayList;

public class GuiTest {
 static JFrame window;
 static JTabbedPane tabs;
 static Robot robot;
 static <T> ArrayList<T> find(Container c,Class<T> cls){ArrayList<T> result=new ArrayList<>();for(Component child:c.getComponents()){if(cls.isInstance(child))result.add(cls.cast(child));if(child instanceof Container)result.addAll(find((Container)child,cls));}return result;}
 static void edt(Runnable r)throws Exception{SwingUtilities.invokeAndWait(r);}
 static void shot(String name)throws Exception{Thread.sleep(350);Rectangle bounds=window.getBounds();BufferedImage im=robot.createScreenCapture(bounds);ImageIO.write(im,"png",new File("evidence/"+name+".png"));}
 static JPanel panel(){return (JPanel)tabs.getSelectedComponent();}
 static void select(int i)throws Exception{edt(()->tabs.setSelectedIndex(i));}
 static void fill(String... values)throws Exception{edt(()->{ArrayList<JTextField> fields=find(panel(),JTextField.class);for(int i=0;i<values.length;i++)fields.get(i).setText(values[i]);});}
 static void click(String label)throws Exception{final JButton[] b={null};edt(()->{for(JButton x:find(panel(),JButton.class))if(label.equals(x.getText()))b[0]=x;});if(b[0]==null)throw new AssertionError(label);SwingUtilities.invokeLater(()->b[0].doClick());Thread.sleep(500);}
 static void modal(String expected,String screenshot)throws Exception{final boolean[] found={false};edt(()->{for(Window w:Window.getWindows())if(w instanceof JDialog && w.isShowing()){for(JOptionPane p:find((Container)w,JOptionPane.class))if(String.valueOf(p.getMessage()).contains(expected))found[0]=true;}});if(!found[0])throw new AssertionError("Missing dialog: "+expected);shot(screenshot);edt(()->{for(Window w:Window.getWindows())if(w instanceof JDialog&&w.isShowing())w.dispose();});Thread.sleep(250);}
 static void contains(String s)throws Exception{final boolean[] ok={false};edt(()->{for(JTextArea a:find(panel(),JTextArea.class))if(a.getText().contains(s))ok[0]=true;});if(!ok[0])throw new AssertionError(s);}
 public static void main(String[] args)throws Exception{try{robot=new Robot();edt(()->{window=Main.createWindow(new ComplaintCreator[]{new FacilityCreator(),new ServiceCreator(),new SecurityCreator()});window.setVisible(true);tabs=find(window,JTabbedPane.class).get(0);});shot("01_students");select(1);shot("02_rooms_before");fill("ST001","R003","");shot("03_allocate_input");click("Allocate room");modal("Allocation successful: A1","04_allocate_success");contains("A1 | ST001 | R003 | Active");shot("05_allocate_result");fill("ST002","R003","");click("Allocate room");modal("Room is full","06_validation_error");select(2);fill("ST001","Fan is broken","Room 103","");shot("07_complaint_input");click("Submit complaint");modal("Complaint C1 submitted: Pending","08_complaint_success");contains("C1 | ST001 | Facility | Fan is broken | Room 103 | Pending");shot("09_complaints");select(3);shot("10_fees");fill("ST001","5000");click("Record payment");modal("PKR 5000.0","11_payment_success");contains("10000.00");shot("12_payment_result");select(4);shot("13_staff");System.out.println("PASS: Swing launch, all 5 tabs, allocation, full-room dialog, complaint submission, fee payment.");}finally{if(window!=null)edt(()->window.dispose());}}
}
