
public class InpatientVisit extends Visit {

    private double dailyCharge;
    private int daysStayed;

    public InpatientVisit(
            int visitId, int patientId, String patientName,
            int doctorId, String doctorName, String department,
            double dailyCharge, int daysStayed) {

        super(visitId, VisitType.INPATIENT,
              patientId, patientName,
              doctorId, doctorName, department);

        this.dailyCharge = dailyCharge;
        this.daysStayed = daysStayed;
    }

    @Override
    public double calculateBill() {
        return dailyCharge * daysStayed;
    }
}
