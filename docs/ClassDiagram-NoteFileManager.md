```mermaid
classDiagram
class NoteFileManager {
+writeOne(filePath: String, note: Note) void
+writeAll(filePath: String, notes: ArrayList~T~) void
+read(filePath: String) ArrayList~Note~
}
```
