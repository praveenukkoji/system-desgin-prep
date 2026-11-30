package limiter.implemetation;

import enums.RateLimitType;
import limiter.RateLimiter;
import model.RateLimitConfig;

import java.util.ArrayDeque;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

public class SlidingWindowLogRateLimiter extends RateLimiter {
    private final Map<String, Queue<Long>> requestLog = new ConcurrentHashMap<>();

    public SlidingWindowLogRateLimiter(RateLimitConfig config) {
        super(RateLimitType.SLIDING_WINDOW_LOG, config);
    }

    @Override
    public boolean allowRequest(String userId) {
        AtomicBoolean allowed = new AtomicBoolean(false);

        long now = System.currentTimeMillis() / 1000;

        requestLog.compute(userId, (id, log) -> {
            if(log == null)
                log = new ArrayDeque<>();

            // removing expired once from queue
            while(!log.isEmpty() && (now - log.peek()) >= config.getWindowInSeconds()) {
                log.poll();
            }

            if(log.size() < config.getMaxRequests()) {
                log.add(now);
                allowed.set(true);
            }

            return log;
        });

        return allowed.get();
    }
}
