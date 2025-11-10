// TOPIC 3 - Sequence Diagram for Online Shopping

class Cart {
    void addItem(String item) {
        System.out.println("Item added to cart: " + item);
    }
}

class PaymentService {
    boolean makePayment(double amount) {
        System.out.println("Processing payment of ₹" + amount + "...");
        return true;
    }
}

class OrderService {
    void confirmOrder() {
        System.out.println("Order confirmed and placed successfully!");
    }
}

class CustomerShopping {
    void placeOrder() {
        Cart cart = new Cart();
        PaymentService payment = new PaymentService();
        OrderService order = new OrderService();

        cart.addItem("Laptop");
        if (payment.makePayment(65000)) {
            order.confirmOrder();
        }
    }
}

public class ShoppingSequenceDemo {
    public static void main(String[] args) {
        CustomerShopping customer = new CustomerShopping();
        customer.placeOrder();
    }
}
