```mermaid
classDiagram
    class NoteData {
        -type : String
        -textContent : String
        -position : Coordinate
        -expireTime : String
        -color : String
        +getType() String
        +setType(type : String) void
        +getText() String
        +setText(text : String) void
        +getCoordinates() int[]
        +setCoordinate(position : Coordinate) void
        +setCoordinates(x : Integer, y : Integer) void
        +getExpireTime() String
        +setExpireTime(expireTime : String) void
        +getColor() String
        +setColor(color : String) void
        +toJson() String
    }
```
