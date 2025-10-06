import java.util.Scanner;
class BankAccount {
    String accountHolder;
    int accountNumber;
    double balance;

    BankAccount() {
        this.accountHolder = "Unknown";
        this.accountNumber = new Random().nextInt(10000);
        this.balance = 0;
    }
    BankAccount(String name) {
        this.accountHolder = name;
        this.accountNumber = new Random().nextInt(10000);
        this.balance = 0;
    }
    BankAccount(String name, double balance) {
        this.accountHolder = name;
        this.accountNumber = new Random().nextInt(10000);
        this.balance = balance;
    }
    void deposit(double amount) { balance += amount; }
    void withdraw(double amount) { if(balance >= amount) balance -= amount; }
    void displayAccount() {
        System.out.println("Holder: " + accountHolder + " | Acc#: " + accountNumber + " | Balance: " + balance);
    }
    public static void main(String[] args) {
        BankAccount b1 = new BankAccount();
        BankAccount b2 = new BankAccount("Riya");
        BankAccount b3 = new BankAccount("Amit", 5000);
        b1.deposit(1000);
        b2.deposit(2000);
        b3.withdraw(1500);
        b1.displayAccount();
        b2.displayAccount();
        b3.displayAccount();
    }
}
