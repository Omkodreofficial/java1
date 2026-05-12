import java.util.Scanner;

abstract class ATM {

    abstract void deposit(double amount);
    abstract void withdraw(double amount);
}

class Account extends ATM {

    private double balance = 10000;

    void deposit(double amount) {

        balance += amount;

        System.out.println("Updated Balance = " + balance);
    }

    void withdraw(double amount) {

        if(amount <= balance) {

            balance -= amount;

            System.out.println("Updated Balance = " + balance);

        } else {

            System.out.println("Insufficient Balance");
        }
    }
}

public class ATMSystem_6 {

    public static void main(String[] args) {

        Account a = new Account();

        a.deposit(5000);

        a.withdraw(3000);
    }
}