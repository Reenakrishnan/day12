
public class Doctor {

    private int doctorId;
    private String doctorName;
    private String department;

    public Doctor(int doctorId, String doctorName,
                  String department) {

        this.doctorId = doctorId;
        this.doctorName = doctorName;
        this.department = department;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public String getDepartment() {
        return department;
    }
}
