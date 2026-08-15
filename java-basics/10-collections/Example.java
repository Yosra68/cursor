import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Example {
    public static void main(String[] args) {
        System.out.println("--- List ---");
        List<String> browsers = new ArrayList<>();
        browsers.add("Chrome");
        browsers.add("Firefox");
        browsers.add("Chrome"); // تکرار مجاز است

        System.out.println("size: " + browsers.size());
        System.out.println("first: " + browsers.get(0));
        browsers.remove("Firefox"); // فقط اولین نمونه‌ی "Firefox" را حذف می‌کند
        System.out.println("contains Chrome: " + browsers.contains("Chrome"));

        for (String browser : browsers) {
            System.out.println("browser: " + browser);
        }

        System.out.println("--- Map ---");
        Map<String, Integer> scoresByUser = new HashMap<>();
        scoresByUser.put("Ali", 90);
        scoresByUser.put("Sara", 85);

        System.out.println("Ali's score: " + scoresByUser.get("Ali"));
        System.out.println("Has Reza? " + scoresByUser.containsKey("Reza"));
        System.out.println("Reza's score (default 0): " + scoresByUser.getOrDefault("Reza", 0));

        for (Map.Entry<String, Integer> entry : scoresByUser.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        System.out.println("--- Set ---");
        Set<String> uniqueTags = new HashSet<>();
        uniqueTags.add("smoke");
        uniqueTags.add("regression");
        uniqueTags.add("smoke"); // تکراری - نادیده گرفته می‌شود

        System.out.println("Number of unique tags: " + uniqueTags.size());
        for (String tag : uniqueTags) {
            System.out.println("tag: " + tag);
        }
    }
}
