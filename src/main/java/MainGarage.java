public class MainGarage {
    public static void main(String[] args) {
        Car c1 = new Car("Toyota", 2020, "ABC-001", "C001");
        Car c2 = new Car("BMW", 2018, "ABC-002", "C002");
        Car c3 = new Car("Honda", 2021, "ABC-003", "C003");
        Car c4 = new Car("Audi", 2019, "ABC-004", "C004");
        Car c5 = new Car("Mercedes", 2022, "ABC-005", "C005");

        Owner o1 = new Owner("John Smith", "555-1001", 101, "12 Oak Street");
        Owner o2 = new Owner("Mary Johnson", "555-1002", 102, "34 Maple Avenue");
        Owner o3 = new Owner("David Brown", "555-1003", 103, "56 Pine Road");
        Owner o4 = new Owner("Sarah Davis", "555-1004", 104, "78 Cedar Lane");
        Owner o5 = new Owner("Michael Wilson", "555-1005", 105, "90 Birch Drive");

        Garage garage = new Garage("AutoFix", "5 Repair Street", "555-0001");

        garage.addCar(c1, o1, "Oil change");
        garage.addCar(c2, o2, "Brake repair");
        garage.addCar(c3, o3, "Engine check");
        garage.addCar(c4, o4, "Tire change");
        garage.addCar(c5, o5, "Full service");
        garage.printCarsInProcess();

        garage.addCar(c1, o1);
        garage.returnCarToOwner("ABC-003");
        garage.printCarsInProcess();

        garage.returnCarToOwner("XYZ-999");
    }
}