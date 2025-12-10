package M2_Activity6;



public class Truck extends Vehicle implements Refuelable {
    public Truck(String brand, int numberOfWheels) {
        super(numberOfWheels, brand);
    }

    @Override
    public void startEngine() {
        System.out.println( getBrand() + " Truck engine started with " + getNumberOfWheels() + " Wheels");
    }

    @Override
    public void refuel() {
        System.out.println("Refueling the " + getBrand() + " truck.");
    }
    
    @Override
    public void destroy() {
        System.out.println("Destroying the " + getBrand() + " Truck!");
    }
}

