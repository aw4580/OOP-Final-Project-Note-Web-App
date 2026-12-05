```mermaid
classDiagram
    class NoteData {
        -type : String
        -text : String
        -coordinate : Coordinate
        -expireTime : String
        -color : String
        +getType() String
        +setType(type : String) void
        +getText() String
        +setText(text : String) void
        +getCoordinate() Coordinate
        +setCoordinate(coordinate : Coordinate) void
        +getExpireTime() String
        +setExpireTime(expireTime : String) void
        +getColor() String
        +setColor(color : String) void
    }
```
