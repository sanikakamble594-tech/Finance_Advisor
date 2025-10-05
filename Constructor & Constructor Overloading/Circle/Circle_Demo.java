class Circle {
    double area;
    double circumference;
    double radius;

    Circle(double radius) {
        this.radius = radius;
        area = 3.14 * radius * radius;
        circumference = 2 * 3.14 * radius;
    }

    void display() {
        System.out.println("Radius: " + radius);
        System.out.println("Area: " + area);
        System.out.println("Circumference: " + circumference);
    }
}

class Circle_Demo {
    public static void main(String args[]) {
        Circle c = new Circle(7.0);
        c.display();
    }
}