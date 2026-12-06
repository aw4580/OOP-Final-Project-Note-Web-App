/** Creates concrete note types from their stored type names. */
public class NoteFactory {
    private NoteFactory() {}

    public static Note create(String type) {
        if (type == null) {
            throw new IllegalArgumentException("Note type must not be null");
        }
        switch (type) {
            case "HoverableNote": return new HoverableNote();
            case "ColorableNote": return new ColorableNote();
            case "ExpirableNote": return new ExpirableNote();
            case "GoldenNote": return new GoldenNote();
            case "SpecialNote": return new SpecialNote();
            default: throw new IllegalArgumentException("Unknown note type: " + type);
        }
    }
}
