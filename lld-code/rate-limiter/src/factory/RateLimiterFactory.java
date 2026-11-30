package factory;

import enums.RateLimitType;
import limiter.RateLimiter;
import limiter.implemetation.FixedWindowRateLimiter;
import limiter.implemetation.SlidingWindowLogRateLimiter;
import limiter.implemetation.TokenBucketRateLimiter;
import model.RateLimitConfig;

public class RateLimiterFactory {
    public static RateLimiter createRateLimiterInstance(RateLimitType type, RateLimitConfig config) {
        return switch(type) {
            case TOKEN_BUCKET -> new TokenBucketRateLimiter(config);
            case FIXED_WINDOW -> new FixedWindowRateLimiter(config);
            case SLIDING_WINDOW_LOG -> new SlidingWindowLogRateLimiter(config);
            default -> {
                System.out.println("Unsupported RateLimitType: " + type);
                throw new IllegalArgumentException("Unsupported RateLimitType: " + type);
            }
        };
    }
}
