// LAB PROBLEM 4 - ATM System Use Cases

class ATM {
    void withdrawMoney() {
        System.out.println("Money withdrawn successfully.");
    }

    void checkBalance() {
        System.out.println("Current balance: ₹10,000");
    }

    void depositMoney() {
        System.out.println("Money deposited successfully.");
    }
}

class User {
    void performActions(ATM atm) {
        atm.checkBalance();
        atm.withdrawMoney();
        atm.depositMoney();
    }
}

public class ATMUseCase {
    public static void main(String[] args) {
        User user = new User();
        ATM atm = new ATM();
        user.performActions(atm);
    }
}
