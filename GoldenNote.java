public class GoldenNote extends Note implements Colored {
    private static final String GOLD = "#FFD700";

    public GoldenNote() {
        getNoteData().setColor(GOLD);
    }

    @Override
    public String getColor() {
        return GOLD;
    }

    @Override
    public void setNoteData(NoteData noteData) {
        noteData.setColor(GOLD);
        super.setNoteData(noteData);
    }
}
