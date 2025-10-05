class Laptop {
    String name;
    String model;
    double price;

    Laptop(String name) {
        this.name = name;
    }

    Laptop(String name, String model) {
        this.name = name;
        this.model = model;
    }

    Laptop(String name, String model, double price) {
        this.name = name;
        this.model = model;
        this.price = price;
    }

    void display() {
        System.out.println("Company Name: " + name);
        {
            System.out.println("Model: " + model);
        }
        {
            System.out.println("Price: " + price);
        }
        System.out.println("-----------------------------");
    }
}

class Laptop_Demo {
    public static void main(String args[]) {
        Laptop l1 = new Laptop("Dell");
        Laptop l2 = new Laptop("Dell", "XPS 13");
        Laptop l3 = new Laptop("Dell", "XPS 13", 70000);

        l1.display();
        l2.display();
        l3.display();
    }
}


