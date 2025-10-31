class Calculator {
    int square;
    int cube;
    double square_root;

    
    int calculateSquare(int num) {
        square = num * num;
        return square;
    }


    int calculateCube(int num) {
        cube = num * num * num;
        return cube;
    }


    double calculate(double num) {
        square_root = Math.sqrt(num);
        return square_root;
    }
}

class Calculator_Demo {
    public static void main(String args[]) {
        Calculator c = new Calculator();

        System.out.println("Square of 5: " + c.calculateSquare(5));
        System.out.println("Cube of 3: " + c.calculateCube(3));
        System.out.println("Square root of 49.0: " + c.calculate(49.0));
    }
}