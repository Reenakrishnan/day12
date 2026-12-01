
public class HospitalBillingModel {

    public static void main(String[] args) {

        // Creating different hospital visits
        Visit[] visits = {

            new OutpatientVisit(
                101, 1, "Arun", 201, "Dr. Ravi",
                "Cardiology", 500, 300
            ),

            new InpatientVisit(
                102, 2, "Priya", 202, "Dr. Meena",
                "Orthopedics", 2000, 3
            ),

            new EmergencyVisit(
                103, 3, "Kumar", 203, "Dr. Anand",
                "Emergency", 5000, 1500
            ),

            new OutpatientVisit(
                104, 4, "Divya", 204, "Dr. Sita",
                "Neurology", 700, 500
            )
        };

        // Runtime polymorphism
        System.out.println("===== HOSPITAL BILL SUMMARY =====");

        double totalRevenue = 0;

        for (Visit visit : visits) {

            double bill = visit.calculateBill();

            System.out.println("\nVisit ID: " + visit.getVisitId());
            System.out.println("Visit Type: " + visit.getVisitType());

            System.out.println("Patient: "
                + visit.getPatient().getPatientName());

            System.out.println("Doctor: "
                + visit.getDoctor().getDoctorName());

            System.out.println("Department: "
                + visit.getDoctor().getDepartment());

            System.out.println("Total Bill: Rs. " + bill);

            totalRevenue += bill;
        }

        System.out.println("\nTotal Hospital Revenue: Rs. "
            + totalRevenue);

        // Method overloading demonstration
        System.out.println("\n===== OVERLOADING DEMONSTRATION =====");

        System.out.println("Original Bill: Rs. "
            + visits[0].calculateBill());

        System.out.println("Bill after 10% discount: Rs. "
            + visits[0].calculateBill(10));

        System.out.println("Bill after discount and extra charge: Rs. "
            + visits[0].calculateBill(10, 100));

        // Two-dimensional array
        System.out.println("\n===== DEPARTMENT-WISE MONTHLY TOTALS =====");

        String[] departments = {
            "Cardiology", "Orthopedics",
            "Emergency", "Neurology"
        };

        String[] months = {
            "January", "February", "March"
        };

        double[][] monthlyTotals = {
            {10000, 12000, 15000},
            {15000, 18000, 20000},
            {25000, 22000, 28000},
            {8000, 9000, 11000}
        };

        System.out.print("Department");

        for (String month : months) {
            System.out.print("\t" + month);
        }

        System.out.println();

        for (int i = 0; i < departments.length; i++) {

            System.out.print(departments[i]);

            for (int j = 0; j < months.length; j++) {
                System.out.print("\t" + monthlyTotals[i][j]);
            }

            System.out.println();
        }
    }
}
