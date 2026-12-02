package model;
public class Payment {
 private final String paymentId,method; private final double amount; private final HostelFee fee; private boolean recorded;
 public Payment(String id,double amount,String method,HostelFee fee){this.paymentId=id;this.amount=amount;this.method=method;this.fee=fee;}
 public void record(){if(recorded)throw new IllegalArgumentException("Already recorded.");fee.applyPayment(amount);recorded=true;}
 public String receipt(){return paymentId+" | "+fee.getStudentId()+" | PKR "+amount+" | "+method;}
}
