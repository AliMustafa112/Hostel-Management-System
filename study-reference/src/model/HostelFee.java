package model;
public class HostelFee {
 private final String studentId; private final double amountDue; private double amountPaid;
 public HostelFee(String studentId,double due){this.studentId=studentId;this.amountDue=due;}
 public String getStudentId(){return studentId;} public double getAmountDue(){return amountDue;} public double getAmountPaid(){return amountPaid;} public double calculateBalance(){return Math.round((amountDue-amountPaid)*100.0)/100.0;}
 public void applyPayment(double amount){if(!Double.isFinite(amount)||amount<=0||amount>calculateBalance()||Math.abs(amount*100-Math.round(amount*100))>0.000001)throw new IllegalArgumentException("Enter a positive amount (max two decimals) within the balance.");amountPaid=Math.round((amountPaid+amount)*100.0)/100.0;}
}
