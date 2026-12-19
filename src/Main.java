public class Main {
    public static void main(String[] args) {
        // 1. create vehicles
        Car car = new Car("Toyota", 2020, 4, "Petrol");
        Motorcycle moto = new Motorcycle("Yamaha", 2019, false);
        Truck truck = new Truck("Volvo", 2018, 20.5, 3);

        // 2. create drivers
        Driver d1 = new Driver("Daniyar", "KZ1234");
        Driver d2 = new Driver("Dana", "KZ5678");

        // 3. assign drivers (d1 drives two vehicles)
        car.setDriver(d1);
        moto.setDriver(d1);
        truck.setDriver(d2);

        // 4. array of vehicles
        Vehicle[] vehicles = {car, moto, truck};

        // 5. loop over all vehicles
        for (Vehicle v : vehicles) {
            System.out.println("------------");
            v.startEngine();
            v.displayInfo();
            v.stopEngine();
            v.showDriver();   // 6. driver info
        }
    }
}