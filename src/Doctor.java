public class Doctor extends MedicalStaff {

    private String specialty;
    private int patientsCount;

    public Doctor(String name, int age, int experience, double salary,
                  String department, String specialty, int patientsCount) {
        super(name, age, experience, salary, department);
        this.specialty = specialty;
        this.patientsCount = patientsCount;
    }

    public String getSpecialty() {
        return specialty;
    }

    public void setSpecialty(String specialty) {
        this.specialty = specialty;
    }

    public int getPatientsCount() {
        return patientsCount;
    }

    public void setPatientsCount(int patientsCount) {
        this.patientsCount = patientsCount;
    }

    @Override
    public void performDuties() {
        System.out.println("Доктор пациенттерди текшерип, дарылоо жүргүзөт.");
    }

    @Override
    public String getWorkSchedule() {
        return "Дүйшөмбү – Жума, 09:00–17:00";
    }
}
