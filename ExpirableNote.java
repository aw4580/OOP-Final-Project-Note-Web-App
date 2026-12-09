import java.time.Instant;
import java.time.format.DateTimeParseException;

public class ExpirableNote extends Note implements Expirable {
    @Override
    public String getExpireTime() {
        return getNoteData().getExpireTime();
    }

    @Override
    public void setExpireTime(String expireTime) {
        getNoteData().setExpireTime(expireTime);
    }

    @Override
    void applyFormOptions(String color, String hoverMessage, String expireTime) {
        String message = "Choose an expiration time in the future.";
        if (expireTime == null) {
            throw new IllegalArgumentException(message);
        }
        try {
            Instant expiration = Instant.parse(expireTime);
            if (!expiration.isAfter(Instant.now())) {
                throw new IllegalArgumentException(message);
            }
            setExpireTime(expiration.toString());
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException(message, e);
        }
    }
}
