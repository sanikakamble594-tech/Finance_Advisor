class MathOperations1 {
    static int counter = 10;

    static int add(int a, int b) {
        counter++;
        return a + b;
    }

    int multiply(int a, int b) {
        return a * b;
    }
}

public class MathOperations2 {
    public static void main(String[] args) {
        MathOperations1 mo1 = new MathOperations1();
        MathOperations1 mo2 = new MathOperations1();

        MathOperations1.add(12, 25);
        MathOperations1.add(15, 30);

        System.out.println("Counter after add(): " + MathOperations1.counter);

        int product1 = mo1.multiply(12, 25);
        int product2 = mo2.multiply(15, 30);

        System.out.println("Product1: " + product1);
        System.out.println("Product2: " + product2);

        System.out.println("Final Counter: " + MathOperations1.counter);
    }
}