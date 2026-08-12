import java.util.List;
import java.util.stream.Collectors;

interface StringChecker {
    boolean check(String value);
}

public class Exercise {
    public static void main(String[] args) {
        List<String> testNames = List.of(
                "test_login_success",
                "test_login_failure",
                "test_checkout",
                "test_search_empty_result",
                "smoke_test_home_page"
        );

        // TODO 1: با lambda، یک StringChecker به نام startsWithTest بساز که true برگرداند
        // اگر value با "test_" شروع شود. راهنما: از متد value.startsWith("test_") استفاده کن.
        // سپس آن را روی چند آیتم از testNames صدا بزن و نتیجه را چاپ کن.

        // TODO 2: با استفاده از testNames.stream().filter(...)، فقط نام‌هایی که با "test_" شروع می‌شوند
        // را در یک List<String> به نام unitTestNames بریز و چاپش کن.

        // TODO 3: با استفاده از .stream().map(...)، تمام حروف underscore ("_") را در هر نام
        // با فاصله (" ") جایگزین کن (String.replace) و نتیجه را در یک List<String> به نام
        // readableNames بریز و چاپش کن.
        // مثال: "test_login_success" -> "test login success"

        // TODO 4: با .stream().count()، تعداد کل آیتم‌های testNames را چاپ کن.

        // TODO 5: با .stream().anyMatch(...)، بررسی کن آیا حداقل یک نام شامل "checkout" است.
    }
}
