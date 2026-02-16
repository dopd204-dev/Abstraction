public class Truck extends Car{
    private int loadCapacity;

    public Truck(String model, String colour, int maxSpeed, int loadCapacity) {
        super(model, colour, maxSpeed);
        this.loadCapacity = loadCapacity;
    }

    public int getLoadCapacity() {
        return loadCapacity;
    }

    public void setLoadCapacity(int loadCapacity) {
        this.loadCapacity = loadCapacity;
    }

    @Override
    public void gas() {
        System.out.println("Жүк ташуучу унаа жай ылдамдап жатат");
    }

    @Override
    public void brake() {
        System.out.println("Жүк ташуучу унаа токтоп жатат");
    }
}
