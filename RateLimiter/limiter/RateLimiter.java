package LLD_Practice.RateLimiter.limiter;

public interface RateLimiter {
    public boolean allowRequest(String userId);
}
