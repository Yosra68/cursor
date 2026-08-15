// در جاوا هر فایل .java فقط می‌تواند یک کلاس "public" داشته باشد که نامش برابر نام فایل است،
// اما می‌تواند کلاس‌های دیگری هم (بدون public) در همان فایل داشته باشد. برای سادگی، این‌جا
// کلاس BankAccount را در همین فایل تعریف می‌کنیم.
class BankAccount {
    // فیلدها: private تا کسی مستقیم از بیرون دستکاری‌شان نکند (Encapsulation)
    private String ownerName;
    private double balance;

    // سازنده (Constructor): هم‌نام با کلاس، بدون مقدار بازگشتی
    public BankAccount(String ownerName, double initialBalance) {
        this.ownerName = ownerName;
        this.balance = initialBalance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive");
        }
        this.balance += amount;
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdraw amount must be positive");
        }
        if (amount > this.balance) {
            throw new IllegalStateException("Insufficient funds");
        }
        this.balance -= amount;
    }

    // getter: تنها راه بیرون از کلاس برای خواندن balance
    public double getBalance() {
        return balance;
    }

    public String getOwnerName() {
        return ownerName;
    }

    // toString را override می‌کنیم تا System.out.println یک متن خوانا چاپ کند
    @Override
    public String toString() {
        return "BankAccount{owner='" + ownerName + "', balance=" + balance + "}";
    }
}

// کلاسی برای نشان دادن مقدار پیش‌فرض فیلدها وقتی مقداردهی نشوند
class DefaultValuesDemo {
    int defaultInt;
    double defaultDouble;
    boolean defaultBoolean;
    char defaultChar;
    String defaultString; // Object است، نه primitive -> پیش‌فرضش null
    int[] defaultArray;    // آرایه هم Object است -> پیش‌فرضش null

    void printDefaults() {
        System.out.println("defaultInt: " + defaultInt);
        System.out.println("defaultDouble: " + defaultDouble);
        System.out.println("defaultBoolean: " + defaultBoolean);
        System.out.println("defaultChar code: " + (int) defaultChar); // 0 (کاراکتر نامرئی)
        System.out.println("defaultString: " + defaultString);
        System.out.println("defaultArray: " + defaultArray);
    }
}

public class Example {
    public static void main(String[] args) {
        // نشان دادن مقدار پیش‌فرض فیلدهای مقداردهی‌نشده
        System.out.println("--- Default field values ---");
        new DefaultValuesDemo().printDefaults();

        // ساختن دو شیء مستقل از یک کلاس
        BankAccount aliAccount = new BankAccount("Ali", 1000.0);
        BankAccount saraAccount = new BankAccount("Sara", 2000.0);

        aliAccount.deposit(500.0);
        saraAccount.withdraw(300.0);

        System.out.println(aliAccount);
        System.out.println(saraAccount);

        System.out.println("Ali's balance: " + aliAccount.getBalance());
        System.out.println("Sara's balance: " + saraAccount.getBalance());

        // تلاش برای برداشت بیشتر از موجودی -> خطا می‌دهد (بیشتر در ماژول ۱۱)
        try {
            aliAccount.withdraw(999999.0);
        } catch (IllegalStateException e) {
            System.out.println("Caught expected error: " + e.getMessage());
        }
    }
}
