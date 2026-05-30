package LLD_Practice.RateLimiter;


import LLD_Practice.RateLimiter.model.RateLimiterConfig;
import LLD_Practice.RateLimiter.model.User;
import LLD_Practice.RateLimiter.model.enums.MembershipType;
import LLD_Practice.RateLimiter.model.enums.RateLimiterAlgo;
import LLD_Practice.RateLimiter.service.RateLimiterService;

import static LLD_Practice.RateLimiter.factory.RateLimiterFactory.createRateLimiter;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        RateLimiterService rateLimiterService = new RateLimiterService();
        rateLimiterService.addRateLimiter(MembershipType.FREE,
                createRateLimiter(RateLimiterAlgo.FIXED_WINDOW,
                        new RateLimiterConfig(10,60)));
        rateLimiterService.addRateLimiter(MembershipType.PREMIUM,
                createRateLimiter(RateLimiterAlgo.TOKEN_BUCKET,
                        new RateLimiterConfig(100,60)));

        User freeUser = new User("user1", MembershipType.FREE); // 10 req in 60 sec
        User premiumUser = new User("user2", MembershipType.PREMIUM); // 100 req in 60 sec

        System.out.println("=== Free User Requests ===");
        for (int i = 1; i <= 15; i++) {
            boolean allowed = rateLimiterService.allowRequest(freeUser);
            System.out.println("Request " + i + " for Free User: " + (allowed ? "ALLOWED" : "BLOCKED"));
            Thread.sleep(100); // simulate delay between requests
        }

        System.out.println("\n=== Premium User Requests ===");
        for (int i = 1; i <= 120; i++) {
            boolean allowed = rateLimiterService.allowRequest(premiumUser);
            System.out.println("Request " + i + " for Premium User: " + (allowed ? "ALLOWED" : "BLOCKED"));
            Thread.sleep(10);
        }
    }
}
