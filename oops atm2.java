abstract class ATM {
    abstract void deposit(double amount);
    abstract void withdraw(double amount);
    abstract void checkBalance();
}

class UserAccount extends ATM {
    private double balance = 5000;   // Encapsulation

    @Override
    void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    @Override
    void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient Balance");
        }
    }

    @Override
    void checkBalance() {
        System.out.println("Current Balance: " + balance);
    }
}

public class Main {
    public static void main(String[] args) {
        UserAccount user = new UserAccount();

        user.checkBalance();
        user.deposit(1000);
        user.withdraw(2000);
        user.checkBalance();
    }
}