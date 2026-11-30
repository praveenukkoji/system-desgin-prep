package limiter;

import enums.RateLimitType;
import model.RateLimitConfig;

public abstract class RateLimiter {
    protected final RateLimitConfig config;
    protected final RateLimitType type;

    public RateLimiter(RateLimitType type, RateLimitConfig config) {
        this.config = config;
        this.type = type;
    }

    public abstract boolean allowRequest(String userId);
}
