import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

/**
 * Stores JSON-formatted NoteData in a SQLite database.
*/
public class NoteSQLiteManager extends NoteDBManager {
    public NoteSQLiteManager(String db) {
        super(db);
    }

    /** Appends a note to the specified SQLite database for this call. */
    @Override
    public void writeOne(String filePath, Note note) throws SQLException {
        ArrayList<Note> notes = new ArrayList<>();
        notes.add(note);
        writeAll(filePath, notes);
    }

    /** Appends notes to the specified SQLite database for this call. */
    @Override
    public <T extends Note> void writeAll(String filePath, ArrayList<T> notes) throws SQLException {
        try (Connection connection = connect(filePath)) {
            ensureTable(connection);
            String sql = "INSERT INTO notes (uid, note_data) VALUES (?, ?)";
            try (PreparedStatement insert = connection.prepareStatement(sql)) {
                for (Note note : notes) {
                    if (note == null || note.getNoteData() == null) {
                        throw new IllegalArgumentException("Notes and their data must not be null");
                    }
                    NoteData data = note.getNoteData();
                    if (data.getType() == null || data.getType().isBlank()) {
                        data.setType(note.getClass().getSimpleName());
                    }
                    insert.setString(1, note.getUID());
                    insert.setString(2, data.toJson());
                    insert.addBatch();
                }
                insert.executeBatch();
            }
        }
    }

    /** Deletes one note by UID from the specified SQLite database. */
    @Override
    public void deleteOne(String filePath, String uid) throws SQLException {
        ArrayList<String> uids = new ArrayList<>();
        uids.add(uid);
        deleteSome(filePath, uids);
    }

    /** Deletes each note matching a UID in the specified SQLite database. */
    @Override
    public void deleteSome(String filePath, ArrayList<String> uids) throws SQLException {
        if (uids == null) {
            throw new IllegalArgumentException("UID list must not be null");
        }
        if (uids.isEmpty()) {
            return;
        }

        try (Connection connection = connect(filePath)) {
            ensureTable(connection);
            connection.setAutoCommit(false);
            try (PreparedStatement delete = connection.prepareStatement(
                    "DELETE FROM notes WHERE uid = ?")) {
                for (String uid : uids) {
                    delete.setString(1, uid);
                    delete.addBatch();
                }
                delete.executeBatch();
                connection.commit();
            } catch (SQLException e) {
                connection.rollback();
                throw e;
            }
        }
    }

    /** Reads notes from the specified SQLite database for this call. */
    @Override
    public ArrayList<Note> readAll(String filePath) throws SQLException {
        ArrayList<Note> notes = new ArrayList<>();
        try (Connection connection = connect(filePath)) {
            ensureTable(connection);
            try (Statement query = connection.createStatement();
                 ResultSet results = query.executeQuery("SELECT uid, note_data FROM notes ORDER BY id")) {
                while (results.next()) {
                    notes.add(NoteHandler.fromJson(
                            results.getString("note_data"), results.getString("uid")));
                }
            }
        }
        return notes;
    }

    private static Connection connect(String filePath) throws SQLException {
        if (filePath == null || filePath.isBlank()) {
            throw new IllegalArgumentException("Database path must not be blank");
        }
        return DriverManager.getConnection("jdbc:sqlite:" + filePath);
    }

    private static void ensureTable(Connection connection) throws SQLException {
        try (Statement statement = connection.createStatement()) {
            statement.executeUpdate("CREATE TABLE IF NOT EXISTS notes ("
                    + "id INTEGER PRIMARY KEY AUTOINCREMENT, uid TEXT NOT NULL, note_data TEXT NOT NULL)");
            boolean hasUid = false;
            try (ResultSet columns = statement.executeQuery("PRAGMA table_info(notes)")) {
                while (columns.next()) {
                    if ("uid".equalsIgnoreCase(columns.getString("name"))) {
                        hasUid = true;
                        break;
                    }
                }
            }
            if (!hasUid) {
                statement.executeUpdate("ALTER TABLE notes ADD COLUMN uid TEXT");
            }
            ArrayList<Long> rowsMissingUid = new ArrayList<>();
            try (ResultSet missingUids = statement.executeQuery(
                    "SELECT id FROM notes WHERE uid IS NULL OR uid = ''")) {
                while (missingUids.next()) {
                    rowsMissingUid.add(missingUids.getLong("id"));
                }
            }
            try (PreparedStatement update = connection.prepareStatement(
                    "UPDATE notes SET uid = ? WHERE id = ?")) {
                for (Long id : rowsMissingUid) {
                    update.setString(1, java.util.UUID.randomUUID().toString());
                    update.setLong(2, id);
                    update.addBatch();
                }
                update.executeBatch();
            }
            statement.executeUpdate("CREATE UNIQUE INDEX IF NOT EXISTS idx_notes_uid ON notes(uid)");
        }
    }

}
