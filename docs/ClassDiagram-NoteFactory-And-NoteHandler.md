```mermaid
classDiagram
    direction LR

    class NoteHandler {
        -Gson GSON$
        +create(String type, int x, int y, String text)$ Note
        +create(String type, int x, int y, String text, String color, String hoverMessage, String expireTime)$ Note
        +fromJson(String json)$ Note
        +fromJson(String json, String uid)$ Note
    }

    class NoteFactory {
        -NoteFactory()
        +create(String type)$ Note
    }

    class Note {
        <<abstract>>
    }

    class NoteData

    class HoverableNote
    class ColorableNote
    class ExpirableNote
    class GoldenNote
    class SpecialNote

    NoteHandler ..> NoteFactory
    NoteHandler ..> Note
    NoteHandler ..> NoteData

    NoteFactory ..> HoverableNote
    NoteFactory ..> ColorableNote
    NoteFactory ..> ExpirableNote
    NoteFactory ..> GoldenNote
    NoteFactory ..> SpecialNote
```
