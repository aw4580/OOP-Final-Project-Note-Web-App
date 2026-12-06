import java.util.UUID;

public abstract class Note {
    private String UID = UUID.randomUUID().toString();
    private Integer count = 0;
    /*
    private String textContent = "";
    private final Coordinate position = new Coordinate(0, 0);
    */
   private NoteData noteData = new NoteData();

    public String getUID() {
        return UID;
    }

    void restoreUID(String uid) {
        if (uid == null || uid.isBlank()) {
            throw new IllegalArgumentException("Note UID must not be blank");
        }
        UID = uid;
    }

    public Integer getCount() {
        return count;
    }

    public void setCount(Integer newCount) {
        count = newCount;
    }

/* 
    public String getTextContent() {
        return textContent;
    }

    public void setTextContent(String str) {
        textContent = str;
    }

    public int[] getCoordinates() {
        return position.getCoordinate();
    }

    public void setCoordinates(Integer x, Integer y) {
        position.setCoordinate(x, y);
    }

    public void setCoordinate(Coordinate position) {
        this.position.setCoordinate(position);
    }
*/
    public NoteData getNoteData() {
        return noteData;
    }
    public void setNoteData(NoteData noteData) {
        this.noteData = noteData;
    }

    void applyFormOptions(String color, String hoverMessage, String expireTime) {
    }
}
