public class Example {
    public static void main(String[] args) {
        // انواع داده‌ی اولیه
        int age = 25;
        long population = 8_000_000_000L; // خط زیرین (underscore) فقط برای خوانایی است، تأثیری در مقدار ندارد
        double price = 19.99;
        boolean isJavaFun = true;
        char grade = 'A';

        // String (کلاس، نه primitive)
        String name = "Ali";

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Population: " + population);
        System.out.println("Price: " + price);
        System.out.println("Is Java fun? " + isJavaFun);
        System.out.println("Grade: " + grade);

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
    }
}
