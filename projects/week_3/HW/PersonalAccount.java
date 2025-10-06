import java.util.Scanner;
public class PersonalAccount {
    private String accountHolderName;
    private String accountNumber;
    private double currentBalance;
    private double totalIncome;
    private double totalExpenses;
    private static int totalAccounts = 0;
    private static String bankName = "Default Bank";
    private static int counter = 1;

    public PersonalAccount(String name, double openingBalance) {
        this.accountHolderName = name;
        this.accountNumber = generateAccountNumber();
        this.currentBalance = openingBalance;
        this.totalIncome = openingBalance;
        this.totalExpenses = 0.0;
        totalAccounts++;
    }

    public static void setBankName(String name) { bankName = name; }
    public static int getTotalAccounts() { return totalAccounts; }
    public static String generateAccountNumber() { return String.format("PA%04d", counter++); }

    public void addIncome(double amount, String description) {
        if (amount <= 0) System.out.println("Invalid income: " + description);
        else { currentBalance += amount; totalIncome += amount; }
    }

    public void addExpense(double amount, String description) {
        if (amount <= 0 || amount > currentBalance) System.out.println("Invalid expense: " + description);
        else { currentBalance -= amount; totalExpenses += amount; }
    }

    public double calculateSavings() { return totalIncome - totalExpenses; }

    public void displayAccountSummary() {
        System.out.println("Bank: " + bankName);
        System.out.println("Holder: " + accountHolderName);
        System.out.println("Account#: " + accountNumber);
        System.out.println("Balance: " + currentBalance);
        System.out.println("Total Income: " + totalIncome);
        System.out.println("Total Expenses: " + totalExpenses);
        System.out.println("Savings: " + calculateSavings());
        System.out.println("---------------------------");
    }
}

public class Assignment1_PersonalFinanceManager {
    public static void main(String[] args) {
        PersonalAccount.setBankName("Nova Bank");
        PersonalAccount a1 = new PersonalAccount("Alice", 5000);
        PersonalAccount a2 = new PersonalAccount("Bob", 2000);
        PersonalAccount a3 = new PersonalAccount("Charlie", 10000);

        a1.addIncome(2500, "Freelance");
        a1.addExpense(1200, "Rent");
        a1.addExpense(7000, "Invalid");

        a2.addIncome(3000, "Salary");
        a2.addExpense(500, "Groceries");

        a3.addExpense(1500, "Equipment");
        a3.addIncome(2000, "Bonus");

        a1.displayAccountSummary();
        a2.displayAccountSummary();
        a3.displayAccountSummary();

        System.out.println("Total Accounts: " + PersonalAccount.getTotalAccounts());
        System.out.println("Bank name is shared across accounts to demonstrate static vs instance members.");
    }
}
