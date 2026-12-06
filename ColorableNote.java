import java.util.regex.Pattern;

public class ColorableNote extends Note implements Colorable {
    static final String BROWSER_SCRIPT = """
            function applyColor(element, color) {
              if (typeof color !== "string" || !/^#[0-9a-f]{6}$/i.test(color)) return;

              element.style.backgroundColor = color;
              const [red, green, blue] = color.slice(1).match(/../g).map((hex) => {
                const channel = parseInt(hex, 16) / 255;
                return channel <= 0.04045 ? channel / 12.92 : ((channel + 0.055) / 1.055) ** 2.4;
              });
              const luminance = 0.2126 * red + 0.7152 * green + 0.0722 * blue;
              element.style.color = luminance < 0.179 ? "#fff" : "#000";
            }
            """;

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
