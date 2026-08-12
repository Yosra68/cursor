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

        // فرمت‌دهی رشته
        String message = String.format("User %s scored %d points", "Ali", 90);
        System.out.println(message);
    }
}
