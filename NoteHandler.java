import com.google.gson.Gson;

public class NoteHandler {
    private static final Gson GSON = new Gson();

    /** Reconstructs a note and its data from the stored JSON representation. */
    public static Note fromJson(String json) {
        NoteData data = GSON.fromJson(json, NoteData.class);
        if (data == null) {
            throw new IllegalArgumentException("Note JSON must not be null or empty");
        }
        Note note = createNote(data.getType());
        note.setNoteData(data);
        return note;
    }

    /** Creates a note implementation from the type stored in its NoteData. */
    public static Note createNote(String type) {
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
