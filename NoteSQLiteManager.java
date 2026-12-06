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
            String sql = "INSERT INTO notes (note_data) VALUES (?)";
            try (PreparedStatement insert = connection.prepareStatement(sql)) {
                for (Note note : notes) {
                    if (note == null || note.getNoteData() == null) {
                        throw new IllegalArgumentException("Notes and their data must not be null");
                    }
                    NoteData data = note.getNoteData();
                    if (data.getType() == null || data.getType().isBlank()) {
                        data.setType(note.getClass().getSimpleName());
                    }
                    insert.setString(1, data.toJson());
                    insert.addBatch();
                }
                insert.executeBatch();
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
                 ResultSet results = query.executeQuery("SELECT note_data FROM notes ORDER BY id")) {
                while (results.next()) {
                    notes.add(NoteHandler.fromJson(results.getString("note_data")));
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
                    + "id INTEGER PRIMARY KEY AUTOINCREMENT, note_data TEXT NOT NULL)");
        }
    }

}
