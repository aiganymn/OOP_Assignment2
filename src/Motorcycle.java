public class Motorcycle extends Vehicle {
    private boolean hasSidecar;

    public Motorcycle(String brand, int year, boolean hasSidecar) {
        super(brand, year);
        this.hasSidecar = hasSidecar;
    }

    @Override
    public void startEngine() {
        System.out.println("Motorcycle " + brand + " engine started.");
    }

    @Override
    public void stopEngine() {
        System.out.println("Motorcycle " + brand + " engine stopped.");
    }

    @Override
    public void displayInfo() {
        System.out.println("Motorcycle -> Brand: " + brand + ", Year: " + year
                + ", Sidecar: " + (hasSidecar ? "yes" : "no"));
    }
}

