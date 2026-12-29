public class Truck extends Vehicle {
    private double capacity;
    private int numAxles;

    public Truck(String brand, int year, double capacity, int numAxles) {
        super(brand, year);
        this.capacity = capacity;
        this.numAxles = numAxles;
    }

    @Override
    public void startEngine() {
        System.out.println("Truck " + brand + " heavy engine started.");
    }

    @Override
    public void stopEngine() {
        System.out.println("Truck " + brand + " engine stopped.");
    }

    @Override
    public void displayInfo() {
        System.out.println("Truck -> Brand: " + brand + ", Year: " + year
                + ", Capacity: " + capacity + "t, Axles: " + numAxles);
    }
}

