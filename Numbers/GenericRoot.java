package Numbers;

import java.util.Scanner;

public class GenericRoot {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        while (num >= 10) {

            int sum = 0;

            while (num != 0) {
                int digit = num % 10;
                sum += digit;
                num /= 10;
            }

            num = sum;
        }

        System.out.println("Generic Root = " + num);

        sc.close();
    }
}