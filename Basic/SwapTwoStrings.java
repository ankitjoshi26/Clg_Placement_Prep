public class SwapTwoStrings {
    public static void main(String[] args) {

        String str1 = "Hello";
        String str2 = "World";

        String temp = str1;
        str1 = str2;
        str2 = temp;

        System.out.println("String 1: " + str1);
        System.out.println("String 2: " + str2);
    }
}