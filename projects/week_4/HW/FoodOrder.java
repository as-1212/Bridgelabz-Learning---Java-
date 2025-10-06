import java.util.Scanner;
class FoodOrder {
    String customerName, foodItem;
    int quantity;
    double price;
    static final double rate = 100;

    FoodOrder() {
        this.customerName = "Unknown";
        this.foodItem = "Unknown";
        this.quantity = 0;
        this.price = 0;
    }
    FoodOrder(String foodItem) {
        this.customerName = "Customer";
        this.foodItem = foodItem;
        this.quantity = 1;
        this.price = rate;
    }
    FoodOrder(String foodItem, int quantity) {
        this.customerName = "Customer";
        this.foodItem = foodItem;
        this.quantity = quantity;
        this.price = quantity * rate;
    }
    void printBill() {
        System.out.println("Customer: " + customerName + " | Food: " + foodItem + " | Qty: " + quantity + " | Total: " + price);
    }
    public static void main(String[] args) {
        FoodOrder o1 = new FoodOrder();
        FoodOrder o2 = new FoodOrder("Burger");
        FoodOrder o3 = new FoodOrder("Pizza", 3);
        o1.printBill();
        o2.printBill();
        o3.printBill();
    }
}
