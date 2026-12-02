package service;
import model.*;
import java.util.ArrayList;
public class FeeService {
 private final StudentService students; private final ArrayList<HostelFee> fees=new ArrayList<>();private final ArrayList<Payment> payments=new ArrayList<>();
 public FeeService(StudentService students){this.students=students;}
 public HostelFee checkFee(String id){String sid=students.findStudent(id).getStudentId();for(HostelFee f:fees)if(f.getStudentId().equals(sid))return f;HostelFee f=new HostelFee(sid,15000);fees.add(f);return f;}
 public Payment recordPayment(String id,String text,String method){StudentService.require(method,"Payment method");double amount;try{amount=Double.parseDouble(text.trim());}catch(NumberFormatException e){throw new IllegalArgumentException("Payment amount must be numeric.");}HostelFee f=checkFee(id);Payment p=new Payment("P"+(payments.size()+1),amount,method.trim(),f);p.record();payments.add(p);return p;}
 public Payment[] payments(){return payments.toArray(new Payment[0]);}
}
