public class SourceCodePrinter {
    public static void main(String[] args) {
        String s = "public class Main {%n    public static void main(String[] args) {%n        String s = %c%s%c;%n        System.out.printf(s, 34, s, 34);%n    }%n}";
        System.out.printf(s, 34, s, 34);
    }
}