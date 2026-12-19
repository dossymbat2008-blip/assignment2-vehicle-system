public class Motorcycle extends Vehicle {
    private boolean hasSidecar;

    public Motorcycle(String brand, int year, boolean hasSidecar) {
        super(brand, year);
        this.hasSidecar = hasSidecar;
    }


    public void startEngine() {
        System.out.println("Motorcycle engine starts: brrr!");
    }


    public void stopEngine() {
        System.out.println("Motorcycle engine stops.");
    }


    public void displayInfo() {
        super.displayInfo();
        System.out.println("Has sidecar: " + hasSidecar);
    }
}