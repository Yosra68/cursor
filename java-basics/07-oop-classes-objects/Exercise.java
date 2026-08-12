class Product {
    // TODO 1: سه فیلد private تعریف کن: name (String)، price (double)، quantity (int)

    // TODO 2: یک سازنده (constructor) بساز که سه پارامتر بگیرد (name, price, quantity)
    // و فیلدها را با استفاده از this مقداردهی کند.

    // TODO 3: متد getTotalValue() بساز که double برگرداند: price * quantity

    // TODO 4: متد applyDiscount(double percent) بساز که price را با درصد تخفیف کاهش دهد.
    // مثال: اگر percent = 10 باشد، یعنی price باید 10% کمتر شود.
    // فرمول: price = price - (price * percent / 100)

    // TODO 5: getter برای هر سه فیلد بساز: getName(), getPrice(), getQuantity()

    // TODO 6: متد toString() را override کن تا یک متن خوانا از محصول نمایش دهد.
    // مثال خروجی: "Product{name='Laptop', price=1200.0, quantity=2}"
}

public class Exercise {
    public static void main(String[] args) {
        // بعد از تکمیل کلاس Product بالا، این خطوط را از حالت کامنت خارج کن و اجرا کن:

        // Product laptop = new Product("Laptop", 1200.0, 2);
        // System.out.println(laptop);
        // System.out.println("Total value: " + laptop.getTotalValue());
        //
        // laptop.applyDiscount(10);
        // System.out.println("Price after 10% discount: " + laptop.getPrice());
    }
}
