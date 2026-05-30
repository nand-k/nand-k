package LLD_Practice.RateLimiter.factory;

import LLD_Practice.RateLimiter.model.RateLimiterConfig;
import LLD_Practice.RateLimiter.model.enums.RateLimiterAlgo;
import LLD_Practice.RateLimiter.limiter.FixedWindow;
import LLD_Practice.RateLimiter.limiter.RateLimiter;
import LLD_Practice.RateLimiter.limiter.SlidingWindowLog;
import LLD_Practice.RateLimiter.limiter.TokenBucket;


public class RateLimiterFactory {
    public static RateLimiter createRateLimiter(RateLimiterAlgo rateLimiterAlgo, RateLimiterConfig rateLimiterConfig)
    {
        return switch (rateLimiterAlgo)
        {
            case TOKEN_BUCKET -> new TokenBucket(rateLimiterConfig);
            case FIXED_WINDOW -> new FixedWindow(rateLimiterConfig);
            case SLIDING_WINDOW_LOG -> new SlidingWindowLog(rateLimiterConfig);
            default -> throw new IllegalArgumentException("Unknown algorithm: " + rateLimiterAlgo);
        };
    }
}
