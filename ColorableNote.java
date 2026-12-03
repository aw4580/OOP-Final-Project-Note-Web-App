import java.util.regex.Pattern;

public class ColorableNote extends Note implements Colorable {
    private static final Pattern HEX_COLOR = Pattern.compile("#[0-9A-Fa-f]{6}");
    private String color;

    @Override
    public String getColor() {
        return color;
    }

    @Override
    public void setColor(String color) {
        if (color != null && !HEX_COLOR.matcher(color).matches()) {
            throw new IllegalArgumentException("Color must use the #RRGGBB format");
        }
        this.color = color;
    }

    @Override
    public void show() {
    }
}
