public abstract class MedicalStaff {

    private String name;
    private int age;
    private int experience;
    private double salary;
    private String department;

    public MedicalStaff(String name, int age, int experience, double salary, String department) {
        this.name = name;
        this.age = age;
        this.experience = experience;
        this.salary = salary;
        this.department = department;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getExperience() {
        return experience;
    }

    public void setExperience(int experience) {
        this.experience = experience;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public abstract void performDuties();
    public abstract String getWorkSchedule();

    public void introduceYourself() {
        System.out.println("Аты-жөнү: " + name);
        System.out.println("Жашы: " + age);
        System.out.println("Болуму: " + department);
        System.out.println("Иш тажырибасы: " + experience + " жыл");
    }

    public double calculateBonus() {
        return experience * 1000 + 5000;
    }
}

