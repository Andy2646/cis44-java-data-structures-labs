import org.junit.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class GraphTest {
    @Test
    public void testEmptyTriage() {
        EmergencyRoomTriage er = new EmergencyRoomTriage();

        Patient p0 = er.treatNextPatient(0);

        er.addPatient(new Patient("A", 1, 1));

        Patient p1 = er.treatNextPatient(10);
        Patient p2 = er.treatNextPatient(10); // Empty

        assertTrue(p2 == null && p0 == null, "Should have been empty");
    }

    @Test
    public void testPriority() {
        EmergencyRoomTriage er = new EmergencyRoomTriage();

        Patient p1 = new Patient("A", 1, 10);
        Patient p2 = new Patient("B", 2, 10);
        Patient p3 = new Patient("C", 5, 10);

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

        Patient p1 = new Patient("A", 2, 15);
        Patient p2 = new Patient("B", 2, 10);
        Patient p3 = new Patient("C", 2, 20);

        er.addPatient(p1);
        er.addPatient(p2);
        er.addPatient(p3);

        Patient t1 = er.treatNextPatient(30); // Should print patient with the longest wait time

        assertEquals(p2, t1);
    }

    @Test
    public void testPriorityWithAged() {
        EmergencyRoomTriage er = new EmergencyRoomTriage();

        Patient p1 = new Patient("A", 3, 5);
        Patient p2 = new Patient("B", 2, 10);

        er.addPatient(p1);
        er.addPatient(p2);

        Patient t1 = er.treatNextPatient(40); // A is aged to severity 2, tied with B, but A treated first

        assertEquals(p1, t1);
    }

}
