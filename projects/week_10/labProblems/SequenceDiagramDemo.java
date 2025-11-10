// LAB PROBLEM 3 - Online Order Sequence Diagram

class Customer {
    void placeOrder(OrderService orderService) {
        System.out.println("Customer places an order.");
        orderService.processOrder();
    }
}

class OrderService {
    PaymentGateway paymentGateway = new PaymentGateway();
    InventoryService inventoryService = new InventoryService();

    void processOrder() {
        System.out.println("OrderService: Checking item availability...");
        if (inventoryService.checkItem()) {
            System.out.println("OrderService: Item available.");
            paymentGateway.makePayment();
            System.out.println("OrderService: Order confirmed.");
        } else {
            System.out.println("OrderService: Item not available.");
        }
    }
}

class PaymentGateway {
    void makePayment() {
        System.out.println("PaymentGateway: Payment processed successfully.");
    }
}

class InventoryService {
    boolean checkItem() {
        System.out.println("InventoryService: Checking stock...");
        return true; // assume available
    }
}

public class SequenceDiagramDemo {
    public static void main(String[] args) {
        Customer customer = new Customer();
        OrderService orderService = new OrderService();
        customer.placeOrder(orderService);
    }
}
