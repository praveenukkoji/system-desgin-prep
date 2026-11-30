package limiter.implemetation;

import enums.RateLimitType;
import limiter.RateLimiter;
import model.RateLimitConfig;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

public class TokenBucketRateLimiter extends RateLimiter {
    // userId, tokensCount
    private final Map<String, Integer> tokens = new ConcurrentHashMap<>();

    // userId, timeWhenLastFilled
    private final Map<String, Long> lastRefillTime = new ConcurrentHashMap<>();

    public TokenBucketRateLimiter(RateLimitConfig config) {
        super(RateLimitType.TOKEN_BUCKET, config);
    }

    @Override
    public boolean allowRequest(String userId) {
        AtomicBoolean allowed = new AtomicBoolean(false);

        long now = System.currentTimeMillis();

        tokens.compute(userId, (id, availableTokens) -> {
            int currentTokens = refillTokens(userId, now);

            if(currentTokens > 0) {
                allowed.set(true);
                return currentTokens - 1;
            }
            else {
                return currentTokens;
            }
        });

        return allowed.get();
    }

    // time-axis - 0 1 2 3 4 5 6 7 8 9 10 11 12 13 14
    // free user refill rate = 60 / 10 = 6
    private int refillTokens(String userId, long now) {
        double refillRate = (double) config.getWindowInSeconds() / config.getMaxRequests();

        // if value is missing then only put
        lastRefillTime.putIfAbsent(userId, now);

        long lastRefill = lastRefillTime.get(userId);

        long elapsedSeconds = (now - lastRefill) / 1000;

        int refillTokens = (int) (elapsedSeconds / refillRate);

        int currentTokens = tokens.getOrDefault(userId, config.getMaxRequests());
        currentTokens = Math.min(config.getMaxRequests(), currentTokens + refillTokens);

        // if new tokens added then update last refill time
        if(refillTokens > 0)
            lastRefillTime.put(userId, now);

        return currentTokens;
    }
}
