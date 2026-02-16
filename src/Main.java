//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Motorcycle m1 = new Motorcycle("Ямаха", "Черный", 280, 150);
        Motorcycle m2 = new Motorcycle("Хонда", "Красный", 260, 140);

        Truck t1 = new Truck("Вольво", "Белый", 120, 10000);
        Truck t2 = new Truck("MAN", "Синий", 110, 12000);

        Bus b1 = new Bus("Мерседес", "Желтый", 100, 45);
        Bus b2 = new Bus("Ивеко", "Зеленый", 95, 50);

        m1.gas();
        m1.brake();

        t1.gas();
        t1.brake();

        b1.gas();
        b1.brake();
    }
        }
