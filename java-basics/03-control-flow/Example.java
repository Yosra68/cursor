public class Example {

    // همان مثالی که در README بررسی شد، به شکل یک متد تا با چند مقدار مختلف تست‌اش کنیم
    static void checkDayFa(String day) {
        System.out.println("--- day = " + day + " ---");
        switch (day) {
            case "SATURDAY":
            case "SUNDAY":
                System.out.println("تعطیل است");
                break;
            default:
                System.out.println("روز کاری است");
                break;
        }
    }

    public static void main(String[] args) {
        // تست همان مثال با چند مقدار مختلف
        checkDayFa("MONDAY");   // چاپ می‌شود: روز کاری است (چون به هیچ case نمی‌خورد)
        checkDayFa("SATURDAY"); // چاپ می‌شود: تعطیل است
        checkDayFa("SUNDAY");   // چاپ می‌شود: تعطیل است (چون case SATURDAY و SUNDAY پشت‌سرهم‌اند)

        // نشان دادن خطر فراموش کردن break: بدون break، اجرا به case/default بعدی هم "سقوط" می‌کند
        System.out.println("--- بدون break (خطرناک!) ---");
        String dangerousDay = "SATURDAY";
        switch (dangerousDay) {
            case "SATURDAY":
                System.out.println("Case SATURDAY matched");
                // عمداً بدون break گذاشته شده تا سقوط (fall-through) را ببینیم
            case "SUNDAY":
                System.out.println("تعطیل است");
                // عمداً بدون break
            default:
                System.out.println("روز کاری است"); // این خط اشتباهاً چاپ می‌شود، چون break نبود!
        }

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

        // switch expression (سینتکس مدرن) - همان مثال با متن فارسی، مطابق README
        String dayType = switch (day) {
            case "SATURDAY", "SUNDAY" -> "تعطیل";
            default -> "کاری";
        };
        System.out.println("Day type: " + dayType); // چاپ می‌شود: تعطیل (چون day = "SATURDAY")

        // نسخه‌ی با بلوک و yield، برای وقتی هر شاخه بیشتر از یک خط کد نیاز دارد
        String dayTypeWithBlock = switch (day) {
            case "SATURDAY", "SUNDAY" -> {
                System.out.println("Checking weekend for: " + day);
                yield "تعطیل"; // مقدار نهایی همین شاخه
            }
            default -> {
                System.out.println("Checking weekday for: " + day);
                yield "کاری";
            }
        };
        System.out.println("Day type (with block): " + dayTypeWithBlock);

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
