package index;


abstract class BankAccount {
    double balance;

    abstract void deposit(double amount);
    abstract void withdraw(double amount);
}

class SavingsAccount extends BankAccount {

  
    void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

   
    void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance");
        }
    }
}

public class BankTest {
    public static void main(String[] args) {
        BankAccount acc = new SavingsAccount();
        acc.deposit(5000);
        acc.withdraw(2000);
    }
}

