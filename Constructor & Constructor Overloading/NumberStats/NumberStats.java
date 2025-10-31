import java.util.Scanner;

public class NumberStats {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int even = 0, odd = 0, pos = 0, neg = 0, zero = 0, total = 0;

        System.out.println("Enter 5 numbers:");

        for (int i = 1; i <= 5; i++) {
            int num = sc.nextInt();
            total += num;

            if (num % 2 == 0) even++;
            else odd++;

            if (num > 0) pos++;
            else if (num < 0) neg++;
            else zero++;
        }

        double avg = total / 5.0;

        System.out.println("Even: " + even);
        System.out.println("Odd: " + odd);
        System.out.println("Positive: " + pos);
        System.out.println("Negative: " + neg);
        System.out.println("Zero: " + zero);
        System.out.println("Total: " + total);
        System.out.println("Average: " + avg);

        sc.close();
    }
}