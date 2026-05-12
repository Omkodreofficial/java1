class Booking extends Thread {

    static int availableTickets = 5;

    int requestedTickets;

    Booking(int tickets) {

        requestedTickets = tickets;
    }

    public synchronized void run() {

        String user =
                Thread.currentThread().getName();

        if(requestedTickets <= availableTickets) {

            System.out.println(
                    user + " booked "
                    + requestedTickets + " tickets");

            availableTickets -= requestedTickets;

            System.out.println(
                    "Remaining Tickets = "
                    + availableTickets);

        } else {

            System.out.println(
                    user + " booking failed");
        }
    }
}

public class TicketBookingSystem_12 {

    public static void main(String[] args) {

        Booking user1 = new Booking(2);
        Booking user2 = new Booking(3);
        Booking user3 = new Booking(2);

        user1.setName("User1");
        user2.setName("User2");
        user3.setName("User3");

        user1.start();
        user2.start();
        user3.start();
    }
}