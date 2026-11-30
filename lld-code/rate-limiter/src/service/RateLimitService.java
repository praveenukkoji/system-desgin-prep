package service;

import enums.RateLimitType;
import enums.Tier;
import factory.RateLimiterFactory;
import limiter.RateLimiter;
import model.RateLimitConfig;
import model.User;

import java.util.HashMap;
import java.util.Map;

public class RateLimitService {
    private final Map<Tier, RateLimiter> tierRateLimiterMap = new HashMap<>();

    public RateLimitService() {
        tierRateLimiterMap.put(
                Tier.FREE,
                RateLimiterFactory.createRateLimiterInstance(
                        RateLimitType.TOKEN_BUCKET,
                        new RateLimitConfig(10, 60)
                )
        );
        tierRateLimiterMap.put(
                Tier.PREMIUM,
                RateLimiterFactory.createRateLimiterInstance(
                        RateLimitType.FIXED_WINDOW,
                        new RateLimitConfig(100, 60)
                )
        );
    }
    public boolean allowRequest(User user) {
        RateLimiter ratelimiter = tierRateLimiterMap.get(user.getTier());

        if(ratelimiter == null)
            throw new IllegalArgumentException("Unsupported RateLimitType: " + user.getTier());

        return ratelimiter.allowRequest(user.getUserId());
    }
}
