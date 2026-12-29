public class Main {
    public static void main(String[] args) {
        Car car = new Car("Toyota", 2022, 4, "Hybrid");
        Motorcycle motorcycle = new Motorcycle("Yamaha", 2021, false);
        Truck truck = new Truck("Volvo", 2020, 18.5, 3);

        Driver driver1 = new Driver("Aliya", "KZ-482910");
        Driver driver2 = new Driver("Dias", "KZ-991042");

        car.setDriver(driver1);
        motorcycle.setDriver(driver1);
        truck.setDriver(null);

        Vehicle[] vehicles = {car, motorcycle, truck};

        for (Vehicle v : vehicles) {
            if (v == null) {
                continue;
            }
            v.startEngine();
            v.displayInfo();
            v.displayDriverInfo();
            v.stopEngine();
            System.out.println("----------------------------------------");
        }

        truck.setDriver(driver2);
        System.out.println("After assigning driver to truck:");
        truck.displayDriverInfo();
    }
}
