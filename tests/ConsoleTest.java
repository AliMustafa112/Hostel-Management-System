import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import main.Main;

public class ConsoleTest {
    private static void contains(String output, String expected) {
        if (!output.contains(expected)) throw new AssertionError("Missing: " + expected);
    }

    public static void main(String[] args) {
        String session = String.join("\n", "1", "Ali", "03001234567", "3", "ST001", "R001",
                "4", "ST001", "1", "Broken fan", "101", "5", "6", "UNKNOWN",
                "7", "ST001", "5000", "Cash", "6", "ST001",
                "9", "ST001", "Moving out", "0", "");
        // The first fee lookup intentionally uses an unknown ID to check recovery.
        InputStream originalIn = System.in;
        PrintStream originalOut = System.out;
        ByteArrayOutputStream captured = new ByteArrayOutputStream();
        try (PrintStream output = new PrintStream(captured, true, StandardCharsets.UTF_8)) {
            System.setIn(new ByteArrayInputStream(session.getBytes(StandardCharsets.UTF_8)));
            System.setOut(output);
            Main.main(new String[0]);
        } finally {
            System.setIn(originalIn);
            System.setOut(originalOut);
        }
        String output = captured.toString(StandardCharsets.UTF_8);
        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        contains(output, "Student registered. ID: ST001");
        contains(output, "Allocated On: " + LocalDate.now().format(format));
        contains(output, "Complaint ID: C1");
        contains(output, "Fee record not found.");
        contains(output, "Date: " + LocalDate.now().format(format));
        contains(output, "Due Date: " + LocalDate.now().plusMonths(1).format(format));
        contains(output, "Balance: Rs. 10000.0");
        contains(output, "Allocation cancelled successfully.");
        contains(output, "Goodbye!");
        System.out.println("ConsoleTest passed");
    }
}
