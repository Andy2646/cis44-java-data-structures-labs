import java.util.Objects;

public class Main {
    public static void main(String[] args) {
        EmergencyRoomTriage er = new EmergencyRoomTriage();

        // EMPTY
        Patient p0 = er.treatNextPatient(0);

        // Add patients
        er.addPatient(new Patient("1", "Andy", 5, 0)); // Milder
        er.addPatient(new Patient("2","Timmy", 4, 5)); // Mild
        er.addPatient(new Patient("3","Jenny", 3, 10)); // Less Urgent
        er.addPatient(new Patient("4","Bubba", 2, 12)); // Urgent
        er.addPatient(new Patient("5","Ben", 2, 15)); // Urgent (tied with Bubba)
        er.addPatient(new Patient("6","Santa", 1, 15)); // Critical

        // NORMAL
        Patient p1 = er.treatNextPatient(15); // Santa with high priority (1)

        // EDGE CASE
        Patient p2 = er.treatNextPatient(20); // Bubba with longer wait time

        Patient test = er.findPatient("5");
        System.out.println(test);
        // NORMAL
        Patient p3 = er.treatNextPatient(35); // Andy upgrades severity to 4, treats Ben

        Patient test2 = er.findPatient("5"); // null
        System.out.println(test2);
        er.getTreatedLog();

        // EDGE CASE (AGED)
        Patient p4 = er.treatNextPatient(40); // Timmy upgrades severity to 3, tied to Jenny, treats Timmy for longer wait time

        // NORMAL
        Patient p5 = er.treatNextPatient(60); // Upgrades Jenny and treats her
        Patient p6 = er.treatNextPatient(75); // finally treats Andy

        // EMPTY
        Patient p7 = er.treatNextPatient(90); // Nothing (Queue empty)

        er.getTreatedLog();

        System.out.println("NORMAL CASE:");
        if (
                Objects.equals(p1.getName(), "Santa") &&
                Objects.equals(p3.getName(), "Ben") &&
                Objects.equals(p5.getName(), "Jenny") &&
                Objects.equals(p6.getName(), "Andy")
        )
            System.out.println("PASS");
        else
            System.out.println("FAIL");

        System.out.println("EDGE CASE:");
        if (Objects.equals(p2.getName(), "Bubba") && Objects.equals(p4.getName(), "Timmy"))
            System.out.println("PASS");
        else
            System.out.println("FAIL");

        System.out.println("EMPTY CASE:");
        if (p0 == null && p7 == null)
            System.out.println("PASS");
        else
            System.out.println("FAIL");
    }
}
