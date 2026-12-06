import java.sql.SQLException;
import java.util.ArrayList;

/** Defines the common API for note database managers. */
public abstract class NoteDBManager {
    private final String db;

    protected NoteDBManager(String db) {
        if (db == null || db.isBlank()) {
            throw new IllegalArgumentException("Database path must not be blank");
        }
        this.db = db;
    }

    /** Appends a note to the configured database. */
    public void writeOne(Note note) throws SQLException {
        writeOne(db, note);
    }

    /** Appends a note to the specified database for this call. */
    public abstract void writeOne(String filePath, Note note) throws SQLException;

    /** Appends notes to the configured database. */
    public <T extends Note> void writeAll(ArrayList<T> notes) throws SQLException {
        writeAll(db, notes);
    }

    /** Appends notes to the specified database for this call. */
    public abstract <T extends Note> void writeAll(String filePath, ArrayList<T> notes)
            throws SQLException;

    /** Deletes one note by UID from the configured database. */
    public void deleteOne(String uid) throws SQLException {
        deleteOne(db, uid);
    }

    /** Deletes one note by UID from the specified database for this call. */
    public abstract void deleteOne(String filePath, String uid) throws SQLException;

    /** Deletes notes by UID from the configured database. */
    public void deleteSome(ArrayList<String> uids) throws SQLException {
        deleteSome(db, uids);
    }

    /** Deletes notes by UID from the specified database for this call. */
    public abstract void deleteSome(String filePath, ArrayList<String> uids) throws SQLException;

    /** Reads all notes from the configured database. */
    public ArrayList<Note> readAll() throws SQLException {
        return readAll(db);
    }

    /** Reads all notes from the specified database for this call. */
    public abstract ArrayList<Note> readAll(String filePath) throws SQLException;
}
