package model;

public class ValueWithExpiry {
    private final String value;
    private final Long expiryTime;

    public ValueWithExpiry(String value, Long expiryTime) {
        this.value = value;
        this.expiryTime = expiryTime;
    }

    public String getValue() {
        return value;
    }

    public boolean isExpired() {
        return expiryTime != null && System.currentTimeMillis() > expiryTime;
    }
}
