class Delivery {
    void calculate(int distance) {
        System.out.println("Basic Delivery: Cost = " + (distance * 10));
    }
    void calculate(int distance, int priorityFee) {
        System.out.println("Premium Delivery: Cost = " + (distance * 10 + priorityFee));
    }
    void calculate(int distance, int orders, double discount) {
        double cost = distance * 10 - orders * discount;
        System.out.println("Group Delivery: Cost = " + cost);
    }
    void calculate(int distance, double discountPercent, int amount) {
        double cost = distance * 10;
        cost = cost - cost * (discountPercent / 100);
        if (amount > 500) cost = 0;
        System.out.println("Festival Delivery: Cost = " + cost);
    }
}
public class FoodApp {
    public static void main(String[] args) {
        Delivery d = new Delivery();
        d.calculate(5);
        d.calculate(5, 20);
        d.calculate(5, 3, 5.0);
        d.calculate(5, 10.0, 600);
    }
}
