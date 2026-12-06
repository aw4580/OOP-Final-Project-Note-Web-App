```mermaid
classDiagram
    class NoteDBManager {
        <<abstract>>
        -db : String
        #NoteDBManager(db : String)
        +writeOne(note : Note) void
        +writeOne(filePath : String, note : Note)* void
        +writeAll(notes : ArrayList~T~) void
        +writeAll(filePath : String, notes : ArrayList~T~)* void
        +deleteOne(uid : String) void
        +deleteOne(filePath : String, uid : String)* void
        +deleteSome(uids : ArrayList~String~) void
        +deleteSome(filePath : String, uids : ArrayList~String~)* void
        +readAll() ArrayList~Note~
        +readAll(filePath : String)* ArrayList~Note~
    }

    class NoteSQLiteManager {
        +NoteSQLiteManager(db : String)
        +writeOne(filePath : String, note : Note) void
        +writeAll(filePath : String, notes : ArrayList~T~) void
        +deleteOne(filePath : String, uid : String) void
        +deleteSome(filePath : String, uids : ArrayList~String~) void
        +readAll(filePath : String) ArrayList~Note~
        -connect(filePath : String) Connection
        -ensureTable(connection : Connection) void
    }

    class NoteHandler {
        -GSON : Gson
        +fromJson(json : String)$ Note
    }

    NoteDBManager <|-- NoteSQLiteManager
    NoteSQLiteManager --> NoteHandler : creates notes with
    NoteHandler --> NoteFactory : creates note types with

    class NoteFactory {
        +create(type : String)$ Note
    }
```
