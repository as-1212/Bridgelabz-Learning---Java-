
interface Discount {
    double apply(double amount);
}

public class Payment {
    void processTransaction(double amount) {
        // Local inner class
        class Validator {
            boolean isValid(double amt) {
                return amt > 0;
            }
        }

        Validator validator = new Validator();
        if (validator.isValid(amount)) {
            // Anonymous inner class
            Discount discount = new Discount() {
                public double apply(double amt) {
                    return amt * 0.9; // 10% discount
                }
            };
            double finalAmount = discount.apply(amount);
            System.out.println("Transaction valid. Final amount after discount: " + finalAmount);
        } else {
            System.out.println("Invalid payment amount!");
        }
    }

    public static void main(String[] args) {
        Payment p = new Payment();
        p.processTransaction(1000);
    }
}
