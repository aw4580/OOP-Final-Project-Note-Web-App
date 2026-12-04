```mermaid
classDiagram
class FileManager {
+write(filePath: String, obj: T, expectedClass: Class~T~) void
+writeAll(filePath: String, objs: ArrayList~T~, expectedClass: Class~T~) void
+read(filePath: String, expectedClass: Class~T~) ArrayList~T~
}
```
