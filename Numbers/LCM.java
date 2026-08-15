package Numbers;

import java.util.Scanner;

public class LCM {

    static int findLCM(int a, int b, int multiple) {

        if (multiple % a == 0 && multiple % b == 0) {
            return multiple;
        }

        return findLCM(a, b, multiple + 1);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        int start;

        if (a > b) {
            start = a;
        } else {
            start = b;
        }

        int lcm = findLCM(a, b, start);

        System.out.println("LCM = " + lcm);

        sc.close();
    }
}