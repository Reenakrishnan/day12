
public abstract class Visit {

    private final int visitId;
    private VisitType visitType;

    // Composition
    private Patient patient;
    private Doctor doctor;

    public Visit(int visitId, VisitType visitType,
                 int patientId, String patientName,
                 int doctorId, String doctorName,
                 String department) {

        this.visitId = visitId;
        this.visitType = visitType;

        this.patient = new Patient(patientId, patientName);

        this.doctor = new Doctor(
            doctorId, doctorName, department
        );
    }

    public int getVisitId() {
        return visitId;
    }

    public VisitType getVisitType() {
        return visitType;
    }

    public Patient getPatient() {
        return patient;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    // Abstract method
    public abstract double calculateBill();

    // Method overloading - first variant
    public double calculateBill(double discountPercent) {

        if (discountPercent < 0 || discountPercent > 100) {
            throw new IllegalArgumentException("Invalid discount");
        }

        double bill = calculateBill();

        return bill - (bill * discountPercent / 100);
    }

    // Method overloading - second variant
    public double calculateBill(double discountPercent,
                                double extraCharge) {

        if (discountPercent < 0 || discountPercent > 100
                || extraCharge < 0) {
            throw new IllegalArgumentException("Invalid amount");
        }

        double bill = calculateBill(discountPercent);

        return bill + extraCharge;
    }
}
