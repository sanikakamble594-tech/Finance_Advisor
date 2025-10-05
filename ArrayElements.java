import java.util.Scanner;

class DisplayArray {
    int[] numbers;
    int size;

    void accept() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of the array: ");
        size = sc.nextInt();

        numbers = new int[size]; 

        System.out.println("Enter the elements:");
        for (int i = 0; i < size; i++) {
            numbers[i] = sc.nextInt();
        }

        sc.close();
    }

    void display() {
        System.out.println("Numbers entered:");
        for (int i = 0; i < size; i++) {
            System.out.println(numbers[i]);
        }
    }
}

public class ArrayElements {
    public static void main(String[] args) {
        DisplayArray da = new DisplayArray();
        da.accept();
        da.display();
    }
}