```mermaid
classDiagram
class NoteFileManager {
+writeOne(filePath: String, note: Note) void
+writeAll(filePath: String, notes: ArrayList~Note~) void
+read(filePath: String) ArrayList~T~
}
```
