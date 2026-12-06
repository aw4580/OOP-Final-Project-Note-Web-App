import java.time.Instant;
import java.time.format.DateTimeParseException;

public class ExpirableNote extends Note implements Expirable {
    static final String BROWSER_SCRIPT = """
            function createNoteExpiration() {
              const timers = new Set();

              function schedule(element, expiration) {
                if (!Number.isFinite(expiration)) return;

                const remaining = expiration - Date.now();
                if (remaining <= 0) {
                  element.remove();
                  return;
                }

                // Browsers cap a timeout at a signed 32-bit integer.
                const timer = setTimeout(() => {
                  timers.delete(timer);
                  schedule(element, expiration);
                }, Math.min(remaining, 2_147_483_647));
                timers.add(timer);
              }

              function clear() {
                timers.forEach((timer) => clearTimeout(timer));
                timers.clear();
              }

              return { schedule, clear };
            }
            """;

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
