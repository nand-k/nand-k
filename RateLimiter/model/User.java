package LLD_Practice.RateLimiter.model;


import LLD_Practice.RateLimiter.model.enums.MembershipType;

public class User {
    private String userId;
    private MembershipType membershipType;

    public User(String userId, MembershipType membershipType)
    {
        this.userId=userId;
        this.membershipType=membershipType;
    }

    public String getUserId() {
        return userId;
    }

    public MembershipType getMembershipType() {
        return membershipType;
    }

    public void setMembershipType(MembershipType membershipType) {
        this.membershipType = membershipType;
    }
}
