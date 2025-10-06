import java.util.Scanner;
public class Vehicle {
    private String vehicleId, brand, model;
    private double rentPerDay;
    private boolean isAvailable;
    private static int totalVehicles = 0, counter = 1;
    private static double totalRevenue = 0;
    private static String companyName = "Default Rentals";

    public Vehicle(String brand, String model, double rent) {
        this.vehicleId = "V" + counter++;
        this.brand = brand;
        this.model = model;
        this.rentPerDay = rent;
        this.isAvailable = true;
        totalVehicles++;
    }

    public double rentVehicle(int days) {
        if (isAvailable) {
            isAvailable = false;
            double amount = rentPerDay * days;
            totalRevenue += amount;
            return amount;
        }
        return 0;
    }

    public void returnVehicle() {
        isAvailable = true;
    }

    public void displayVehicleInfo() {
        System.out.println(vehicleId + " | " + brand + " " + model + " | Rent: " + rentPerDay + " | Available: " + isAvailable);
    }

    public static void setCompanyName(String name) {
        companyName = name;
    }

    public static void displayCompanyStats() {
        System.out.println("Company: " + companyName + " | Vehicles: " + totalVehicles + " | Revenue: " + totalRevenue);
    }
}

public class RentalSystem {
    public static void main(String[] args) {
        Vehicle.setCompanyName("ZoomRentals");
        Vehicle v1 = new Vehicle("Toyota", "Innova", 2000);
        Vehicle v2 = new Vehicle("Honda", "City", 1500);

        v1.displayVehicleInfo();
        System.out.println("Rent paid: " + v1.rentVehicle(3));
        v1.displayVehicleInfo();
        v1.returnVehicle();
        v1.displayVehicleInfo();

        Vehicle.displayCompanyStats();
    }
}
