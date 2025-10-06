import java.util.Scanner;
class Product {
    String productId;
    String productName;
    double price;
    String category;
    int stockQuantity;
    static int totalProducts = 0;
    static String[] categories = {"Electronics","Clothing","Grocery","Books","Home"};
    static int counter = 1;

    public Product(String name, double price, String category, int stockQuantity) {
        this.productId = String.format("P%03d", counter++);
        this.productName = name;
        this.price = price;
        this.category = category;
        this.stockQuantity = stockQuantity;
        totalProducts++;
    }

    public static Product findProductById(Product[] products, String productId) {
        for (Product p : products) if (p != null && p.productId.equals(productId)) return p;
        return null;
    }

    public static Product[] getProductsByCategory(Product[] products, String category) {
        int c = 0;
        for (Product p : products) if (p != null && p.category.equalsIgnoreCase(category)) c++;
        Product[] res = new Product[c];
        int i = 0;
        for (Product p : products) if (p != null && p.category.equalsIgnoreCase(category)) res[i++] = p;
        return res;
    }
}
class ShoppingCart {
    String cartId;
    String customerName;
    Product[] products;
    int[] quantities;
    double cartTotal;
    static int counter = 1;

    public ShoppingCart(String customerName, int capacity) {
        this.cartId = String.format("C%03d", counter++);
        this.customerName = customerName;
        this.products = new Product[capacity];
        this.quantities = new int[capacity];
        this.cartTotal = 0.0;
    }
    public boolean addProduct(Product product, int quantity) {
        if (product == null || quantity <= 0 || product.stockQuantity < quantity) return false;
        for (int i = 0; i < products.length; i++) {
            if (products[i] != null && products[i].productId.equals(product.productId)) {
                if (product.stockQuantity < quantity + quantities[i]) return false;
                quantities[i] += quantity;
                product.stockQuantity -= quantity;
                calculateTotal();
                return true;
            }
        }
        for (int i = 0; i < products.length; i++) {
            if (products[i] == null) {
                products[i] = product;
                quantities[i] = quantity;
                product.stockQuantity -= quantity;
                calculateTotal();
                return true;
            }
        }
        return false;
    }

    public boolean removeProduct(String productId) {
        for (int i = 0; i < products.length; i++) {
            if (products[i] != null && products[i].productId.equals(productId)) {
                products[i].stockQuantity += quantities[i];
                products[i] = null;
                quantities[i] = 0;
                compact();
                calculateTotal();
                return true;
            }
        }
        return false;
    }

    private void compact() {
        int w = 0;
        for (int r = 0; r < products.length; r++) {
            if (products[r] != null) {
                products[w] = products[r];
                quantities[w] = quantities[r];
                if (w != r) { products[r] = null; quantities[r] = 0; }
                w++;
            }
        }
    }

    public void calculateTotal() {
        cartTotal = 0.0;
        for (int i = 0; i < products.length; i++) if (products[i] != null) cartTotal += products[i].price * quantities[i];
    }

    public void displayCart() {
        System.out.println("Cart: " + cartId + " | Customer: " + customerName);
        boolean empty = true;
        for (int i = 0; i < products.length; i++) {
            if (products[i] != null) {
                empty = false;
                System.out.println(products[i].productId + " | " + products[i].productName + " | " + products[i].price + " x " + quantities[i]);
            }
        }
        if (empty) System.out.println("Cart is empty");
        System.out.println("Total: " + cartTotal);
        System.out.println("---------------------------");
    }

    public void checkout() {
        if (cartTotal == 0) System.out.println("Nothing to checkout.");
        else {
            System.out.println("Checked out: " + cartId + " | Amount Paid: " + cartTotal);
            for (int i = 0; i < products.length; i++) { products[i] = null; quantities[i] = 0; }
            cartTotal = 0.0;
        }
        System.out.println("---------------------------");
    }
}
public class ShoppingCartSystem {
    public static void main(String[] args) {
        Product[] catalog = new Product[10];
        catalog[0] = new Product("Phone X", 69999, "Electronics", 10);
        catalog[1] = new Product("Headphones", 2999, "Electronics", 20);
        catalog[2] = new Product("Laptop Pro", 129999, "Electronics", 5);
        catalog[3] = new Product("T-Shirt", 799, "Clothing", 50);
        catalog[4] = new Product("Jeans", 1999, "Clothing", 30);
        catalog[5] = new Product("Rice 10kg", 549, "Grocery", 40);
        catalog[6] = new Product("Olive Oil 1L", 799, "Grocery", 25);
        catalog[7] = new Product("Novel A", 399, "Books", 15);
        catalog[8] = new Product("Cookbook", 599, "Books", 12);
        catalog[9] = new Product("Mixer Grinder", 3499, "Home", 8);

        ShoppingCart cart = new ShoppingCart("Alice", 20);

        System.out.println("Browse Electronics:");
        for (Product p : Product.getProductsByCategory(catalog, "Electronics")) {
            System.out.println(p.productId + " | " + p.productName + " | " + p.price + " | Stock: " + p.stockQuantity);
        }
        System.out.println("---------------------------");

        cart.addProduct(Product.findProductById(catalog, "P001"), 1);
        cart.addProduct(Product.findProductById(catalog, "P002"), 2);
        cart.displayCart();

        cart.removeProduct("P002");
        cart.displayCart();

        cart.addProduct(Product.findProductById(catalog, "P003"), 1);
        cart.addProduct(Product.findProductById(catalog, "P005"), 2);
        cart.displayCart();

        cart.checkout();

        System.out.println("Post-Checkout Stock Snapshot:");
        for (Product p : catalog) {
            System.out.println(p.productId + " | " + p.productName + " | Stock: " + p.stockQuantity);
        }
    }
}
