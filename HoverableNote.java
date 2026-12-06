public class HoverableNote extends Note implements Hoverable {
    static final String BROWSER_SCRIPT = """
            function addHoverMessage(element, hoverMessage) {
              if (!hoverMessage) return;

              const message = document.createElement("p");
              message.className = "note-hover-message";
              message.textContent = hoverMessage;
              element.tabIndex = 0;
              element.lastElementChild.before(message);
            }
            """;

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
