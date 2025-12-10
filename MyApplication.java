package M2_Activity6;

public class MyApplication {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Car car = new Car("Toyota",4);
        Truck truck = new Truck("Foton", 6);

         
         car.startEngine();
         car.refuel();

         truck.startEngine();
         truck.refuel();

         destroyVehicle(car);
         destroyVehicle(truck);
     }

     public static void destroyVehicle(Vehicle v) {
         v.destroy();
     }
 }
