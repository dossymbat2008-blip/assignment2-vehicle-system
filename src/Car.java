public class Car extends Vehicle {
    private int doors;
    private String fuelType;

    public Car(String brand, int year, int doors, String fuelType) {
        super(brand, year);   // calls the Vehicle constructor
        this.doors = doors;
        this.fuelType = fuelType;
    }


    public void startEngine() {
        System.out.println("Car engine starts: vroom!");
    }


    public void stopEngine() {
        System.out.println("Car engine stops.");
    }


    public void displayInfo() {
        super.displayInfo();
        System.out.println("Doors: " + doors + ", Fuel: " + fuelType);
    }
}