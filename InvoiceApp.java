import java.util.List;

public class InvoiceApp {

    public static void main(String[] args) {
        Client client = new Client("Alice", "alice@example.com", "ServerX", 5);
        Service service1 = new Service("Web Design", 1500.0, 2);
        Service service2 = new Service("SEO Optimization", 800.0, 1);
        List<Service> services = List.of(service1, service2);

        Invoice invoice = new Invoice(client, services);

        System.out.println("Client: " + invoice.getClient().getName());
        System.out.println("Subtotal: " + invoice.getSubtotal());
        System.out.println("Total (with tax): " + invoice.getTotal());
    }

    static class Client {
        private String name;
        private String email;
        private String serverName;
        private int rating;

        public Client() {}

        public Client(String name, String email, String serverName, int rating) {
            this.name = name;
            this.email = email;
            this.serverName = serverName;
            this.rating = rating;
        }

        public String getName() { return name; }
        public String getEmail() { return email; }
        public String getServerName() { return serverName; }
        public int getRating() { return rating; }

        public void setName(String name) { this.name = name; }
        public void setEmail(String email) { this.email = email; }
        public void setServerName(String serverName) { this.serverName = serverName; }
        public void setRating(int rating) { this.rating = rating; }
    }

    static class Service {
        private String description;
        private double rate;
        private int quantity;

        public Service() {}

        public Service(String description, double rate, int quantity) {
            this.description = description;
            this.rate = rate;
            this.quantity = quantity;
        }

        public double getTotal() { return rate * quantity; }

        public String getDescription() { return description; }
        public double getRate() { return rate; }
        public int getQuantity() { return quantity; }

        public void setDescription(String description) { this.description = description; }
        public void setRate(double rate) { this.rate = rate; }
        public void setQuantity(int quantity) { this.quantity = quantity; }
    }

    static class Invoice {
        private Client client;
        private List<Service> services;
        private double subtotal;
        private double total;
        private double taxRate = 0.18;

        public Invoice(Client client, List<Service> services) {
            this.client = client;
            this.services = services;
            this.subtotal = calculateSubtotal();
            this.total = calculateTotal();
        }

        private double calculateSubtotal() {
            return services.stream().mapToDouble(Service::getTotal).sum();
        }

        private double calculateTotal() {
            return subtotal + (subtotal * taxRate);
        }

        public Client getClient() { return client; }
        public List<Service> getServices() { return services; }
        public double getSubtotal() { return subtotal; }
        public double getTotal() { return total; }
    }

    static class InvoiceRequest {
        private String name;
        private String email;
        private String serverName;
        private int rating;
        private List<Service> services;

        public String getName() { return name; }
        public String getEmail() { return email; }
        public String getServerName() { return serverName; }
        public int getRating() { return rating; }
        public List<Service> getServices() { return services; }

        public void setName(String name) { this.name = name; }
        public void setEmail(String email) { this.email = email; }
        public void setServerName(String serverName) { this.serverName = serverName; }
        public void setRating(int rating) { this.rating = rating; }
        public void setServices(List<Service> services) { this.services = services; }
    }
}