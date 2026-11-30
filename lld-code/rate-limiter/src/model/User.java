package model;

import enums.Tier;

public class User {
    private final String userId;
    private final Tier tier;

    public User(String userId, Tier tier) {
        this.userId = userId;
        this.tier = tier;
    }

    public String getUserId() {
        return userId;
    }

    public Tier getTier() {
        return tier;
    }
}
