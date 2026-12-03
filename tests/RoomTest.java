import model.Room;
import model.RoomAllocation;
import model.Student;

public class RoomTest {
    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }

    public static void main(String[] args) {
        for (int capacity : new int[] {0, -1}) {
            try {
                new Room("R0", "100", capacity);
                throw new AssertionError("Reject nonpositive capacity");
            } catch (IllegalArgumentException expected) {
                // Invalid rooms cannot be allocated safely.
            }
        }
        Room room = new Room("R1", "101", 1);
        RoomAllocation allocation = new RoomAllocation("A1",
                new Student("ST001", "Ali"), room, "04-12-2026");
        check(allocation.create(), "Allocate first bed");
        check(!allocation.create() && room.getOccupancy() == 1, "Prevent duplicate creation");
        check(!room.allocateSpace(), "Reject full room");
        check(!room.updateStatus("AVAILABLE"), "Do not label a full room available");
        room.setCapacity(2);
        check(room.isAvailable(), "Reopen room after increasing capacity");
        room.setCapacity(1);
        check("OCCUPIED".equals(room.getStatus()), "Mark full room after reducing capacity");
        room.setCapacity(0);
        check(room.getCapacity() == 1, "Reject capacity below occupancy");
        check(room.updateStatus("MAINTENANCE"), "Close room for maintenance");
        room.setCapacity(3);
        check(!room.isAvailable(), "Preserve maintenance during capacity change");
        check(!allocation.cancel(" "), "Require cancellation reason");
        check(allocation.cancel("Moving out"), "Cancel allocation");
        check(!allocation.cancel("Again"), "Prevent duplicate cancellation");
        check(room.getOccupancy() == 0 && !room.isAvailable(), "Keep empty room in maintenance");
        check(!room.releaseSpace(), "Prevent negative occupancy");
        check(room.updateStatus("AVAILABLE") && room.isAvailable(), "Reopen after maintenance");
        System.out.println("RoomTest passed");
    }
}
