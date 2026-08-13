public class Example {
    public static void main(String[] args) {
        // انواع داده‌ی اولیه
        int age = 25;
        long population = 8_000_000_000L; // خط زیرین (underscore) فقط برای خوانایی است، تأثیری در مقدار ندارد
        float weightInKg = 72.5f;         // باید حرف f داشته باشد، وگرنه کامپایلر خطا می‌دهد
        double price = 19.99;
        boolean isJavaFun = true;
        char grade = 'A';

        // کم‌کاربردتر، اما خوب است بدانی وجود دارند
        short year = 2026;
        byte smallNumber = 100;

        // String (کلاس، نه primitive)
        String name = "Ali";

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Population: " + population);
        System.out.println("Weight (float): " + weightInKg);
        System.out.println("Price (double): " + price);
        System.out.println("Is Java fun? " + isJavaFun);
        System.out.println("Grade: " + grade);
        System.out.println("Year (short): " + year);
        System.out.println("Small number (byte): " + smallNumber);

        // متغیر ثابت
        final double TAX_RATE = 0.09;
        System.out.println("Tax rate: " + TAX_RATE);

        // تبدیل نوع (casting)
        double preciseValue = 19.99;
        int roundedDown = (int) preciseValue; // بخش اعشاری قطع می‌شود
        System.out.println("preciseValue as int (truncated): " + roundedDown);

        int wholeNumber = 5;
        double widened = wholeNumber; // تبدیل خودکار از int به double
        System.out.println("wholeNumber as double: " + widened);

        // بازه‌ی مقادیر int و long
        System.out.println("Integer.MAX_VALUE: " + Integer.MAX_VALUE);
        System.out.println("Integer.MIN_VALUE: " + Integer.MIN_VALUE);
        System.out.println("Long.MAX_VALUE: " + Long.MAX_VALUE);
        System.out.println("Long.MIN_VALUE: " + Long.MIN_VALUE);

        // Overflow: وقتی از بیشترین مقدار int رد شویم
        int max = Integer.MAX_VALUE;
        System.out.println("max + 1 (overflow!): " + (max + 1)); // به کمترین مقدار برمی‌گردد

        // دقت float در مقابل double
        float lessPreciseValue = 1.23456789f;
        double morePreciseValue = 1.23456789012345678;
        System.out.println("float precision: " + lessPreciseValue);
        System.out.println("double precision: " + morePreciseValue);

        // حتی double هم صددرصد دقیق نیست
        System.out.println("0.1 + 0.2 = " + (0.1 + 0.2)); // 0.30000000000000004، نه 0.3 دقیق

        // گرد کردن همیشه یک‌طرفه نیست: گاهی رو به بالا، گاهی رو به پایین
        System.out.println("1.005 * 100 = " + (1.005 * 100)); // 100.49999999999999 <- رو به پایین
        System.out.println("Exact value stored for 0.1: " + new java.math.BigDecimal(0.1));
        System.out.println("Exact value stored for 1.005: " + new java.math.BigDecimal(1.005));

        // مثال واقعی از جایی که long لازم است: زمان به میلی‌ثانیه از سال 1970 از بازه‌ی int رد می‌شود
        long currentTimeMillis = System.currentTimeMillis();
        System.out.println("Current time in millis (long): " + currentTimeMillis);
        System.out.println("Is it bigger than Integer.MAX_VALUE? " + (currentTimeMillis > Integer.MAX_VALUE));
    }
}
