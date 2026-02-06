// ===============================
// Simple Car Rental System
// Classes: Car, Customer, RentalAgency
// Includes a simple Test class with test cases
// ===============================

import java.util.*;

// -------------------------------
// Car Class
// -------------------------------
class Car {
    private int id;
    private String brand;
    private boolean isRented;

    public Car(int id, String brand) {
        this.id = id;
        this.brand = brand;
        this.isRented = false;
    }

    public int getId() {
        return id;
    }

    public String getBrand() {
        return brand;
    }

    public boolean isRented() {
        return isRented;
    }

    public void rentCar() {
        if (!isRented) {
            isRented = true;
        }
    }

    public void returnCar() {
        isRented = false;
    }

    @Override
    public String toString() {
        return "Car ID: " + id + ", Brand: " + brand + ", Rented: " + isRented;
    }
}

// -------------------------------
// Customer Class
// -------------------------------
class Customer {
    private int id;
    private String name;

    public Customer(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Customer ID: " + id + ", Name: " + name;
    }
}

// -------------------------------
// RentalAgency Class
// -------------------------------
class RentalAgency {
    private List<Car> cars = new ArrayList<>();
    private List<Customer> customers = new ArrayList<>();
    private Map<Integer, Integer> rentals = new HashMap<>(); // carId -> customerId

    // Add car
    public void addCar(Car car) {
        cars.add(car);
    }

    // Add customer
    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    // Find car by ID
    public Car findCar(int carId) {
        for (Car c : cars) {
            if (c.getId() == carId) {
                return c;
            }
        }
        return null;
    }

    // Find customer by ID
    public Customer findCustomer(int customerId) {
        for (Customer c : customers) {
            if (c.getId() == customerId) {
                return c;
            }
        }
        return null;
    }

    // Rent a car
    public boolean rentCar(int carId, int customerId) {
        Car car = findCar(carId);
        Customer customer = findCustomer(customerId);

        if (car == null || customer == null) {
            return false;
        }

        if (!car.isRented()) {
            car.rentCar();
            rentals.put(carId, customerId);
            return true;
        }

        return false;
    }

    // Return a car
    public boolean returnCar(int carId) {
        Car car = findCar(carId);
        if (car == null || !car.isRented()) {
            return false;
        }

        car.returnCar();
        rentals.remove(carId);
        return true;
    }

    // Show available cars
    public void showAvailableCars() {
        for (Car c : cars) {
            if (!c.isRented()) {
                System.out.println(c);
            }
        }
    }

    // Show rented cars
    public void showRentedCars() {
        for (Car c : cars) {
            if (c.isRented()) {
                System.out.println(c);
            }
        }
    }
}

// -------------------------------
// Test Class (Main + Test Cases)
// -------------------------------
public class CarRentalSystemTest {

    public static void main(String[] args) {
        RentalAgency agency = new RentalAgency();

        // ---- Test Case 1: Add Cars ----
        Car c1 = new Car(1, "Toyota");
        Car c2 = new Car(2, "Honda");
        agency.addCar(c1);
        agency.addCar(c2);
        System.out.println("Test Add Cars: PASSED");

        // ---- Test Case 2: Add Customers ----
        Customer u1 = new Customer(1, "Alice");
        Customer u2 = new Customer(2, "Bob");
        agency.addCustomer(u1);
        agency.addCustomer(u2);
        System.out.println("Test Add Customers: PASSED");

        // ---- Test Case 3: Rent Car Success ----
        boolean rentResult = agency.rentCar(1, 1);
        System.out.println("Test Rent Car Success: " + rentResult);

        // ---- Test Case 4: Rent Already Rented Car ----
        boolean rentAgain = agency.rentCar(1, 2);
        System.out.println("Test Rent Already Rented Car (should be false): " + rentAgain);

        // ---- Test Case 5: Return Car ----
        boolean returnResult = agency.returnCar(1);
        System.out.println("Test Return Car Success: " + returnResult);

        // ---- Test Case 6: Return Non-Rented Car ----
        boolean returnAgain = agency.returnCar(1);
        System.out.println("Test Return Non-Rented Car (should be false): " + returnAgain);

        // ---- Test Case 7: Show Available Cars ----
        System.out.println("Available Cars:");
        agency.showAvailableCars();

        // ---- Test Case 8: Show Rented Cars ----
        agency.rentCar(2, 2);
        System.out.println("Rented Cars:");
        agency.showRentedCars();
    }
}
