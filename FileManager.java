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
public class FileManager {

    /**
     * Appends a serializable object to a given path on disk.
     *
     * @param filePath      disk filepath
     * @param obj           the object being saved, usually a Note object
     * @param expectedClass class of the objects stored in the file
     * @throws IOException            Exception if writing to disk fails
     * @throws ClassNotFoundException Cannot cast Serializable Object back to original class
     */
    public <T extends Serializable> void write(String filePath, T obj, Class<T> expectedClass)
            throws IOException, ClassNotFoundException {
        ArrayList<T> single = new ArrayList<>();
        single.add(obj);
        writeAll(filePath, single, expectedClass);
    }

    /**
     * Appends an arrayList of serializable objects to a given path on disk while preserving existing items.
     *
     * @param filePath      disk filepath
     * @param objs          the arrayList of objects being appended
     * @param expectedClass class of the objects stored in the file
     * @throws IOException            Exception if writing to disk fails
     * @throws ClassNotFoundException Cannot cast Serializable Object back to original class
     */
    public <T extends Serializable> void writeAll(String filePath, ArrayList<T> objs, Class<T> expectedClass)
            throws IOException, ClassNotFoundException {
        // we need to use a wildcard T since an ArrayList of objects implementing Serializable isn't a subtype of ArrayList<Serializable>
        ArrayList<T> combined = read(filePath, expectedClass);
        combined.addAll(objs);
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(filePath))) {
            for (T item : combined) {
                out.writeObject(item);
            }
        }
    }

    /**
     * Reads serialized objects from disk into an ArrayList.
     *
     * @param filePath      disk filepath
     * @param expectedClass class of the objects being read
     * @return ArrayList of read objects
     * @throws IOException            Exception when reading file
     * @throws ClassNotFoundException Cannot cast Serializable Object back to original class
     */
    public <T> ArrayList<T> read(String filePath, Class<T> expectedClass) throws IOException, ClassNotFoundException {
        ArrayList<T> arr = new ArrayList<>();
        File file = new File(filePath);
        if (!file.exists() || file.length() == 0) {
            return arr;
        }
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(file))) {
            while (true) {
                try {
                    arr.add(expectedClass.cast(in.readObject()));
                } catch (EOFException e) {
                    break;
                    // normal end of file
                }
            }
        }
        return arr;
    }
}
