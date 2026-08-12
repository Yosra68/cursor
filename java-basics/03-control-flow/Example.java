public class Example {
    public static void main(String[] args) {
        int score = 75;

        // if / else if / else
        if (score >= 90) {
            System.out.println("Grade: A");
        } else if (score >= 70) {
            System.out.println("Grade: B");
        } else {
            System.out.println("Grade: C");
        }

        // switch کلاسیک
        String day = "SATURDAY";
        switch (day) {
            case "SATURDAY":
            case "SUNDAY":
                System.out.println("Weekend");
                break;
            default:
                System.out.println("Weekday");
                break;
        }

        // switch expression (سینتکس مدرن)
        String dayType = switch (day) {
            case "SATURDAY", "SUNDAY" -> "Weekend";
            default -> "Weekday";
        };
        System.out.println("Day type: " + dayType);

        // عملگر سه‌تایی
        int age = 20;
        String category = (age >= 18) ? "Adult" : "Minor";
        System.out.println("Category: " + category);

        // یک مثال شبیه به منطق سناریوی تست
        boolean loginSuccessful = true;
        boolean hasPermission = false;

        if (loginSuccessful && hasPermission) {
            System.out.println("Access granted");
        } else if (loginSuccessful && !hasPermission) {
            System.out.println("Login OK but access denied (no permission)");
        } else {
            System.out.println("Login failed");
        }
    }
}
