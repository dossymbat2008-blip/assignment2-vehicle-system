// Abstract superclass for all vehicles
public abstract class Vehicle {
    private String brand;
    protected int year;
    private Driver driver;   // each vehicle has a driver

    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    // abstract methods: every subclass must write them
    public abstract void startEngine();
    public abstract void stopEngine();

    // concrete method: the same for all vehicles
    public void displayInfo() {
        System.out.println("Brand: " + brand + ", Year: " + year);
    }

    public String getBrand() {
        return brand;
    }

    public Driver getDriver() {
        return driver;
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    // prints driver info safely
    public void showDriver() {
        if (driver == null) {
            System.out.println("No driver assigned");
        } else {
            driver.displayDriverInfo();
        }
    }
}