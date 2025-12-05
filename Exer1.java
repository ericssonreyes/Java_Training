package Exercise1;

public class Exer1 {


    public static void main(String[] args) {
        // Create car using no-args constructor
        Car car1 = new Car();
        // Assign values using setters
        car1.setBrand("Toyota");
        car1.setModel("Corolla");
        car1.setYear(2020);

        // Create car using parameterized constructor
        Car car2 = new Car("Honda", "Civic", 2022);

        // Call the method to display info
        car1.displayInfo();
        car2.displayInfo();
        

        // Example of using getters
        System.out.println("Car 1 Brand: " + car1.getBrand());
        System.out.println("Car 2 Model: " + car2.getModel());

    }
}
