public class Motorcycle extends Car {
    private int power;

    public Motorcycle(String model, String colour, int maxSpeed, int power) {
        super(model, colour, maxSpeed);
        this.power = power;
    }

    public int getPower() {
        return power;
    }

    public void setPower(int power) {
        this.power = power;
    }

    @Override
    public void gas() {
        System.out.println("Мотоцикл тез ылдамдап жатат");
    }

    @Override
    public void brake() {
        System.out.println("Мотоцикл токтоп жатат");
    }
}
