package com.airalo.api.utils;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.util.function.Supplier;

public class RetryHelper {

    private static final int MAX_RETRIES = 5;
    private static final int BASE_DELAY_MS = 3000; // 3 seconds base delay
    private static final Object lock = new Object();

    /**
     * Executes API request with automatic retry on rate limit
     */
    public static Response execute(Supplier<Response> request) {
        synchronized (lock) {
            Response response = null;

            for (int attempt = 1; attempt <= MAX_RETRIES; attempt++) {
                // Always wait before each request to avoid rate limiting
                if (attempt > 1) {
                    int delay = BASE_DELAY_MS * attempt;
                    System.out.println("Retry " + attempt + "/" + MAX_RETRIES + ": waiting " + delay + "ms...");
                    sleep(delay);
                }

                response = request.get();

                if (!isRateLimited(response)) {
                    return response;
                }

                System.out.println("Rate limited on attempt " + attempt);
            }

            return response; // Return last response even if rate limited
        }
    }

    /**
     * Executes API request with delay before the call
     */
    public static Response executeWithDelay(Supplier<Response> request, int delayMs) {
        synchronized (lock) {
            sleep(delayMs);
            return execute(request);
        }
    }

    private static boolean isRateLimited(Response response) {
        if (response.statusCode() == 429) {
            return true;
        }
        String body = response.body().asString();
        return body != null && body.contains("Too Many Attempts");
    }

    private static void sleep(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
