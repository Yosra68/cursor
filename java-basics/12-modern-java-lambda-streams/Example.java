import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

interface Calculator {
    int calculate(int a, int b);
}

public class Example {
    public static void main(String[] args) {
        System.out.println("--- Lambda basics ---");

        // روش قدیمی: anonymous class
        Calculator oldWaySum = new Calculator() {
            @Override
            public int calculate(int a, int b) {
                return a + b;
            }
        };
        System.out.println("oldWaySum.calculate(3, 5) = " + oldWaySum.calculate(3, 5));

        // روش جدید: lambda
        Calculator sum = (a, b) -> a + b;
        Calculator multiply = (a, b) -> a * b;
        System.out.println("sum.calculate(3, 5) = " + sum.calculate(3, 5));
        System.out.println("multiply.calculate(3, 5) = " + multiply.calculate(3, 5));

        System.out.println("--- Stream basics ---");
        List<Integer> scores = List.of(85, 42, 90, 55, 78, 30);

        // روش قدیمی با for
        List<Integer> passingOldWay = new ArrayList<>();
        for (int score : scores) {
            if (score >= 60) {
                passingOldWay.add(score);
            }
        }
        System.out.println("Passing (old way): " + passingOldWay);

        // روش جدید با Stream
        List<Integer> passing = scores.stream()
                .filter(score -> score >= 60)
                .collect(Collectors.toList());
        System.out.println("Passing (stream): " + passing);

        long passingCount = scores.stream().filter(s -> s >= 60).count();
        System.out.println("Passing count: " + passingCount);

        List<Integer> doubled = scores.stream()
                .map(s -> s * 2)
                .collect(Collectors.toList());
        System.out.println("Doubled: " + doubled);

        boolean anyFailing = scores.stream().anyMatch(s -> s < 60);
        System.out.println("Any failing? " + anyFailing);

        boolean allNonNegative = scores.stream().allMatch(s -> s >= 0);
        System.out.println("All non-negative? " + allNonNegative);

        System.out.println("--- forEach ---");
        scores.forEach(score -> System.out.println("Score: " + score));
    }
}
