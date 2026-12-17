
import java.util.*;

class RateLimiter {

    private final int requestLimit;
    private final long timeWindow;

    private final Map<String, Deque<Long>> userRequests =
            new HashMap<>();

    public RateLimiter(int requestLimit, long timeWindow) {
        if (requestLimit <= 0 || timeWindow <= 0) {
            throw new IllegalArgumentException(
                    "Limit and time window must be positive."
            );
        }

        this.requestLimit = requestLimit;
        this.timeWindow = timeWindow;
    }

    public synchronized boolean allowRequest(
            String user, long timestamp) {

        if (user == null || user.trim().isEmpty()
                || timestamp < 0) {
            throw new IllegalArgumentException(
                    "Invalid user or timestamp."
            );
        }

        Deque<Long> requests = userRequests.computeIfAbsent(
                user, key -> new ArrayDeque<>()
        );

        // Remove requests outside the current time window
        while (!requests.isEmpty()
                && requests.peekFirst() <= timestamp - timeWindow) {
            requests.pollFirst();
        }

        // Reject request if limit is reached
        if (requests.size() >= requestLimit) {
            return false;
        }

        requests.addLast(timestamp);
        return true;
    }
}

public class Main {

    public static void main(String[] args) {

        RateLimiter limiter = new RateLimiter(3, 10);

        System.out.println("===== API RATE LIMITER =====");

        checkRequest(limiter, "Alice", 1);
        checkRequest(limiter, "Alice", 2);
        checkRequest(limiter, "Alice", 3);
        checkRequest(limiter, "Alice", 4);

        checkRequest(limiter, "Bob", 4);

        checkRequest(limiter, "Alice", 11);
    }

    static void checkRequest(
            RateLimiter limiter, String user, long time) {

        boolean allowed = limiter.allowRequest(user, time);

        System.out.println(
                user + " at " + time + " seconds: "
                + (allowed ? "ALLOWED" : "REJECTED")
        );
    }
}
