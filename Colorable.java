public interface Colorable extends Colored {
    /** Sets a color in #RRGGBB format, or clears it when passed null. */
    void setColor(String color);
}
