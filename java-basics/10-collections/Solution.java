import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Solution {
    public static void main(String[] args) {
        List<String> testSuites = new ArrayList<>();
        testSuites.add("Login");
        testSuites.add("Checkout");
        testSuites.add("Search");

        boolean hasCheckout = testSuites.contains("Checkout");
        System.out.println("Has Checkout suite: " + hasCheckout);

        Map<String, Boolean> testResults = new HashMap<>();
        testResults.put("Login", true);
        testResults.put("Checkout", false);
        testResults.put("Search", true);

        for (Map.Entry<String, Boolean> entry : testResults.entrySet()) {
            String status = entry.getValue() ? "PASSED" : "FAILED";
            System.out.println(entry.getKey() + ": " + status);
        }

        int passedCount = 0;
        for (Boolean result : testResults.values()) {
            if (result) {
                passedCount++;
            }
        }
        System.out.println("Passed count: " + passedCount);

        Set<String> uniqueBrowsersTested = new HashSet<>();
        uniqueBrowsersTested.add("Chrome");
        uniqueBrowsersTested.add("Firefox");
        uniqueBrowsersTested.add("Chrome");
        uniqueBrowsersTested.add("Safari");
        System.out.println("Unique browsers tested: " + uniqueBrowsersTested.size());
    }
}
