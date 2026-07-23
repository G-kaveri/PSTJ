import java.util.Scanner;

interface LastDigitSum {
    int sum(int a, int b);
}

class MathUtil {
    public static int lastDigitSum(int a, int b) {
        return (a % 10) + (b % 10);
    }
}

public class LastDigitMethodReference {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        LastDigitSum obj = MathUtil::lastDigitSum;

        System.out.println("Sum of last digits = " + obj.sum(a, b));

        sc.close();
    }
}