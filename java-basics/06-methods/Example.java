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

    // return داخل if: چند شرط پشت‌سرهم، بدون نیاز به else
    public static String getGrade(int score) {
        if (score >= 90) {
            return "A"; // اگر این اجرا شود، بقیه‌ی متد اصلاً اجرا نمی‌شود
        }
        if (score >= 70) {
            return "B";
        }
        return "C";
    }

    // Guard clause: خروج زودهنگام برای ورودی نامعتبر
    public static double calculateDiscount(double price, boolean isMember) {
        if (price <= 0) {
            return 0; // guard clause
        }
        if (isMember) {
            return price * 0.9;
        }
        return price;
    }

    // return بدون مقدار در یک متد void
    public static void processOrder(int quantity) {
        if (quantity <= 0) {
            System.out.println("Invalid quantity");
            return; // فقط از متد خارج می‌شود
        }
        System.out.println("Processing " + quantity + " items");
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

        // return داخل if
        System.out.println("getGrade(95) = " + getGrade(95));
        System.out.println("getGrade(75) = " + getGrade(75));
        System.out.println("getGrade(50) = " + getGrade(50));

        System.out.println("calculateDiscount(100, true) = " + calculateDiscount(100, true));
        System.out.println("calculateDiscount(100, false) = " + calculateDiscount(100, false));
        System.out.println("calculateDiscount(-5, true) = " + calculateDiscount(-5, true));

        processOrder(5);
        processOrder(-1);
    }
}
