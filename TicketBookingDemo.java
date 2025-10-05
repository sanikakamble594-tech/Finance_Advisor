/*Problem:
Create a TicketBooking class:
•	Each booking should have a unique booking ID (auto-generated using a static variable).
•	Booking IDs should start from 1001 but skip any number divisible by 5.
•	Write a program to create 10 bookings and print their IDs.
Key points tested:
•	Static counter logic.
•	Conditional incrementing.
•	Real-world mapping (ID generation).
*/

class TicketBooking {
    static int nextID = 1001; 
    int bookingID;          

    TicketBooking() {
        
        while (nextID % 5 == 0) {
            nextID++;
        }
        bookingID = nextID;
        nextID++;         
    }

    void display() {
        System.out.println("Booking ID: " + bookingID);
    }
}

class TicketBookingDemo {
    public static void main(String[] args) {
        TicketBooking[] bookings = new TicketBooking[10];

        for (int i = 0; i < bookings.length; i++) {
            bookings[i] = new TicketBooking();
        }

        System.out.println("Generated Booking IDs:");
        for (TicketBooking booking : bookings) {
            booking.display();
        }
    }
}