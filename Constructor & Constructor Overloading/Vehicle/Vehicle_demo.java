class Vehicle {

    void showDetails(String name) {
        System.out.println("Vehicle Name: " + name);
    }

    void showDetails(String name, int speed) {
        System.out.println("Vehicle Name: " + name);
        System.out.println("Speed: " + speed + " km/h");
    }

    void showDetails(String name, int speed, double price) {
        System.out.println("Vehicle Name: " + name);
        System.out.println("Speed: " + speed + " km/h");
        System.out.println("Price: ₹" + price);
    }
}

    class Vehicle_demo{

    public static void main(String[] args) {
        Vehicle v = new Vehicle();
        v.showDetails("Honda Activa");
        v.showDetails("Suzuki Gixxer", 120);
        v.showDetails("KTM Duke", 140, 180000.00);
    }
}