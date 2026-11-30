package limiter.implemetation;

import enums.RateLimitType;
import limiter.RateLimiter;
import model.RateLimitConfig;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

public class FixedWindowRateLimiter extends RateLimiter {
    // userId, requestCount
    private final Map<String, Integer> requestCount = new ConcurrentHashMap<>();

    // userId, lastRequestMade
    private final Map<String, Long> windowStart = new HashMap<>();

    public FixedWindowRateLimiter(RateLimitConfig config) {
        super(RateLimitType.TOKEN_BUCKET, config);
    }

    @Override
    public boolean allowRequest(String userId) {
        AtomicBoolean allowed = new AtomicBoolean(false);

        // converting to seconds then getting window index by dividing it with windowSize which in seconds
        long currentRequestWindow = (System.currentTimeMillis() / 1000) / config.getWindowInSeconds();

        requestCount.compute(userId, (id, count) -> {
           long lastRequestWindow = windowStart.getOrDefault(id, currentRequestWindow);

           if(lastRequestWindow != currentRequestWindow) {
               // window expired -> reset counter and window
               windowStart.put(id, currentRequestWindow);
               allowed.set(true);
               return 1;
           }

           if(count == null)
               count = 0;

           if(count < config.getMaxRequests()) {
               allowed.set(true);

               // increment counter
               return count + 1;
           }

           // remain same
           return count;
        });

        return allowed.get();
    }
}
