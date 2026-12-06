public class SpecialNote extends ColorableNote implements Hoverable {
    @Override
    void applyFormOptions(String color, String hoverMessage, String expireTime) {
        super.applyFormOptions(color, hoverMessage, expireTime);
        HoverableNote.setHoverMessage(getNoteData(), hoverMessage);
    }
}
