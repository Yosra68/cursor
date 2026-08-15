class InsufficientFundsException extends RuntimeException {
    public InsufficientFundsException(String message) {
        super(message);
    }
}

class SimpleAccount {
    private double balance;

    public SimpleAccount(double balance) {
        this.balance = balance;
    }

    public void withdraw(double amount) {
        if (amount > balance) {
            throw new InsufficientFundsException(
                    "Cannot withdraw " + amount + ", balance is only " + balance);
        }
        balance -= amount;
    }

    public double getBalance() {
        return balance;
    }
}

public class Example {
    public static void main(String[] args) {
        System.out.println("--- try/catch/finally ---");
        try {
            int result = 10 / 0; // ArithmeticException
            System.out.println("This line never runs: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Error caught: " + e.getMessage());
        } finally {
            System.out.println("finally always runs");
        }

        System.out.println("--- ArrayIndexOutOfBoundsException ---");
        int[] numbers = {1, 2, 3};
        try {
            System.out.println(numbers[10]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error caught: " + e.getMessage());
        }

        System.out.println("--- Custom exception ---");
        SimpleAccount account = new SimpleAccount(100.0);
        try {
            account.withdraw(500.0);
        } catch (InsufficientFundsException e) {
            System.out.println("Error caught: " + e.getMessage());
        }
        System.out.println("Balance after failed withdrawal: " + account.getBalance());

        System.out.println("--- Multiple catch blocks ---");
        String[] input = {"10", "oops", "20"};
        for (String value : input) {
            try {
                int parsed = Integer.parseInt(value); // ممکن است NumberFormatException بدهد
                System.out.println("Parsed: " + parsed);
            } catch (NumberFormatException e) {
                System.out.println("Could not parse '" + value + "' as a number");
            }
        }
    }
}
