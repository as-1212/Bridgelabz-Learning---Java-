class Car {
    private String brand;
    private String model;
    private double price;
    public Car(String brand, String model, double price) {
        this.brand = brand;
        this.model = model;
        this.price = price;
    }
    @Override
    public String toString() {
        return "Car [Brand=" + brand + ", Model=" + model + ", Price=$" + price + "]";
    }
}
public class CarDetails {
    public static void main(String[] args) {
        Car c = new Car("Toyota", "Innova", 2000000);
        System.out.println("Car details using toString(): " + c);
        System.out.println("Class name: " + c.getClass().getName());
    }
}
