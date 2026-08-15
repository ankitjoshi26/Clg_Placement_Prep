package Numbers;

import java.util.Scanner;

public class SplitNumberIntoDigits {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int[] digits = new int[String.valueOf(num).length()];

        int i = digits.length - 1;

        while (num != 0) {
            digits[i] = num % 10;
            num = num / 10;
            i--;
        }

        System.out.println("Digits are:");

        for (int digit : digits) {
            System.out.print(digit + " ");
        }

        sc.close();
    }
}