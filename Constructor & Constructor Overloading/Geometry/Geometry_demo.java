class Geometry {

    
    void area(int side) {
        int result = side * side;
        System.out.println("Area of square: " + result);
    }


    void area(int length, int breadth) {
        int result = length * breadth;
        System.out.println("Area of rectangle: " + result);
    }

    
    void area(double radius) {
        double result = Math.PI * radius * radius;
        System.out.println("Area of circle: " + result);
    }
}
class Geometry_demo {
    public static void main(String[] args) {
        Geometry g = new Geometry();
        g.area(5);           
        g.area(4, 6);        
        g.area(3.5);        
    }
}