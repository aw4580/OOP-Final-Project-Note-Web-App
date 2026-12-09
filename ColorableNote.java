import java.util.regex.Pattern;

public class ColorableNote extends Note implements Colorable {
    private static final Pattern HEX_COLOR = Pattern.compile("#[0-9A-Fa-f]{6}");

    @Override
    public String getColor() {
        return getNoteData().getColor();
    }

    @Override
    public void setColor(String color) {
        if (color != null && !HEX_COLOR.matcher(color).matches()) {
            throw new IllegalArgumentException("Color must use the #RRGGBB format");
        }
        getNoteData().setColor(color);
    }

    @Override
    void applyFormOptions(String color, String hoverMessage, String expireTime) {
        if (color == null || color.isBlank()) {
            throw new IllegalArgumentException("Choose a note color.");
        }
        setColor(color);
    }
}
