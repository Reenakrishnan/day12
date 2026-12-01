
public class EmergencyVisit extends Visit {

    private double treatmentCharge;
    private double surcharge;

    public EmergencyVisit(
            int visitId, int patientId, String patientName,
            int doctorId, String doctorName, String department,
            double treatmentCharge, double surcharge) {

        super(visitId, VisitType.EMERGENCY,
              patientId, patientName,
              doctorId, doctorName, department);

        this.treatmentCharge = treatmentCharge;
        this.surcharge = surcharge;
    }

    @Override
    public double calculateBill() {
        return treatmentCharge + surcharge;
    }
}
