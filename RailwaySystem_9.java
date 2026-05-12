import java.util.Scanner;

abstract class Ticket {

    abstract void bookTicket(String name, int seats);
}

class Reservation extends Ticket {

    private int availableSeats = 50;

    void bookTicket(String name, int seats) {

        if(seats <= availableSeats) {

            availableSeats -= seats;

            System.out.println("Ticket Booked Successfully");
            System.out.println("Passenger Name = " + name);
            System.out.println("Seats Booked = " + seats);
            System.out.println("Remaining Seats = " + availableSeats);

        } else {

            System.out.println("Seats Not Available");
        }
    }
}

public class RailwaySystem_9 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Reservation r = new Reservation();

        System.out.print("Enter Passenger Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Seats: ");
        int seats = sc.nextInt();

        r.bookTicket(name, seats);
    }
}