public class Solution {
    public static void main(String[] args) {
        int testsPassed = 8;
        int testsTotal = 10;

        double passPercentage = (testsPassed * 100.0) / testsTotal;
        System.out.println("Pass percentage: " + passPercentage);

        boolean isFullyPassed = testsPassed == testsTotal;
        System.out.println("Is fully passed: " + isFullyPassed);

        boolean needsAttention = passPercentage < 90;
        System.out.println("Needs attention: " + needsAttention);

        boolean hasEnoughTests = testsTotal > 5 && testsPassed > 0;
        System.out.println("Has enough tests: " + hasEnoughTests);

        System.out.println("testsTotal % 3 = " + (testsTotal % 3));
    }
}
