import java.util.Scanner;

class MaxMinArray {
    int size;
    int[] num;
    int min;
    int max;

    void accept() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of an array:");
        size = sc.nextInt();

        num = new int[size];

        System.out.println("Enter the elements:");
        for (int i = 0; i < size; i++) {
            num[i] = sc.nextInt();
        }

        sc.close();
    }

    void FindMinMax() {
        if (size == 0) {
            System.out.println("Array is empty.");
            return;
        }

        min = num[0];
        max = num[0];

        for (int i = 1; i < size; i++) {
            if (num[i] < min) {
                min = num[i];
            }
            if (num[i] > max) {
                max = num[i];
            }
        }

        System.out.println("Minimum element: " + min);
        System.out.println("Maximum element: " + max);
    }
}

public class MaxMinArrayDemo {
    public static void main(String[] args) {
        MaxMinArray mma = new MaxMinArray();
        mma.accept();
        mma.FindMinMax();
    }
}