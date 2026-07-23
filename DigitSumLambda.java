import java.util.Scanner;

interface DigitSum {
    int calculate(int num);
}

public class DigitSumLambda {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int num = sc.nextInt();

        System.out.print("Enter choice (1-Even, 2-Odd): ");
        int choice = sc.nextInt();

        DigitSum evenSum = (n) -> {
            int sum = 0;
            while (n > 0) {
                int d = n % 10;
                if (d % 2 == 0)
                    sum += d;
                n /= 10;
            }
            return sum;
        };

        DigitSum oddSum = (n) -> {
            int sum = 0;
            while (n > 0) {
                int d = n % 10;
                if (d % 2 != 0)
                    sum += d;
                n /= 10;
            }
            return sum;
        };

        if (choice == 1)
            System.out.println("Even Digit Sum = " + evenSum.calculate(num));
        else
            System.out.println("Odd Digit Sum = " + oddSum.calculate(num));

        sc.close();
    }
}