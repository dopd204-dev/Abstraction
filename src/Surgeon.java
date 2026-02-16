public class Surgeon extends MedicalStaff {

    private int operationsCount;
    private String specialization;

    public Surgeon(String name, int age, int experience, double salary,
                   String department, int operationsCount, String specialization) {
        super(name, age, experience, salary, department);
        this.operationsCount = operationsCount;
        this.specialization = specialization;
    }

    @Override
    public void performDuties() {
        System.out.println("Хирург операцияларды жүргүзөт.");
    }

    @Override
    public String getWorkSchedule() {
        return "График: операцияга жараша";
    }
}
