import java.util.Scanner;

interface CheckPalindrome {
    boolean check(int n);
}

class NumberUtil {
    public static boolean isPalindrome(int num) {
        int original = num;
        int reverse = 0;

        while (num > 0) {
            reverse = reverse * 10 + num % 10;
            num /= 10;
        }

        return original == reverse;
    }
}

public class PalindromeMethodReference {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int num = sc.nextInt();

        CheckPalindrome obj = NumberUtil::isPalindrome;

        if (obj.check(num))
            System.out.println("Palindrome");
        else
            System.out.println("Not Palindrome");

        sc.close();
    }
}