public class Example {
    public static void main(String[] args) {
        // عملگرهای ریاضی
        System.out.println("5 + 3 = " + (5 + 3));
        System.out.println("5 - 3 = " + (5 - 3));
        System.out.println("5 * 3 = " + (5 * 3));
        System.out.println("5 / 3 = " + (5 / 3));   // تقسیم صحیح، نتیجه: 1
        System.out.println("5 % 3 = " + (5 % 3));   // باقی‌مانده، نتیجه: 2

        // تقسیم صحیح در برابر تقسیم اعشاری
        System.out.println("5 / 2 (int) = " + (5 / 2));       // 2
        System.out.println("5.0 / 2 (double) = " + (5.0 / 2)); // 2.5

        // اولویت عملگرها: ضرب/تقسیم قبل از جمع/تفریق
        System.out.println("2 + 3 * 4 = " + (2 + 3 * 4));             // 14، نه 20
        System.out.println("(2 + 3) * 4 = " + ((2 + 3) * 4));         // 20، چون پرانتز اولویت را عوض کرد
        System.out.println("10 - 4 / 2 = " + (10 - 4 / 2));           // 8
        System.out.println("10 % 3 + 1 = " + (10 % 3 + 1));           // 2
        System.out.println("2 + 3 * 4 - 6 / 2 = " + (2 + 3 * 4 - 6 / 2)); // 11

        // اولویت بین دسته‌های مختلف عملگر (ریاضی، مقایسه‌ای، منطقی)
        System.out.println("5 + 3 > 2 * 3 = " + (5 + 3 > 2 * 3));                     // true
        System.out.println("true || false && false = " + (true || false && false));   // true

        // عملگرهای مقایسه‌ای
        int a = 10;
        int b = 20;
        System.out.println("a == b: " + (a == b));
        System.out.println("a != b: " + (a != b));
        System.out.println("a < b: " + (a < b));

        // مقایسه‌ی درست دو رشته
        String s1 = "cucumber";
        String s2 = "cucumber";
        System.out.println("s1.equals(s2): " + s1.equals(s2)); // روش درست مقایسه

        // عملگرهای منطقی
        boolean isAdult = true;
        boolean hasTicket = false;
        System.out.println("isAdult && hasTicket: " + (isAdult && hasTicket));
        System.out.println("isAdult || hasTicket: " + (isAdult || hasTicket));
        System.out.println("!hasTicket: " + (!hasTicket));

        // عملگرهای انتساب
        int count = 0;
        count += 5; // count = count + 5
        count++;    // count = count + 1
        System.out.println("count: " + count); // 6
    }
}
