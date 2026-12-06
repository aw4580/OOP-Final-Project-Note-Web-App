import com.google.gson.Gson;

public class NoteHandler {
    private static final Gson GSON = new Gson();

    /** Reconstructs a note and its data from the stored JSON representation. */
    public static Note fromJson(String json) {
        NoteData data = GSON.fromJson(json, NoteData.class);
        if (data == null) {
            throw new IllegalArgumentException("Note JSON must not be null or empty");
        }
        Note note = NoteFactory.create(data.getType());
        note.setNoteData(data);
        return note;
    }
}
