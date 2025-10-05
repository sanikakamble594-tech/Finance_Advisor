import java.util.*;

public class InvoiceApp {

    // --- Client Class ---
    static class Client {
        private String name;
        private String email;

        public Client(String name, String email) {
            this.name = name;
            this.email = email;
        }

        public String getName() { return name; }
        public String getEmail() { return email; }
    }

    // --- Service Class ---
    static class Service {
        private String description;
        private double rate;
        private int quantity;

        public Service(String description, double rate, int quantity) {
            this.description = description;
            this.rate = rate;
            this.quantity = quantity;
        }

        public double getTotal() {
            return rate * quantity;
        }

        public String getDescription() { return description; }
        public double getRate() { return rate; }
        public int getQuantity() { return quantity; }
    }

    // --- Invoice Class ---
    static class Invoice {
        private Client client;
        private List<Service> services;
        private double taxRate = 0.18;

        public Invoice(Client client, List<Service> services) {
            this.client = client;
            this.services = services;
        }

        public double calculateSubtotal() {
            double subtotal = 0;
            for (Service s : services) {
                subtotal += s.getTotal();
            }
            return subtotal;
        }

        public double calculateTotal() {
            double subtotal = calculateSubtotal();
            return subtotal + (subtotal * taxRate);
        }

        public void printInvoice() {
            System.out.println("\n----- INVOICE -----");
            System.out.println("Client: " + client.getName());
            System.out.println("Email: " + client.getEmail());
            System.out.println("\nServices:");
            for (Service s : services) {
                System.out.printf("- %s: ₹%.2f x %d = ₹%.2f\n",
                    s.getDescription(), s.getRate(), s.getQuantity(), s.getTotal());
            }
            System.out.printf("\nSubtotal: ₹%.2f\n", calculateSubtotal());
            System.out.printf("Tax (18%% GST): ₹%.2f\n", calculateSubtotal() * taxRate);
            System.out.printf("Total: ₹%.2f\n", calculateTotal());
            System.out.println("-------------------");
        }
    }

    // --- Main Method ---
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Get client info
        System.out.print("Enter client name: ");
        String name = scanner.nextLine();
        System.out.print("Enter client email: ");
        String email = scanner.nextLine();
        Client client = new Client(name, email);

        // Add services
        List<Service> services = new ArrayList<>();
        System.out.print("How many services did you provide? ");
        int count = scanner.nextInt();
        scanner.nextLine(); // consume newline

        for (int i = 0; i < count; i++) {
            System.out.println("\nService #" + (i + 1));
            System.out.print("Description: ");
            String desc = scanner.nextLine();
            System.out.print("Rate (₹): ");
            double rate = scanner.nextDouble();
            System.out.print("Quantity: ");
            int qty = scanner.nextInt();
            scanner.nextLine(); // consume newline

            services.add(new Service(desc, rate, qty));
        }

        // Generate and print invoice
        Invoice invoice = new Invoice(client, services);
        invoice.printInvoice();
    }
}