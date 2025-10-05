//2.	Find the sum and average of array elements.

import java.util.Scanner;

class DisplayArraySum {
    int[] numbers;
    int size;
    int sum;
    int avg;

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

      void add(){
        for (int i = 0; i < size; i++) {
            sum = sum +numbers[i];

            System.out.println("Addition:"+sum);
        }
    }
    

    void Average(){
        for (int i = 0; i < size; i++) {
            avg = sum / 5;

            System.out.println("Average:"+avg);
        }
    }
    

    void display() {
        System.out.println("Numbers entered:");
        for (int i = 0; i < size; i++) {
            System.out.println(numbers[i]);
        }
    }
}

public class ArrayElementsSum {
    public static void main(String[] args) {
        DisplayArraySum da = new DisplayArraySum();
        da.accept();
        da.add();
        da.Average();

        da.display();
    }
}