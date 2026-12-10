import java.util.ArrayList;
import java.util.Comparator;
import java.util.PriorityQueue;

public class EmergencyRoomTriage {
    private PriorityQueue<Patient> triageQueue;
    private static final long AGING_THRESHOLD = 30;

    // Constructor
    public EmergencyRoomTriage() {
        this.triageQueue = new PriorityQueue<>(new TriageComparator());
    }

    // Add patient to the queue
    public void addPatient(Patient p) {
        triageQueue.offer(p);
        System.out.println("Added: " + p.getName());
    }

    // Treat the patient with the highest priority
    public Patient treatNextPatient(long currentTime) {
        agingRule(currentTime); // checking aged patients

        Patient next = triageQueue.poll();

        // Check if we have a waiting patient
        if (next != null) {
            System.out.printf("Treating: %s | Total Wait Time: %d minds%n", next.getName(), currentTime - next.getArrivalTime());
        }
        else {
            System.out.println("No patients waiting");
        }
        return next;
    }

    public void agingRule(long currentTime) {
        ArrayList<Patient> toRequeue = new ArrayList<>();

        // Scan all aging patients in the queue
        for (Patient p: triageQueue) {
            long waitTime = currentTime - p.getArrivalTime();
            if (waitTime > AGING_THRESHOLD && p.getSeverity() > 1 && !p.isAged()) {
                toRequeue.add(p);
            }
        }

        // Remove and reinsert aged patients
        for (Patient p : toRequeue) {
            triageQueue.remove(p);
            p.setSeverity(p.getSeverity() - 1);
            p.setAged(true);
            triageQueue.offer(p);
            System.out.println("Patient " + p.getName() + " upgraded to Severity " + p.getSeverity());
        }
    }

    // Built-In Comparator
    private static class TriageComparator implements Comparator<Patient> {
        public int compare(Patient p1, Patient p2) {
            if (p1.getSeverity() != p2.getSeverity()) {
                return Integer.compare(p1.getSeverity(), p2.getSeverity());
            }
            return Long.compare(p1.getArrivalTime(), p2.getArrivalTime());
        }
    }
}
