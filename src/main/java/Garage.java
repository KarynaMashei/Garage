import java.util.Set;
import java.util.TreeMap;

public class Garage {
    private String name;
    private String address;
    private String phone;
    private TreeMap<Car, Owner> cars = new TreeMap<>();

    public Garage(String name, String address, String phone) {
        this.name = name;
        this.address = address;
        this.phone = phone;
    }

    public String getName()    { return name; }
    public String getAddress() { return address; }
    public String getPhone()   { return phone; }

    public void setName(String name)       { this.name = name; }
    public void setAddress(String address) { this.address = address; }
    public void setPhone(String phone)     { this.phone = phone; }

    public void addCar(Car c, Owner ow) {
        boolean isExists = cars.containsKey(c);
        if (isExists == false) {
            cars.put(c, ow);
            System.out.println("Added: " + c.getModel());
        } else
            System.out.println("Already exists: " + c.getModel());
    }

    public void addCar(Car c, Owner ow, String service) {
        c.setServiceType(service);
        addCar(c, ow);
    }

    public void printCarsInProcess() {
        System.out.println("************************");
        System.out.println("Garage: " + name);
        System.out.println("Address: " + address);
        System.out.println("Phone: " + phone);
        System.out.println("\t\tCars in process:");
        Set<Car> keys = cars.keySet();
        for (Car key : keys) {
            System.out.println(key);
            Owner value = cars.get(key);
            System.out.println("Owner: " + value);
        }
        System.out.println("************************");
    }

    public void returnCarToOwner(String regNumber) {
        for (Car c : cars.keySet()) {
            if (c.getRegNumber().equals(regNumber)) {
                cars.remove(c);
                System.out.println("Car returned: " + regNumber);
                return;
            }
        }
        System.out.println("ERROR: wrong regNumber " + regNumber);
    }
}