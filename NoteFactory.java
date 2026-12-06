/** Creates concrete note types from their stored type names. */
public class NoteFactory {
    private NoteFactory() {}

    public static Note create(String type) {
        if (type == null) {
            throw new IllegalArgumentException("Note type must not be null");
        }
        switch (type) {
            case "standard":
            case "hoverable":
            case "HoverableNote": return new HoverableNote();
            case "colorable":
            case "ColorableNote": return new ColorableNote();
            case "expirable":
            case "ExpirableNote": return new ExpirableNote();
            case "golden":
            case "GoldenNote": return new GoldenNote();
            case "special":
            case "SpecialNote": return new SpecialNote();
            default: throw new IllegalArgumentException("Unknown note type: " + type);
        }
    }
}
