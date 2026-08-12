public class Solution {

    public static int square(int x) {
        return x * x;
    }

    public static boolean isEven(int x) {
        return x % 2 == 0;
    }

    public static int maxOf(int a, int b) {
        if (a > b) {
            return a;
        }
        return b;
    }

    public static void printSeparator() {
        System.out.println("--------------------");
    }

    // overload: نسخه‌ی سه‌پارامتری از maxOf
    public static int maxOf(int a, int b, int c) {
        return maxOf(maxOf(a, b), c);
    }

    public static void main(String[] args) {
        System.out.println("square(5) = " + square(5));
        System.out.println("isEven(4) = " + isEven(4));
        System.out.println("maxOf(3, 9) = " + maxOf(3, 9));
        printSeparator();
        System.out.println("maxOf(3, 9, 5) = " + maxOf(3, 9, 5));
    }
}
