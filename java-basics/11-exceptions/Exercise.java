// TODO 1: یک کلاس exception به نام InvalidCredentialsException بساز که از RuntimeException ارث‌بری کند
// و یک سازنده با پارامتر String message داشته باشد که آن را به super() پاس بدهد.
// (به عنوان کلاس، پایین همین فایل، خارج از کلاس Exercise تعریفش کن — مثل الگوی Example.java)

class LoginValidator {
    private String correctPassword;

    public LoginValidator(String correctPassword) {
        this.correctPassword = correctPassword;
    }

    public void validate(String enteredPassword) {
        // TODO 2: اگر enteredPassword برابر correctPassword نبود (با .equals())،
        // یک InvalidCredentialsException با پیام "Invalid password" پرتاب کن (throw).
    }
}

public class Exercise {
    public static void main(String[] args) {
        LoginValidator validator = new LoginValidator("secret123");

        // TODO 3: با try/catch، validator.validate("wrongPassword") را صدا بزن
        // و در صورت خطا، پیام آن را چاپ کن (مثل: "Login failed: Invalid password").

        String[] ages = {"25", "thirty", "40"};

        // TODO 4: با یک حلقه‌ی for-each روی ages، هر مقدار را با Integer.parseInt(...) به int تبدیل کن.
        // اگر تبدیل موفق بود، چاپ کن: "Valid age: <عدد>"
        // اگر خطا داد (NumberFormatException)، چاپ کن: "Invalid age input: <مقدار>"
        // راهنما: خود حلقه بیرون try باشد؛ try/catch را داخل بدنه‌ی حلقه بگذار تا حلقه ادامه پیدا کند.
    }
}
