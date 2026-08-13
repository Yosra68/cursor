public class Example {
    public static void main(String[] args) {
        // for کلاسیک
        System.out.println("--- for ---");
        for (int i = 0; i < 5; i++) {
            System.out.println("i = " + i);
        }

        // while
        System.out.println("--- while ---");
        int attempts = 0;
        while (attempts < 3) {
            System.out.println("Attempt #" + attempts);
            attempts++;
        }

        // do-while
        System.out.println("--- do-while ---");
        int count = 0;
        do {
            System.out.println("count = " + count);
            count++;
        } while (count < 3);

        // for-each روی آرایه
        System.out.println("--- for-each ---");
        String[] browsers = {"Chrome", "Firefox", "Safari"};
        for (String browser : browsers) {
            System.out.println("Testing on: " + browser);
        }

        // break و continue
        System.out.println("--- break & continue ---");
        for (int i = 0; i < 10; i++) {
            if (i == 3) {
                continue; // از عدد 3 رد می‌شود، اما حلقه ادامه دارد
            }
            if (i == 6) {
                break; // کاملاً از حلقه خارج می‌شود
            }
            System.out.println(i);
        }

        // break با label: خروج از حلقه‌ی بیرونی، نه فقط داخلی
        System.out.println("--- labeled break ---");
        outer:
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (j == 1) {
                    System.out.println("breaking outer loop at i=" + i + ", j=" + j);
                    break outer;
                }
                System.out.println("i=" + i + ", j=" + j);
            }
        }
    }
}
