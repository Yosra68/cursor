public class Solution {
    public static void main(String[] args) {
        System.out.println("--- TODO 1 ---");
        for (int i = 1; i <= 10; i++) {
            System.out.println(i);
        }

        System.out.println("--- TODO 2 ---");
        for (int i = 1; i <= 20; i++) {
            if (i % 2 == 0) {
                System.out.println(i);
            }
        }

        String[] testScenarios = {
                "Login with valid credentials",
                "Login with invalid password",
                "Login with empty username",
                "Reset password flow"
        };

        System.out.println("--- TODO 3 ---");
        for (String scenario : testScenarios) {
            System.out.println("Running: " + scenario);
        }

        System.out.println("--- TODO 4 ---");
        int index = 1;
        for (String scenario : testScenarios) {
            System.out.println(index + ") " + scenario);
            index++;
        }

        System.out.println("--- TODO 5 ---");
        int sum = 0;
        int n = 1;
        while (n <= 100) {
            sum += n;
            n++;
        }
        System.out.println("Sum 1..100 = " + sum);
    }
}
