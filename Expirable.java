import java.time.Instant;

public interface Expirable {
    /** Returns an ISO-8601 instant, or null if there is no expiration. */
    String getExpireTime();

    /** Sets an ISO-8601 instant, or null to clear the expiration. */
    void setExpireTime(String expireTime);

    default Boolean isExpired() {
        String expireTime = getExpireTime();
        return expireTime != null && !Instant.parse(expireTime).isAfter(Instant.now());
    }
}
