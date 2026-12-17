import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class EmergencyRoomTriageTest {
    @Test
    public void testAddEmptyPatient() {
        EmergencyRoomTriage er = new EmergencyRoomTriage();

        assertThrows(IllegalArgumentException.class, () -> {er.addPatient(null);});
    }

    @Test
    public void testEmptyTriage() {
        EmergencyRoomTriage er = new EmergencyRoomTriage();

        Patient p0 = er.treatNextPatient(0);

        er.addPatient(new Patient("1","A", 1, 1));

        Patient p1 = er.treatNextPatient(10);
        Patient p2 = er.treatNextPatient(10); // Empty

        assertTrue(p2 == null && p0 == null, "Should have been empty");
    }

    @Test
    public void testInvalidInputs() {
        // blank id
        assertThrows(IllegalArgumentException.class, () -> {Patient a = new Patient("", "A", 1, 10);});
        assertThrows(NullPointerException.class, () -> {Patient b = new Patient(null, "A", 1, 10);});

        // blank name
        assertThrows(IllegalArgumentException.class, () -> {Patient c = new Patient("1", "", 1, 10);});
        assertThrows(NullPointerException.class, () -> {Patient d = new Patient("2", null, 1, 10);});
    }

    @Test
    public void testSeverityBoundary() {
        // less than 1
        assertThrows(IllegalArgumentException.class, () -> {Patient a = new Patient("1", "A", 0, 10);});

        // greater than 5
        assertThrows(IllegalArgumentException.class, () -> {Patient b = new Patient("2", "B", 6, 10);});

        Patient c = new Patient("3", "C", 1, 10);

        // using set severity method
        assertThrows(IllegalArgumentException.class, () -> {c.setSeverity(0);});
        assertThrows(IllegalArgumentException.class, () -> {c.setSeverity(6);});
    }

    @Test
    public void testArrivalTimeBoundary() {
        // negative time
        assertThrows(IllegalArgumentException.class, () -> {Patient a = new Patient("1", "A", 1, -10);});
    }

    @Test
    public void testPriority() {
        EmergencyRoomTriage er = new EmergencyRoomTriage();

        Patient p1 = new Patient("1","A", 1, 10);
        Patient p2 = new Patient("2","B", 2, 10);
        Patient p3 = new Patient("3","C", 5, 10);

        er.addPatient(p1);
        er.addPatient(p2);
        er.addPatient(p3);

        Patient t1 = er.treatNextPatient(10); // Should print patient with severity 1 first
        Patient t2 = er.treatNextPatient(10);

        assertEquals(p1, t1);
        assertEquals(p2, t2);
    }

    @Test
    public void testSamePriority() {
        EmergencyRoomTriage er = new EmergencyRoomTriage();

        Patient p1 = new Patient("1","A", 2, 15);
        Patient p2 = new Patient("2","B", 2, 10);
        Patient p3 = new Patient("3","C", 2, 20);

        er.addPatient(p1);
        er.addPatient(p2);
        er.addPatient(p3);

        Patient t1 = er.treatNextPatient(30); // Should print patient with the longest wait time

        assertEquals(p2, t1);
    }

    @Test
    public void testThresholdBoundary() {
        EmergencyRoomTriage er = new EmergencyRoomTriage();

        Patient p1 = new Patient("1","A", 2, 0);

        er.addPatient(p1);

        Patient t1 = er.treatNextPatient(30); // Waited for exactly 30 minutes (equals to age threshold)

        assertFalse(t1.isAged());
    }

    @Test
    public void testAgingWithLowerSeverity() {
        EmergencyRoomTriage er = new EmergencyRoomTriage();

        Patient p1 = new Patient("1","A", 1, 0);

        er.addPatient(p1);

        Patient t1 = er.treatNextPatient(40);

        assertEquals(1, t1.getSeverity());
    }

    @Test
    public void testPriorityWithAged() {
        EmergencyRoomTriage er = new EmergencyRoomTriage();

        Patient p1 = new Patient("1","A", 3, 5);
        Patient p2 = new Patient("2","B", 2, 10);

        er.addPatient(p1);
        er.addPatient(p2);

        Patient t1 = er.treatNextPatient(40); // A is aged to severity 2, tied with B, but A treated first

        assertEquals(p1, t1);
    }
}
