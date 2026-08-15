public class Solution {
    public static void main(String[] args) {
        int[] responseTimesMs = {120, 340, 95, 480, 210};

        int maxResponseTime = responseTimesMs[0];
        for (int time : responseTimesMs) {
            if (time > maxResponseTime) {
                maxResponseTime = time;
            }
        }
        System.out.println("Max response time: " + maxResponseTime);

        int slowResponsesCount = 0;
        for (int time : responseTimesMs) {
            if (time > 200) {
                slowResponsesCount++;
            }
        }
        System.out.println("Slow responses count: " + slowResponsesCount);

        String rawInput = "   QA-Engineer@Company.com   ";
        String cleanedEmail = rawInput.trim().toLowerCase();
        System.out.println("Cleaned email: [" + cleanedEmail + "]");

        boolean isValidEmailFormat = cleanedEmail.contains("@");
        System.out.println("Is valid email format: " + isValidEmailFormat);

        String csvLine = "Ali,25,QA Engineer";
        String[] parts = csvLine.split(",");
        for (String part : parts) {
            System.out.println(part);
        }
    }
}
