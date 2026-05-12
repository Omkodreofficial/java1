import java.util.Scanner;

class Payment {

    void pay(double amount) {

    }
}

class UPI extends Payment {

    void pay(double amount) {
        System.out.println("Paid " + amount + " using UPI");
    }
}

class CreditCard extends Payment {

    void pay(double amount) {
        System.out.println("Paid " + amount + " using Credit Card");
    }
}

class NetBanking extends Payment {

    void pay(double amount) {
        System.out.println("Paid " + amount + " using Net Banking");
    }
}

public class PaymentSystem_4 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1.UPI 2.Card 3.NetBanking");
        int choice = sc.nextInt();

        System.out.print("Enter Amount: ");
        double amount = sc.nextDouble();

        Payment p = null;

        switch(choice) {

            case 1:
                p = new UPI();
                break;

            case 2:
                p = new CreditCard();
                break;

            case 3:
                p = new NetBanking();
                break;
        }

        p.pay(amount);
    }
}