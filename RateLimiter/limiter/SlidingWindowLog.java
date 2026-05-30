package LLD_Practice.RateLimiter.limiter;

import LLD_Practice.RateLimiter.model.RateLimiterConfig;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Queue;

public class SlidingWindowLog implements RateLimiter{
    HashMap<String, Queue<Long>> userRequestInfo = new HashMap<>();
    RateLimiterConfig rateLimiterConfig;
    public SlidingWindowLog(RateLimiterConfig rateLimiterConfig)
    {
        this.rateLimiterConfig=rateLimiterConfig;
    }

    @Override
    public boolean allowRequest(String userId) {
        Queue<Long> requestInfoQueue= userRequestInfo.get(userId);
        if(requestInfoQueue==null || requestInfoQueue.isEmpty() || requestInfoQueue.size()<rateLimiterConfig.numberOfRequest())
        {
            requestInfoQueue=new ArrayDeque<>();
            requestInfoQueue.add(System.currentTimeMillis());
            userRequestInfo.put(userId,requestInfoQueue);
        }
        else
        {
            long earliestRequest=requestInfoQueue.peek();
            long now =System.currentTimeMillis();
            if((now-earliestRequest)<rateLimiterConfig.timePeriodInSec()*1000 ) return false;
            requestInfoQueue.poll();
            requestInfoQueue.add(now);
        }

        return true;
    }
}
