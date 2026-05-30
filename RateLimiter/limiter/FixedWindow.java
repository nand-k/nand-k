package LLD_Practice.RateLimiter.limiter;

import LLD_Practice.RateLimiter.model.RateLimiterConfig;

import java.util.HashMap;
import java.util.Queue;

public class FixedWindow implements RateLimiter{
    HashMap<String, Long> usersFirstRequestInfo = new HashMap<>();
    HashMap<String ,Integer> usersRequestCount = new HashMap<>();
    RateLimiterConfig rateLimiterConfig;
    public FixedWindow(RateLimiterConfig rateLimiterConfig)
    {
        this.rateLimiterConfig=rateLimiterConfig;
    }
    @Override
    public boolean allowRequest(String userId) {

        if(!usersFirstRequestInfo.containsKey(userId))
        {
            usersFirstRequestInfo.put(userId,System.currentTimeMillis());
            usersRequestCount.put(userId,1);
        }
        else
        {
            long firstRequestInfo= usersFirstRequestInfo.get(userId);
            long now=System.currentTimeMillis();
            if(now-firstRequestInfo>=rateLimiterConfig.timePeriodInSec()*1000)
            {
                usersFirstRequestInfo.put(userId,now);
                usersRequestCount.put(userId,1);
            }
            else if(usersRequestCount.get(userId)<rateLimiterConfig.numberOfRequest()){
                usersRequestCount.put(userId,usersRequestCount.get(userId)+1);
            }
            else return false;
        }
        return true;

    }
}
