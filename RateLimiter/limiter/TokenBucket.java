package LLD_Practice.RateLimiter.limiter;

import LLD_Practice.RateLimiter.model.RateLimiterConfig;

import java.util.HashMap;

import static java.lang.Math.min;

public class TokenBucket implements RateLimiter{

    private final HashMap<String,Integer> userTokenCount= new HashMap<>();
    private final HashMap<String ,Long> lastRefillTimes = new HashMap<>();
    private final RateLimiterConfig rateLimiterConfig;
//    Integer MaxTokenLimit=100;

    public TokenBucket(RateLimiterConfig rateLimiterConfig)
    {
        this.rateLimiterConfig=rateLimiterConfig;
    }

    @Override
    public boolean allowRequest(String userId)
    {
        refillToken(userId);
        if(userTokenCount.get(userId)<=0)  return false;
        userTokenCount.put(userId,userTokenCount.get(userId)-1);
        return true;
    }

    void refillToken(String userId)
    {
        long now= System.currentTimeMillis();

        if(!lastRefillTimes.containsKey(userId))
        {
            userTokenCount.put(userId,rateLimiterConfig.numberOfRequest());
            lastRefillTimes.put(userId,now);
            return;
        }
        long lastRefill = lastRefillTimes.get(userId);

        int newlyGeneratedTokens= (int) ((rateLimiterConfig.numberOfRequest()/rateLimiterConfig.timePeriodInSec())*(now-lastRefill)/1000);
        if(newlyGeneratedTokens==0) return;
        userTokenCount.put(userId,min(rateLimiterConfig.numberOfRequest(),userTokenCount.get(userId)+newlyGeneratedTokens));
        lastRefillTimes.put(userId,now);

    }
}
