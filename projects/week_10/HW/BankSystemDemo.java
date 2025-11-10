// TOPIC 1 - Class Diagram for Bank Account System

import java.util.*;

class Account {
    private int accountNumber;
    private double balance;

    public Account(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: ₹" + amount);
    }

    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: ₹" + amount);
        } else {
            System.out.println("Insufficient funds!");
        }
    }

    public double getBalance() {
        return balance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }
}

class Customer {
    private int customerID;
    private String name;
    private List<Account> accounts = new ArrayList<>();

    public Customer(int customerID, String name) {
        this.customerID = customerID;
        this.name = name;
    }

    public void addAccount(Account acc) {
        accounts.add(acc);
    }

    public void displayAccounts() {
        System.out.println("Accounts for " + name + ":");
        for (Account acc : accounts) {
            System.out.println(" - Account No: " + acc.getAccountNumber() + " | Balance: ₹" + acc.getBalance());
        }
    }
}

class Bank {
    private String bankName;
    private List<Customer> customers = new ArrayList<>();

    public Bank(String bankName) {
        this.bankName = bankName;
    }

    public void addCustomer(Customer c) {
        customers.add(c);
    }

    public void displayCustomers() {
        System.out.println("Customers of " + bankName + ":");
        for (Customer c : customers) {
            c.displayAccounts();
        }
    }
}

public class BankSystemDemo {
    public static void main(String[] args) {
        Bank bank = new Bank("National Bank");
        Customer cust1 = new Customer(101, "Aarav");
        Account acc1 = new Account(5001, 10000);
        cust1.addAccount(acc1);
        bank.addCustomer(cust1);

        acc1.deposit(2000);
        acc1.withdraw(1500);

        bank.displayCustomers();
    }
}
