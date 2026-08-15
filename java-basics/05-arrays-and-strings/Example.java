public class Example {
    public static void main(String[] args) {
        // تعریف آرایه با مقدار اولیه
        int[] scores = {85, 92, 78, 65, 100};
        System.out.println("Number of scores: " + scores.length);
        System.out.println("First score: " + scores[0]);
        System.out.println("Last score: " + scores[scores.length - 1]);

        // تغییر مقدار یک عضو آرایه
        scores[0] = 90;
        System.out.println("Updated first score: " + scores[0]);

        // پیمایش روی آرایه
        int total = 0;
        for (int score : scores) {
            total += score;
        }
        double average = total / (double) scores.length;
        System.out.println("Average score: " + average);

        // تعریف آرایه با اندازه‌ی مشخص
        String[] names = new String[3];
        names[0] = "Ali";
        names[1] = "Sara";
        names[2] = "Reza";
        for (String name : names) {
            System.out.println("Name: " + name);
        }

        // متدهای رایج String
        String text = "  Hello Cucumber  ";
        System.out.println("length: " + text.length());
        System.out.println("trim: [" + text.trim() + "]");
        System.out.println("upper: " + text.trim().toUpperCase());
        System.out.println("contains 'Cucu': " + text.contains("Cucu"));
        System.out.println("replace: " + text.trim().replace("Hello", "Hi"));

        String[] words = text.trim().split(" ");
        System.out.println("word count: " + words.length);
        for (String word : words) {
            System.out.println("word: " + word);
        }

        String featureName = "Login Feature";
        System.out.println("substring: " + featureName.substring(0, 5)); // "Login"

        // فرق "" (رشته‌ی خالی) با null
        String empty = "";
        String nullStr = null;
        System.out.println("empty.length(): " + empty.length());   // 0، کار می‌کند
        System.out.println("empty == null: " + (empty == null));   // false

        try {
            System.out.println(nullStr.length()); // خطا می‌دهد
        } catch (NullPointerException e) {
            System.out.println("Caught NullPointerException on nullStr.length()");
        }

        // بررسی امن با ترتیب درست (null اول، به‌خاطر short-circuit عملگر ||)
        System.out.println("Safe null-or-empty check: " + (nullStr == null || nullStr.isEmpty()));

        // ترفند امن برای equals: رشته‌ی ثابت را اول بنویس
        String status = null;
        System.out.println("\"active\".equals(status): " + "active".equals(status)); // false، بدون خطا

        // فرمت‌دهی رشته
        String message = String.format("User %s scored %d points", "Ali", 90);
        System.out.println(message);
    }
}
