// TOPIC 2 - Object Diagram for Bank System

public class ObjectDiagramBank {
    public static void main(String[] args) {
        Bank bank = new Bank("Global Bank");

        Customer cust1 = new Customer(101, "Neha");
        Customer cust2 = new Customer(102, "Rohan");

        Account acc1 = new Account(201, 5000);
        Account acc2 = new Account(202, 8000);

        cust1.addAccount(acc1);
        cust2.addAccount(acc2);

        bank.addCustomer(cust1);
        bank.addCustomer(cust2);

        System.out.println("Runtime Object Relationships:");
        bank.displayCustomers();
    }
}
