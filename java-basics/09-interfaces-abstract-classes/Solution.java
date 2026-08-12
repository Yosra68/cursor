interface NotifiableSolution {
    void send(String message);

    String getChannelName();
}

class EmailNotifierSolution implements NotifiableSolution {
    @Override
    public void send(String message) {
        System.out.println("[Email] Sending: " + message);
    }

    @Override
    public String getChannelName() {
        return "Email";
    }
}

class SmsNotifierSolution implements NotifiableSolution {
    @Override
    public void send(String message) {
        System.out.println("[SMS] Sending: " + message);
    }

    @Override
    public String getChannelName() {
        return "SMS";
    }
}

abstract class TestReportSolution {
    protected String testSuiteName;

    public TestReportSolution(String testSuiteName) {
        this.testSuiteName = testSuiteName;
    }

    public abstract int getFailedCount();

    public void printSummary() {
        System.out.println(this.testSuiteName + ": " + this.getFailedCount() + " failed tests");
    }
}

class SimpleTestReportSolution extends TestReportSolution {
    private int failedCount;

    public SimpleTestReportSolution(String testSuiteName, int failedCount) {
        super(testSuiteName);
        this.failedCount = failedCount;
    }

    @Override
    public int getFailedCount() {
        return failedCount;
    }
}

public class Solution {

    public static void notifyViaChannel(NotifiableSolution notifier, String message) {
        notifier.send(message);
    }

    public static void main(String[] args) {
        NotifiableSolution email = new EmailNotifierSolution();
        NotifiableSolution sms = new SmsNotifierSolution();

        notifyViaChannel(email, "Build failed");
        notifyViaChannel(sms, "Build failed");

        SimpleTestReportSolution report = new SimpleTestReportSolution("Login Suite", 2);
        report.printSummary();
    }
}
