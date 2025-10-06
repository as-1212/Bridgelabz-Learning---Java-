import java.time.Scanner;
public class Car {
    String brand;
    String model;
    int year;
    String color;
    boolean isRunning;
    public Car(String brand, String model, int year, String color) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.color = color;
        this.isRunning = false;
    }
    public void startEngine() {
        if (!isRunning) {
            isRunning = true;
            System.out.println(brand + " " + model + " engine started!");
        } 
        else {
            System.out.println(brand + " " + model + " is already running.");
        }
    }
    public void stopEngine() {
        if (isRunning) {
            isRunning = false;
            System.out.println(brand + " " + model + " engine stopped.");
        } 
        else {
            System.out.println(brand + " " + model + " is already off.");
        }
    }
    public void displayInfo() {
        System.out.println("Car Info: " + brand + " " + model + " (" + year + "), " + color);
    }
    public int getAge() {
        return Year.now().getValue() - year;
    }
    public static void main(String[] args) {
        Car c1 = new Car("Toyota", "Corolla", 2018, "Red");
        Car c2 = new Car("Tesla", "Model 3", 2021, "Black");
        Car c3 = new Car("Ford", "Mustang", 2015, "Blue");
        c1.startEngine();
        c1.displayInfo();
        System.out.println("Age: " + c1.getAge() + " years\n");
        c2.startEngine();
        c2.stopEngine();
        c2.displayInfo();
        System.out.println("Age: " + c2.getAge() + " years\n");
        c3.displayInfo();
        c3.startEngine();
        System.out.println("Age: " + c3.getAge() + " years\n");
    }
}