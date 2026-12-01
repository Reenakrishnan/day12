
public class OutpatientVisit extends Visit {

    private double consultationFee;
    private double testCharges;

    public OutpatientVisit(
            int visitId, int patientId, String patientName,
            int doctorId, String doctorName, String department,
            double consultationFee, double testCharges) {

        super(visitId, VisitType.OUTPATIENT,
              patientId, patientName,
              doctorId, doctorName, department);

        this.consultationFee = consultationFee;
        this.testCharges = testCharges;
    }

    @Override
    public double calculateBill() {
        return consultationFee + testCharges;
    }
}
