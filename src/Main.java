//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Doctor doctor = new Doctor(
                "Айбек", 35, 10, 60000,
                "Терапия", "Кардиолог", 120
        );

        Nurse nurse = new Nurse(
                "Алина", 28, 5, 35000,
                "Хирургия", "Түнкү смена", "Палата №3"
        );

        Surgeon surgeon = new Surgeon(
                "Нурлан", 42, 15, 90000,
                "Хирургия", 300, "Нейрохирург"
        );

        System.out.println("=== Доктор ===");
        doctor.introduceYourself();
        doctor.performDuties();
        System.out.println("График: " + doctor.getWorkSchedule());
        System.out.println("Премия: " + doctor.calculateBonus() + " сом");

        System.out.println("\n=== Медсестра ===");
        nurse.introduceYourself();
        nurse.performDuties();
        System.out.println("График: " + nurse.getWorkSchedule());
        System.out.println("Премия: " + nurse.calculateBonus() + " сом");

        System.out.println("\n=== Хирург ===");
        surgeon.introduceYourself();
        surgeon.performDuties();
        System.out.println("График: " + surgeon.getWorkSchedule());
        System.out.println("Премия: " + surgeon.calculateBonus() + " сом");
    }
        }
