//	Count the number of even and odd elements in an array.


import java.util.Scanner;

class ArrayCount {
    int size;
    int even = 0;
    int odd = 0;
    int[] num;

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

    void Count() {
        for (int i = 0; i < size; i++) {
            if (num[i] % 2 == 0) {
                even++;
            } else {
                odd++;
            }
        }
    }

    void Display() {
        System.out.println("Even count: " + even);
        System.out.println("Odd count: " + odd);
    }
}

class ArrayCount_demo {
    public static void main(String args[]) {
        ArrayCount ac = new ArrayCount();
        ac.accept();
        ac.Count();
        ac.Display();
    }
}