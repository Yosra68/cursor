public class Exercise {
    public static void main(String[] args) {
        int httpStatusCode = 404;

        // TODO 1: با if/else if/else یک متغیر String به نام statusCategory بساز:
        // اگر httpStatusCode بین 200 تا 299 بود -> "Success"
        // اگر بین 400 تا 499 بود -> "Client Error"
        // اگر بین 500 تا 599 بود -> "Server Error"
        // در غیر این صورت -> "Unknown"
        // سپس آن را چاپ کن.

        String environment = "staging";

        // TODO 2: با switch (کلاسیک یا modern، هرکدام راحت‌تری) یک متغیر String به نام baseUrl بساز:
        // "production" -> "https://api.example.com"
        // "staging"    -> "https://staging-api.example.com"
        // "local"      -> "http://localhost:8080"
        // در غیر این صورت -> "unknown"
        // سپس آن را چاپ کن.

        int retryCount = 3;
        int maxRetries = 5;

        // TODO 3: با عملگر سه‌تایی، یک متغیر boolean به نام canRetry بساز
        // که true باشد اگر retryCount کمتر از maxRetries باشد.
    }
}
