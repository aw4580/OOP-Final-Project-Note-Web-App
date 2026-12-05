import java.io.Serializable;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;

/*
    FIXME:
    ObjectOutputStream rewrites the whole file on every run which makes handling messy.
    Currently when writing, we load all contents in the file into memory,
        append the new items to memory and then finally write to disk.
    The write/read logic should be sound, but we'll need to evaluate moving to JSON, which will need custom loaders that handle creating objects.
*/
public class NoteFileManager {

    /**
     * Appends a Note object to a given path on disk.
     *
     * @param filePath      disk filepath
     * @param note           the note or subtype of note being saved
     * @throws IOException            Exception if writing to disk fails
     * @throws ClassNotFoundException  Exception when casting object back to original class
     */
    public void writeOne(String filePath, Note note)
            throws IOException, ClassNotFoundException {
        ArrayList<Note> single = new ArrayList<>();
        single.add(note);
        writeAll(filePath, single);
    }

    /**
     * Appends an arrayList of Notes to a given path on disk while preserving existing items.
     *
     * @param filePath      disk filepath
     * @param notes          the arrayList of notes being appended
     * @throws IOException            Exception if writing to disk fails
     * @throws ClassNotFoundException  Exception when casting object back to original class
     */
    public <T extends Note> void writeAll(String filePath, ArrayList<T> notes)
            throws IOException, ClassNotFoundException {
        ArrayList<Note> combined = read(filePath);
        combined.addAll(notes);
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(filePath))) {
            for (Note item : combined) {
                out.writeObject(item);
            }
        }
    }

    /**
     * Reads notes from disk into an ArrayList.
     * 
     * @param filePath      disk filepath
     * @return ArrayList of note objects
     * @throws IOException            Exception when reading file
     * @throws ClassNotFoundException  Exception when casting object back to original class
     */
    public ArrayList<Note> read(String filePath) throws IOException, ClassNotFoundException {
        ArrayList<Note> arr = new ArrayList<>();
        File file = new File(filePath);
        if (!file.exists() || file.length() == 0) {
            return arr;
        }
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(file))) {
            while (true) {
                try {
                    arr.add((Note) in.readObject());
                } catch (EOFException e) {
                    break;
                    // normal end of file
                }
            }
        }
        return arr;
    }
}
