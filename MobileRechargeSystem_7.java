import java.util.Scanner;

abstract class Recharge {

    abstract void recharge(double amount);
}

class User extends Recharge {

    private double balance = 100;

    void recharge(double amount) {

        balance += amount;

        System.out.println("Recharge Successful");
        System.out.println("Current Balance = " + balance);
    }

    void showBalance() {

        System.out.println("Balance = " + balance);
    }
}

public class MobileRechargeSystem_7 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        User u = new User();

        u.showBalance();

        System.out.print("Enter Recharge Amount: ");
        double amount = sc.nextDouble();

        u.recharge(amount);
    }
}