import java.util.Scanner;

abstract class Vehicle {
    String vehicleId;
    String brand;
    String model;
    int year;
    double mileage;
    String fuelType;
    String currentStatus;
    static int totalVehicles = 0;
    static double fleetValue = 0.0;
    static String companyName = "TransFleet Ltd";
    static double totalFuelConsumption = 0.0;

    public Vehicle(String vehicleId, String brand, String model, int year, double mileage, String fuelType, double value) {
        this.vehicleId = vehicleId;
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.mileage = mileage;
        this.fuelType = fuelType;
        this.currentStatus = "Idle";
        totalVehicles++;
        fleetValue += value;
    }

    abstract void assignDriver(Driver d);
    abstract double calculateRunningCost(double distance); 
    public void updateMileage(double km) { mileage += km; }
    public boolean checkServiceDue() { return mileage >= 10000; }

    public String toString() {
        return vehicleId + " | " + brand + " " + model + " | Year:" + year + " | Mileage:" + mileage + " | Fuel:" + fuelType + " | Status:" + currentStatus;
    }

    static double getFleetUtilization(List<Vehicle> list) {
        if (list.size() == 0) return 0.0;
        int inUse = 0;
        for (Vehicle v : list) if (!v.currentStatus.equalsIgnoreCase("Idle")) inUse++;
        return (inUse * 100.0) / list.size();
    }

    static double calculateTotalMaintenanceCost(List<Vehicle> list) {
        double cost = 0;
        for (Vehicle v : list) if (v.checkServiceDue()) cost += 5000; else cost += 1000;
        return cost;
    }

    static List<Vehicle> getVehiclesByType(List<Vehicle> list, Class<?> cls) {
        List<Vehicle> res = new ArrayList<>();
        for (Vehicle v : list) if (cls.isInstance(v)) res.add(v);
        return res;
    }
}

class Car extends Vehicle {
    int seating;

    public Car(String id, String brand, String model, int year, double mileage, String fuelType, double value, int seating) {
        super(id, brand, model, year, mileage, fuelType, value);
        this.seating = seating;
    }

    Driver assignedDriver;
    void assignDriver(Driver d) { assignedDriver = d; d.assignVehicle(this); currentStatus = "Assigned"; }
    double calculateRunningCost(double distance) {
        double fuelConsumption = distance / 15.0;
        totalFuelConsumption += fuelConsumption;
        return fuelConsumption * 90;
    }
}

class Bus extends Vehicle {
    int seatingCapacity;

    public Bus(String id, String brand, String model, int year, double mileage, String fuelType, double value, int seatingCapacity) {
        super(id, brand, model, year, mileage, fuelType, value);
        this.seatingCapacity = seatingCapacity;
    }

    Driver assignedDriver;
    void assignDriver(Driver d) { assignedDriver = d; d.assignVehicle(this); currentStatus = "Assigned"; }
    double calculateRunningCost(double distance) {
        double fuelConsumption = distance / 5.0;
        totalFuelConsumption += fuelConsumption;
        return fuelConsumption * 120;
    }
}

class Truck extends Vehicle {
    double loadCapacity;

    public Truck(String id, String brand, String model, int year, double mileage, String fuelType, double value, double loadCapacity) {
        super(id, brand, model, year, mileage, fuelType, value);
        this.loadCapacity = loadCapacity;
    }

    Driver assignedDriver;
    void assignDriver(Driver d) { assignedDriver = d; d.assignVehicle(this); currentStatus = "Assigned"; }
    double calculateRunningCost(double distance) {
        double fuelConsumption = distance / 3.0;
        totalFuelConsumption += fuelConsumption;
        return fuelConsumption * 130;
    }
}

class Driver {
    String driverId;
    String driverName;
    String licenseType;
    Vehicle assignedVehicle;
    int totalTrips;

    public Driver(String id, String name, String licenseType) {
        this.driverId = id;
        this.driverName = name;
        this.licenseType = licenseType;
        this.totalTrips = 0;
    }

    public void assignVehicle(Vehicle v) { assignedVehicle = v; }
    public void recordTrip(double distance) { totalTrips++; if (assignedVehicle != null) { assignedVehicle.updateMileage(distance); } }
    public String toString() { return driverId + " | " + driverName + " | License: " + licenseType + " | Trips: " + totalTrips + (assignedVehicle == null ? "" : " | Vehicle: " + assignedVehicle.vehicleId); }
}

public class VehicleFleet {
    public static void main(String[] args) {
        List<Vehicle> fleet = new ArrayList<>();
        Car c1 = new Car("V001","Toyota","Innova",2019,8500,"Diesel",1200000,7);
        Car c2 = new Car("V002","Hyundai","Verna",2018,12050,"Petrol",800000,5);
        Bus b1 = new Bus("V003","Volvo","9400",2017,22000,"Diesel",5000000,40);
        Truck t1 = new Truck("V004","AshokLeyland","Cargo",2016,18000,"Diesel",3500000,8000);

        fleet.add(c1); fleet.add(c2); fleet.add(b1); fleet.add(t1);

        Driver d1 = new Driver("D001","Aman","LMV");
        Driver d2 = new Driver("D002","Suresh","HMV");

        c1.assignDriver(d1);
        b1.assignDriver(d2);

        double cost1 = c1.calculateRunningCost(150);
        d1.recordTrip(150);

        double cost2 = b1.calculateRunningCost(300);
        d2.recordTrip(300);

        t1.currentStatus = "Idle";
        c2.currentStatus = "Idle";

        System.out.println("Fleet Summary:");
        for (Vehicle v : fleet) System.out.println(v);

        System.out.println();
        System.out.println("Drivers:");
        System.out.println(d1);
        System.out.println(d2);

        System.out.println();
        System.out.println("Trip Costs:");
        System.out.println("Car V001 trip cost: Rs." + cost1);
        System.out.println("Bus V003 trip cost: Rs." + cost2);

        System.out.println();
        System.out.println("Fleet Utilization: " + String.format("%.2f", Vehicle.getFleetUtilization(fleet)) + "%");
        System.out.println("Total Fuel Consumption: " + String.format("%.2f", Vehicle.totalFuelConsumption) + " liters");
        System.out.println("Estimated Maintenance Cost: Rs." + Vehicle.calculateTotalMaintenanceCost(fleet));
        System.out.println();

        List<Vehicle> cars = Vehicle.getVehiclesByType(fleet, Car.class);
        System.out.println("Cars in fleet:");
        for (Vehicle v : cars) System.out.println(v.vehicleId + " | " + v.brand + " " + v.model);
    }
}
