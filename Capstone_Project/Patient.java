public class Patient {
    private String id;
    private String name; // value
    private int severity; // key
    private long arrivalTime;
    private boolean aged;

    public Patient(String id, String name, int severity, long arrivalTime) {
        if (id.isEmpty()) {
            throw new IllegalArgumentException("Must input an valid id");
        }

        if (name.isEmpty()) {
            throw new IllegalArgumentException("Must input an actual name");
        }

        if (severity < 1 || severity > 5) {
            throw new IllegalArgumentException("Must input a severity level between 1 to 5");
        }

        if (arrivalTime < 0) {
            throw new IllegalArgumentException("Must input a positive arrival Time");
        }

        this.id = id;
        this.name = name;
        this.severity = severity;
        this.arrivalTime = arrivalTime;
        this.aged = false;
    }

    public String getId() {return id;}
    public String getName() {return name;}
    public int getSeverity() {return severity;}
    public void setSeverity(int severity) {
        if (severity < 1 || severity > 5) {
            throw new IllegalArgumentException("Must input a severity level between 1 to 5");
        }

        this.severity = severity;
    }
    public long getArrivalTime() {return arrivalTime;}
    public boolean isAged() {return aged;}
    public void setAged(boolean aged) {this.aged = aged;}

    @Override
    public String toString() {
        return String.format("Patient: %s (Severity: %d, Arrived: %d mins)", name, severity, arrivalTime);
    }
}
