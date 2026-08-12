public class Solution {
    public static void main(String[] args) {
        int httpStatusCode = 404;

        String statusCategory;
        if (httpStatusCode >= 200 && httpStatusCode <= 299) {
            statusCategory = "Success";
        } else if (httpStatusCode >= 400 && httpStatusCode <= 499) {
            statusCategory = "Client Error";
        } else if (httpStatusCode >= 500 && httpStatusCode <= 599) {
            statusCategory = "Server Error";
        } else {
            statusCategory = "Unknown";
        }
        System.out.println("Status category: " + statusCategory);

        String environment = "staging";
        String baseUrl = switch (environment) {
            case "production" -> "https://api.example.com";
            case "staging" -> "https://staging-api.example.com";
            case "local" -> "http://localhost:8080";
            default -> "unknown";
        };
        System.out.println("Base URL: " + baseUrl);

        int retryCount = 3;
        int maxRetries = 5;
        boolean canRetry = (retryCount < maxRetries) ? true : false;
        System.out.println("Can retry: " + canRetry);
    }
}
