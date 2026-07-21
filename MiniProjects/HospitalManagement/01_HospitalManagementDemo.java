class PatientRecord {
    private final String patientName;
    private final String doctorName;

    PatientRecord(String patientName, String doctorName) {
        this.patientName = patientName;
        this.doctorName = doctorName;
    }

    @Override
    public String toString() {
        return patientName + " -> " + doctorName;
    }
}

class HospitalManagementDemo {
    public static void main(String[] args) {
        PatientRecord record = new PatientRecord("Isha", "Dr. Sharma");
        System.out.println(record);
    }
}