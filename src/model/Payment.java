package model;

public class Payment {

    private String paymentId;
    private double amount;
    private String paidOn;
    private String method;
    private HostelFee hostelFee;
    private boolean recorded;

    public Payment(String paymentId, double amount,
                   String paidOn, String method, HostelFee hostelFee) {
        this.paymentId = paymentId;
        this.amount = amount;
        this.paidOn = paidOn;
        this.method = method;
        this.hostelFee = hostelFee;
        this.recorded = false;
    }

    public String getPaymentId() {
        return paymentId;
    }

    public double getAmount() {
        return amount;
    }

    public String getPaidOn() {
        return paidOn;
    }

    public String getMethod() {
        return method;
    }

    public HostelFee getHostelFee() {
        return hostelFee;
    }

    public boolean isRecorded() {
        return recorded;
    }

    public void setMethod(String method) {
        if (!recorded) {
            this.method = method;
        }
    }

    public boolean validate() {
        return !recorded && hostelFee != null
                && Double.isFinite(amount) && amount > 0
                && method != null && !method.trim().isEmpty()
                && amount <= hostelFee.calculateBalance();
    }

    public boolean record() {
        if (validate() && hostelFee.recordPayment(amount)) {
            recorded = true;
            return true;
        }

        return false;
    }

    public String receipt() {
        if (!recorded) {
            return "Payment has not been recorded.";
        }

        return "Payment ID: " + paymentId
                + "\nStudent ID: " + hostelFee.getStudentId()
                + "\nAmount: Rs. " + amount
                + "\nDate: " + paidOn
                + "\nMethod: " + method;
    }
}
