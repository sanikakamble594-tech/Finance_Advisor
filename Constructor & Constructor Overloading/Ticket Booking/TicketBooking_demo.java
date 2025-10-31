class TicketBooking {
    int age;
    String ticket_type;
    double price;

    
    TicketBooking(int age, String ticket_type) {
        this.age = age;
        this.ticket_type = ticket_type.toLowerCase();
        calculate();
    }


    void calculate() {
        if (ticket_type.equals("normal")) {
            if (age <= 12) {
                price = 50;
            } else if (age <= 18) {
                price = 100;
            } else {
                price = 150;
            }
        } else if (ticket_type.equals("vip")) {
            if (age <= 12) {
                price = 100;
            } else if (age <= 18) {
                price = 150;
            } else {
                price = 200;
            }
        } else {
            System.out.println("Invalid ticket type.");
            price = 0;
        }
    }

    public double getPrice() {
        return price;
    }

    void display() {
        System.out.println("Age: " + age);
        System.out.println("Ticket Type: " + ticket_type);
        System.out.println("Price: ₹" + price);
    }
}

class TicketBooking_demo {
    public static void main(String[] args) {
        TicketBooking b1 = new TicketBooking(25, "VIP");
        b1.display();

        TicketBooking b2 = new TicketBooking(10, "normal");
        b2.display();
    }
}

