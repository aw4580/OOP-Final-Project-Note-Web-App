public class HoverableNote extends Note implements Hoverable {
    @Override
    void applyFormOptions(String color, String hoverMessage, String expireTime) {
        // Standard notes also use this class.
        if (!"standard".equals(getNoteData().getType())) {
            setHoverMessage(getNoteData(), hoverMessage);
        }
    }

    static void setHoverMessage(NoteData data, String message) {
        if (message == null || message.isBlank()) {
            throw new IllegalArgumentException("Enter a hover message.");
        }
        data.setHoverMessage(message);
    }
}
