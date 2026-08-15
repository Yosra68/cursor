interface Notifiable {
    void send(String message);

    String getChannelName();
}

class EmailNotifier implements Notifiable {
    @Override
    public void send(String message) {
        // TODO 1: پیامی چاپ کن، مثل: "[Email] Sending: <message>"
    }

    @Override
    public String getChannelName() {
        // TODO 2: رشته‌ی "Email" را برگردان
        return null;
    }
}

class SmsNotifier implements Notifiable {
    @Override
    public void send(String message) {
        // TODO 3: پیامی چاپ کن، مثل: "[SMS] Sending: <message>"
    }

    @Override
    public String getChannelName() {
        // TODO 4: رشته‌ی "SMS" را برگردان
        return null;
    }
}

abstract class TestReport {
    protected String testSuiteName;

    public TestReport(String testSuiteName) {
        this.testSuiteName = testSuiteName;
    }

    public abstract int getFailedCount();

    public void printSummary() {
        // TODO 5: با استفاده از this.testSuiteName و this.getFailedCount() پیامی چاپ کن، مثل:
        // "Login Suite: 2 failed tests"
    }
}

class SimpleTestReport extends TestReport {
    private int failedCount;

    public SimpleTestReport(String testSuiteName, int failedCount) {
        super(testSuiteName);
        this.failedCount = failedCount;
    }

    @Override
    public int getFailedCount() {
        // TODO 6: مقدار فیلد failedCount را برگردان
        return 0;
    }
}

public class Exercise {

    // TODO 7: متدی به نام notifyViaChannel بساز که یک پارامتر از نوع Notifiable و یک String message
    // بگیرد و متد send(message) آن را صدا بزند. (این نشان می‌دهد متد با هر implementation کار می‌کند)

    public static void main(String[] args) {
        // TODO 8: یک EmailNotifier و یک SmsNotifier بساز، و با متد notifyViaChannel که در TODO 7 نوشتی،
        // به هرکدام پیام "Build failed" را بفرست.

        // TODO 9: یک SimpleTestReport بساز با نام دلخواه (مثلاً "Login Suite") و تعداد شکست 2،
        // سپس printSummary() آن را صدا بزن.
    }
}
