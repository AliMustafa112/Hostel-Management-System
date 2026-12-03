import model.HostelFee;
import model.Payment;

public class PaymentTest {
    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }

    public static void main(String[] args) {
        HostelFee fee = new HostelFee("F1", "ST001", 15000, "30-12-2026");
        for (double amount : new double[] {Double.NaN, Double.POSITIVE_INFINITY,
                Double.NEGATIVE_INFINITY, -1, 0, 15001}) {
            check(!fee.recordPayment(amount), "Reject invalid payment: " + amount);
            check(fee.calculateBalance() == 15000, "Keep balance after rejection");
        }
        for (double amount : new double[] {Double.NaN, Double.POSITIVE_INFINITY, -1}) {
            check(!fee.updateDue(amount), "Reject invalid fee update");
            try {
                new HostelFee("F2", "ST002", amount, "30-12-2026");
                throw new AssertionError("Reject invalid initial fee");
            } catch (IllegalArgumentException expected) {
                // Constructor must reject amounts that would corrupt the balance.
            }
        }
        for (String method : new String[] {null, "", "  "}) {
            check(!new Payment("P0", 5000, "04-12-2026", method, fee).record(),
                    "Require a payment method");
        }
        Payment payment = new Payment("P1", 5000, "04-12-2026", "Cash", fee);
        check(payment.record(), "Accept valid payment");
        check(!payment.record(), "Prevent duplicate recording");
        check(fee.calculateBalance() == 10000, "Calculate partial balance");
        check(!fee.updateDue(4000), "Do not reduce total below amount paid");
        check(fee.recordPayment(10000), "Accept remaining balance");
        check("PAID".equals(fee.getStatus()), "Mark fully paid fee");
        System.out.println("PaymentTest passed");
    }
}
