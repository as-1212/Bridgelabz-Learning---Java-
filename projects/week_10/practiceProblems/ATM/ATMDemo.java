import java.util.Scanner;
public class ATMDemo {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount("AC123", 5000, 1234);
        ATM atm = new ATM(acc);
        Customer c1 = new Customer("Ravi", atm);

        c1.performWithdrawal(1234, 1000); // correct PIN
        c1.performWithdrawal(9999, 500);  // incorrect PIN
    }
}
