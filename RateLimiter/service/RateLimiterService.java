package LLD_Practice.RateLimiter.service;

import LLD_Practice.RateLimiter.model.enums.MembershipType;
import LLD_Practice.RateLimiter.limiter.RateLimiter;
import LLD_Practice.RateLimiter.model.User;

import java.util.HashMap;

public class RateLimiterService {
    HashMap<MembershipType, RateLimiter> rateLimiters=new HashMap<>();
    public boolean allowRequest(User user)
    {
        RateLimiter rateLimiter=this.rateLimiters.get(user.getMembershipType());
        return rateLimiter.allowRequest(user.getUserId());
    }

    public void addRateLimiter(MembershipType membershipType, RateLimiter rateLimiter) {
        this.rateLimiters.put(membershipType,rateLimiter);
    }
}
