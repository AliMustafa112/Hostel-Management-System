package model;

public class HostelFee {

    private String feeId;
    private String studentId;
    private double amountDue;
    private double amountPaid;
    private String dueDate;

    public HostelFee(String feeId, String studentId,
                     double amountDue, String dueDate) {
        if (!Double.isFinite(amountDue) || amountDue < 0) {
            throw new IllegalArgumentException("Fee amount must be finite and nonnegative.");
        }
        this.feeId = feeId;
        this.studentId = studentId;
        this.amountDue = amountDue;
        this.dueDate = dueDate;
        this.amountPaid = 0;
    }

    public String getFeeId() {
        return feeId;
    }

    public String getStudentId() {
        return studentId;
    }

    public double getAmountDue() {
        return amountDue;
    }

    public double getAmountPaid() {
        return amountPaid;
    }

    public String getDueDate() {
        return dueDate;
    }

    public void setDueDate(String dueDate) {
        this.dueDate = dueDate;
    }

    public boolean updateDue(double amount) {
        if (!Double.isFinite(amount) || amount < 0 || amount < amountPaid) {
            return false;
        }

        amountDue = amount;
        return true;
    }

    public double calculateBalance() {
        return amountDue - amountPaid;
    }

    public boolean recordPayment(double amount) {
        if (!Double.isFinite(amount) || amount <= 0 || amount > calculateBalance()) {
            return false;
        }

        amountPaid = amountPaid + amount;
        return true;
    }

    public String getStatus() {
        if (calculateBalance() == 0) {
            return "PAID";
        } else if (amountPaid > 0) {
            return "PARTIALLY PAID";
        } else {
            return "UNPAID";
        }
    }

    public void displayFee() {
        System.out.println("Fee ID: " + feeId);
        System.out.println("Student ID: " + studentId);
        System.out.println("Total Fee: Rs. " + amountDue);
        System.out.println("Amount Paid: Rs. " + amountPaid);
        System.out.println("Balance: Rs. " + calculateBalance());
        System.out.println("Due Date: " + dueDate);
        System.out.println("Status: " + getStatus());
    }
}
