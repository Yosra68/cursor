public class Example {

    // متدی با مقدار بازگشتی
    public static int add(int a, int b) {
        return a + b;
    }

    // overload: همان نام "add"، اما با پارامترهای double
    public static double add(double a, double b) {
        return a + b;
    }

    // overload: همان نام "add"، اما با ۳ پارامتر
    public static int add(int a, int b, int c) {
        return a + b + c;
    }

    // متد بدون مقدار بازگشتی (void)
    public static void printWelcomeMessage(String userName) {
        System.out.println("Welcome, " + userName + "!");
    }

    // متدی که از متد دیگر استفاده می‌کند
    public static double calculateAverage(int[] numbers) {
        int total = 0;
        for (int n : numbers) {
            total += n;
        }
        return total / (double) numbers.length;
    }

    // متدی که یک boolean برمی‌گرداند - خیلی شبیه به یک Assertion در تست
    public static boolean isPassingScore(int score, int passingThreshold) {
        return score >= passingThreshold;
    }

    public static void main(String[] args) {
        int sum = add(3, 5);
        System.out.println("add(3, 5) = " + sum);

        double sumDouble = add(3.5, 5.2);
        System.out.println("add(3.5, 5.2) = " + sumDouble);

        int sumThree = add(1, 2, 3);
        System.out.println("add(1, 2, 3) = " + sumThree);

        printWelcomeMessage("Ali");

        int[] scores = {80, 90, 70, 100};
        double average = calculateAverage(scores);
        System.out.println("Average: " + average);

        boolean passed = isPassingScore(85, 70);
        System.out.println("Passed: " + passed);
    }
}
