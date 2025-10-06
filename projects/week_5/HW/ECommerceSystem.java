import java.time.LocalDateTime;
import java.util.*;

final class Product {
    private final String productId;
    private final String name;
    private final String category;
    private final String manufacturer;
    private final double basePrice;
    private final double weight;
    private final String[] features;
    private final Map<String, String> specifications;

    private Product(String productId, String name, String category, String manufacturer, double basePrice, double weight, String[] features, Map<String, String> specifications) {
        if (productId == null || name == null) throw new IllegalArgumentException("product");
        this.productId = productId;
        this.name = name;
        this.category = category == null ? "" : category;
        this.manufacturer = manufacturer == null ? "" : manufacturer;
        this.basePrice = basePrice;
        this.weight = weight;
        this.features = features == null ? new String[0] : Arrays.copyOf(features, features.length);
        this.specifications = specifications == null ? Collections.emptyMap() : Collections.unmodifiableMap(new HashMap<>(specifications));
    }

    public static Product createElectronics(String id, String name, double price) {
        return new Product(id, name, "Electronics", "Generic", price, 1.0, new String[]{"warranty"}, Map.of("voltage","220V"));
    }

    public static Product createClothing(String id, String name, double price) {
        return new Product(id, name, "Clothing", "Generic", price, 0.3, new String[]{"fabric"}, Map.of("material","cotton"));
    }

    public static Product createBooks(String id, String name, double price) {
        return new Product(id, name, "Books", "Publisher", price, 0.5, new String[]{"ISBN"}, Map.of("isbn","000-000"));
    }

    public String getProductId() { return productId; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public String getManufacturer() { return manufacturer; }
    public double getBasePrice() { return basePrice; }
    public double getWeight() { return weight; }
    public String[] getFeatures() { return Arrays.copyOf(features, features.length); }
    public Map<String, String> getSpecifications() { return new HashMap<>(specifications); }

    public final double calculateTax(String region) {
        if ("EU".equalsIgnoreCase(region)) return basePrice * 0.20;
        if ("US".equalsIgnoreCase(region)) return basePrice * 0.08;
        return basePrice * 0.10;
    }

    @Override
    public String toString() {
        return name + " (" + productId + ") $" + basePrice;
    }
}

class Customer {
    private final String customerId;
    private final String email;
    private String name;
    private String phoneNumber;
    private String preferredLanguage;
    private final String accountCreationDate;
    private int creditRating;

    Customer(String customerId, String email, String name, String phoneNumber, String preferredLanguage) {
        this.customerId = customerId;
        this.email = email;
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.preferredLanguage = preferredLanguage;
        this.accountCreationDate = LocalDateTime.now().toString();
        this.creditRating = 600;
    }

    public String getCustomerId() { return customerId; }
    public String getEmail() { return email; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    public String getPreferredLanguage() { return preferredLanguage; }
    public void setPreferredLanguage(String preferredLanguage) { this.preferredLanguage = preferredLanguage; }
    String getCreditRating() { return Integer.toString(creditRating); }
    public Map<String, String> getPublicProfile() { return Map.of("name", name, "since", accountCreationDate); }
}

class ShoppingCart {
    private final String cartId;
    private final String customerId;
    private final List<CartItem> items = new ArrayList<>();
    private double totalAmount;
    private int itemCount;

    static class CartItem {
        final Product product;
        final int quantity;
        CartItem(Product p, int q) { product = p; quantity = q; }
    }

    ShoppingCart(String cartId, String customerId) {
        this.cartId = cartId;
        this.customerId = customerId;
        this.totalAmount = 0.0;
        this.itemCount = 0;
    }

    public String getCartId() { return cartId; }
    public String getCustomerId() { return customerId; }

    public boolean addItem(Object productObj, int quantity) {
        if (!(productObj instanceof Product)) return false;
        if (quantity <= 0) return false;
        Product p = (Product) productObj;
        items.add(new CartItem(p, quantity));
        itemCount += quantity;
        totalAmount += p.getBasePrice() * quantity;
        return true;
    }

    private double calculateDiscount() {
        if (itemCount > 5) return totalAmount * 0.05;
        return 0.0;
    }

    Map<String, Object> getCartSummary() {
        double discount = calculateDiscount();
        double finalAmount = totalAmount - discount;
        return Map.of("cartId", cartId, "items", itemCount, "total", totalAmount, "discount", discount, "final", finalAmount);
    }
}

class Order {
    private final String orderId;
    private final LocalDateTime orderTime;
    private final String customerId;
    private final Map<String, Object> summary;

    Order(String orderId, String customerId, Map<String, Object> summary) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.orderTime = LocalDateTime.now();
        this.summary = new HashMap<>(summary);
    }

    public String getOrderId() { return orderId; }
    public LocalDateTime getOrderTime() { return orderTime; }
    public String getCustomerId() { return customerId; }
    public Map<String, Object> getSummary() { return new HashMap<>(summary); }
}

class PaymentProcessor {
    private final String processorId;
    private final String securityKey;

    PaymentProcessor(String processorId, String securityKey) {
        this.processorId = processorId;
        this.securityKey = securityKey;
    }

    boolean charge(double amount) {
        return amount > 0;
    }
}

class ShippingCalculator {
    private final Map<String, Double> shippingRates;

    ShippingCalculator(Map<String, Double> rates) {
        this.shippingRates = new HashMap<>(rates);
    }

    double calculate(String region, double weight) {
        return shippingRates.getOrDefault(region, 10.0) * Math.max(1.0, weight);
    }
}

final class ECommerceSystem {
    private static final Map<String, Product> productCatalog = new HashMap<>();

    static boolean addProductToCatalog(Product p) {
        if (p == null) return false;
        productCatalog.put(p.getProductId(), p);
        return true;
    }

    static boolean processOrder(Object orderObj, Object customerObj) {
        if (!(orderObj instanceof Order)) return false;
        if (!(customerObj instanceof Customer)) return false;
        Order o = (Order) orderObj;
        return true;
    }

    public static void main(String[] args) {
        Product phone = Product.createElectronics("PR-001", "SmartPhone X", 699.99);
        Product tshirt = Product.createClothing("PR-002", "T-Shirt", 19.99);
        addProductToCatalog(phone);
        addProductToCatalog(tshirt);

        Customer c = new Customer("CUST-1", "alice@example.com", "Alice", "999888777", "EN");
        ShoppingCart cart = new ShoppingCart("CART-1", c.getCustomerId());
        cart.addItem(phone, 1);
        cart.addItem(tshirt, 3);
        Map<String, Object> summary = cart.getCartSummary();
        Order order = new Order("ORD-1001", c.getCustomerId(), summary);
        PaymentProcessor pp = new PaymentProcessor("PAY-1", "KEY-XYZ");
        ShippingCalculator sc = new ShippingCalculator(Map.of("US", 5.0, "EU", 8.0));
        boolean charged = pp.charge((Double) summary.get("final"));
        double shipping = sc.calculate("US", phone.getWeight() + tshirt.getWeight() * 3);
        System.out.println("Cart summary: " + summary);
        System.out.println("Order created: " + order.getOrderId() + " at " + order.getOrderTime());
        System.out.println("Payment charged: " + charged);
        System.out.println("Estimated shipping: " + shipping);
    }
}
