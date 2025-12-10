package M2_Activity6;



public class Car extends Vehicle implements Refuelable {
    public Car(String brand, int numberOfWheels) {
        super(numberOfWheels, brand);
    }

    @Override
    public void startEngine() {
        System.out.println( getBrand() +" Car engine started with " + getNumberOfWheels() + " Wheels");
    }

    @Override
    public void refuel() {
        System.out.println("Refueling the " + getBrand() + " Car");
    }
    
    @Override
    public void destroy() {
        System.out.println("Destroying " + getBrand() + " Car!");
    }
}
