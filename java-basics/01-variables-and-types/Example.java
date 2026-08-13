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
    }
}
