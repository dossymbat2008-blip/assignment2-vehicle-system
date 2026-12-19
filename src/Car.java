// Car is a subclass of Vehicle
public class Car extends Vehicle {
    private int doors;
    private String fuelType;

    public Car(String brand, int year, int doors, String fuelType) {
        super(brand, year);   // calls the Vehicle constructor
        this.doors = doors;
        this.fuelType = fuelType;
    }

    @Override
    public void startEngine() {
        System.out.println("Car engine starts: vroom!");
    }

    @Override
    public void stopEngine() {
        System.out.println("Car engine stops.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Doors: " + doors + ", Fuel: " + fuelType);
    }
}