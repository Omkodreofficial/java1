import java.util.Scanner;

class Vehicle {

    void calculateRent(int days) {

    }
}

class Bike extends Vehicle {

    void calculateRent(int days) {
        System.out.println("Bike Rent = " + (days * 200));
    }
}

class Car extends Vehicle {

    void calculateRent(int days) {
        System.out.println("Car Rent = " + (days * 1000));
    }
}

class Bus extends Vehicle {

    void calculateRent(int days) {
        System.out.println("Bus Rent = " + (days * 3000));
    }
}

public class RentalSystem_3 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1.Bike 2.Car 3.Bus");
        int choice = sc.nextInt();

        System.out.print("Enter Days: ");
        int days = sc.nextInt();

        Vehicle v = null;

        switch(choice) {

            case 1:
                v = new Bike();
                break;

            case 2:
                v = new Car();
                break;

            case 3:
                v = new Bus();
                break;
        }

        v.calculateRent(days);
    }
}