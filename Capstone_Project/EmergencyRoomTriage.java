import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.PriorityQueue;

public class EmergencyRoomTriage {
    private PriorityQueue<Patient> triageQueue;
    private HashMap<String, Patient> activePatients;
    private ArrayList<Patient> treatedLog;
    private static final long AGING_THRESHOLD = 30;

    // Constructor
    public EmergencyRoomTriage() {
        this.triageQueue = new PriorityQueue<>(new TriageComparator());
        this.activePatients = new HashMap<>();
        this.treatedLog = new ArrayList<>();
    }

    // Add patient to the queue
    public void addPatient(Patient p) {
        if (p == null)
            throw new IllegalArgumentException("Please provide Patient with actual information");

        triageQueue.offer(p);
        activePatients.put(p.getId(), p);
        System.out.println("Added: " + p.getName());
    }

    // Treat the patient with the highest priority
    public Patient treatNextPatient(long currentTime) {
        agingRule(currentTime); // checking aged patients

        Patient next = triageQueue.poll();

        // Check if we have a waiting patient
        if (next != null) {
            activePatients.remove(next.getId());
            treatedLog.add(next);
            System.out.printf("Treating: %s | Total Wait Time: %d mins%n", next.getName(), currentTime - next.getArrivalTime());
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
            System.out.printf("Patient %s upgraded to Severity %d%n", p.getName(), p.getSeverity());
        }
    }

    // Find patient in the waiting phase (instant O(1))
    public Patient findPatient(String id) {
        return activePatients.get(id);
    }

    public void getTreatedLog() {
        System.out.println("TREATED PATIENTS LOG:");

        for (Patient p : treatedLog) {
            System.out.println(p.getName());
        }
    }

    // Built-In Comparator
    private static class TriageComparator implements Comparator<Patient> {
        @Override
        public int compare(Patient p1, Patient p2) {
            if (p1.getSeverity() != p2.getSeverity()) {
                return Integer.compare(p1.getSeverity(), p2.getSeverity());
            }
            return Long.compare(p1.getArrivalTime(), p2.getArrivalTime());
        }
    }
}
