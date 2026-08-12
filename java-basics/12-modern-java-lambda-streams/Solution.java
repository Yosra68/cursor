import java.util.List;
import java.util.stream.Collectors;

interface StringCheckerSolution {
    boolean check(String value);
}

public class Solution {
    public static void main(String[] args) {
        List<String> testNames = List.of(
                "test_login_success",
                "test_login_failure",
                "test_checkout",
                "test_search_empty_result",
                "smoke_test_home_page"
        );

        StringCheckerSolution startsWithTest = value -> value.startsWith("test_");
        System.out.println("test_login_success starts with test_: " + startsWithTest.check("test_login_success"));
        System.out.println("smoke_test_home_page starts with test_: " + startsWithTest.check("smoke_test_home_page"));

        List<String> unitTestNames = testNames.stream()
                .filter(name -> name.startsWith("test_"))
                .collect(Collectors.toList());
        System.out.println("Unit test names: " + unitTestNames);

        List<String> readableNames = testNames.stream()
                .map(name -> name.replace("_", " "))
                .collect(Collectors.toList());
        System.out.println("Readable names: " + readableNames);

        long totalCount = testNames.stream().count();
        System.out.println("Total count: " + totalCount);

        boolean hasCheckoutTest = testNames.stream().anyMatch(name -> name.contains("checkout"));
        System.out.println("Has checkout test: " + hasCheckoutTest);
    }
}
