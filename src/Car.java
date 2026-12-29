public class Car extends Vehicle {
    private int doors;
    private String fuelType;

    public Car(String brand, int year, int doors, String fuelType) {
        super(brand, year);
        this.doors = doors;
        this.fuelType = fuelType;
    }

    @Override
    public void startEngine() {
        System.out.println("Car " + brand + " (" + fuelType + ") engine started.");
    }

    @Override
    public void stopEngine() {
        System.out.println("Car " + brand + " engine stopped.");
    }

    @Override
    public void displayInfo() {
        System.out.println("Car -> Brand: " + brand + ", Year: " + year
                + ", Doors: " + doors + ", Fuel: " + fuelType);
    }
}

