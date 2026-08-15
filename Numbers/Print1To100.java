package Numbers;

public class Print1To100 {
    static void printNumbers(int n) {
        if (n > 100) {
            return;
        }

        System.out.println(n);
        printNumbers(n + 1);
    }

    public static void main(String[] args) {
        printNumbers(1);
    }
}