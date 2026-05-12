import java.util.Scanner;

abstract class Product {

    abstract void buyProduct(int quantity);
}

class Mobile extends Product {

    private String name = "Samsung";
    private int stock = 20;
    private double price = 15000;

    void buyProduct(int quantity) {

        if(quantity <= stock) {

            stock -= quantity;

            System.out.println("Product Purchased");
            System.out.println("Total Bill = " + (quantity * price));
            System.out.println("Remaining Stock = " + stock);

        } else {

            System.out.println("Stock Not Available");
        }
    }

    void showProduct() {

        System.out.println("Product = " + name);
        System.out.println("Price = " + price);
        System.out.println("Stock = " + stock);
    }
}

public class EcommerceSystem_8 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Mobile m = new Mobile();

        m.showProduct();

        System.out.print("Enter Quantity: ");
        int qty = sc.nextInt();

        m.buyProduct(qty);
    }
}