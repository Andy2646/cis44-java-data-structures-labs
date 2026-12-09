public class Patient {
    private String name; // value
    private int severity; // key
    private long arrivalTime;
    private boolean aged;

    public Patient(String name, int severity, long arrivalTime) {
        this.name = name;
        this.severity = severity;
        this.arrivalTime = arrivalTime;
        this.aged = false;
    }

    public String getName() {return name;}
    public int getSeverity() {return severity;}
    public void setSeverity(int severity) {this.severity = severity;}
    public long getArrivalTime() {return arrivalTime;}
    public boolean isAged() {return aged;}
    public void setAged(boolean aged) {this.aged = aged;}

    public String toString() {
        return String.format("Patient: %s (Severity: %d, Arrived: %d mins)", name, severity, arrivalTime);
    }
}
