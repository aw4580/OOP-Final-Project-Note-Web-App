import com.google.gson.Gson;

public class NoteHandler {
    private static final Gson GSON = new Gson();

    /** Creates a note and fills its data from the submitted form fields. */
    public static Note create(String type, int x, int y, String text) {
        Note note = NoteFactory.create(type);
        NoteData data = note.getNoteData();
        data.setType(type);
        data.setCoordinates(x, y);
        data.setText(text);
        return note;
    }

    public static Note create(String type, int x, int y, String text,
            String color, String hoverMessage, String expireTime) {
        Note note = create(type, x, y, text);
        note.applyFormOptions(color, hoverMessage, expireTime);
        return note;
    }

    /** Reconstructs a note and its data from the stored JSON representation. */
    public static Note fromJson(String json) {
        return fromJson(json, null);
    }

    /** Reconstructs a note, its data, and its persisted UID. */
    public static Note fromJson(String json, String uid) {
        NoteData data = GSON.fromJson(json, NoteData.class);
        if (data == null) {
            throw new IllegalArgumentException("Note JSON must not be null or empty");
        }
        Note note = NoteFactory.create(data.getType());
        note.setNoteData(data);
        if (uid != null) {
            note.restoreUID(uid);
        }
        return note;
    }
}
