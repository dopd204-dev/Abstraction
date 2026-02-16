public class Nurse extends MedicalStaff {

    private String change;
    private String ward;

    public Nurse(String name, int age, int experience, double salary,
                 String department, String shiftType, String ward) {
        super(name, age, experience, salary, department);
        this.change = shiftType;
        this.ward = ward;
    }

    @Override
    public void performDuties() {
        System.out.println("Медайым пациенттерге кам көрөт.");
    }

    @Override
    public String getWorkSchedule() {
        return "Смена: " + change;
    }
}
