public class Main {

    public static void main(String[] args) {


        Car car = new Car("Toyota", 2022, 4, "Petrol");

        Motorcycle motorcycle = new Motorcycle("Yamaha", 2023, false);

        Truck truck = new Truck("Volvo", 2021, 15.5, 3);


        Driver driver1 = new Driver("Alex", "A12345");
        Driver driver2 = new Driver("John", "B67890");


        car.assignDriver(driver1);
        motorcycle.assignDriver(driver2);
        truck.assignDriver(driver1);


        Vehicle[] vehicles = {car, motorcycle, truck};


        for (Vehicle vehicle : vehicles) {

            System.out.println("\n----------------------");

            vehicle.startEngine();

            vehicle.displayInfo();

            vehicle.stopEngine();

            System.out.println("\nDriver information:");
            vehicle.displayDriverInfo();
        }
    }
}