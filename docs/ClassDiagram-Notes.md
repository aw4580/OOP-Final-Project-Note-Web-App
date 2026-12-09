# Notes

`Note` is the abstract base class for notes. It keeps shared identity and count state and holds a `NoteData` object for the note's content and options. Concrete note classes add color, expiration, or hover behavior through their corresponding interfaces.

For better rendering, consider copy and pasting the markdown into [mermaid.live](https://mermaid.live/).

```mermaid
classDiagram
    direction TB

    namespace DataLayer {
        class NoteData {
            -String type
            -String textContent
            -Coordinate position
            -String expireTime
            -String color
            -String hoverMessage
            +getType() / setType()
            +getText() / setText()
            +getCoordinates() / setCoordinates()
            +getExpireTime() / setExpireTime()
            +getColor() / setColor()
            +getHoverMessage() / setHoverMessage()
            +toJson() String
        }

        class Coordinate {
            -Integer xPosition
            -Integer yPosition
            +getCoordinate() int[]
            +setCoordinate(...)
        }
    }

    namespace Contracts {
        class Colored {
            <<interface>>
            +getColor() String
        }

        class Colorable {
            <<interface>>
            +setColor(String) void
        }

        class Expirable {
            <<interface>>
            +getExpireTime() String
            +setExpireTime(String) void
            +isExpired() Boolean
        }

        class Hoverable {
            <<interface>>
            +isRevealOnHover() boolean
        }
    }

    namespace NoteHierarchy {
        class Note {
            <<abstract>>
            -String UID
            -Integer count
            -NoteData noteData
            +getUID() String
            ~restoreUID(String) void
            +getCount() / setCount()
            +getNoteData() / setNoteData()
            ~applyFormOptions(...) void
        }

        class ColorableNote {
            ~String BROWSER_SCRIPT$
            -Pattern HEX_COLOR$
            +getColor() / setColor()
            ~applyFormOptions(...) void
        }

        class ExpirableNote {
            ~String BROWSER_SCRIPT$
            +getExpireTime() / setExpireTime()
            ~applyFormOptions(...) void
        }

        class HoverableNote {
            ~String BROWSER_SCRIPT$
            ~applyFormOptions(...) void
            ~setHoverMessage(NoteData, String)$ void
        }

        class GoldenNote {
            -String GOLD$
            +GoldenNote()
            +getColor() String
            +setNoteData(NoteData) void
        }

        class SpecialNote {
            ~applyFormOptions(...) void
        }
    }

    %% Aggregation
    Note o-- "1" NoteData : aggregates
    NoteData o-- "1" Coordinate : aggregates

    %% Interface Inheritance
    Colored <|-- Colorable

    %% Class Inheritance
    Note <|-- ColorableNote
    Note <|-- ExpirableNote
    Note <|-- HoverableNote
    Note <|-- GoldenNote
    ColorableNote <|-- SpecialNote

    %% Interface Realization
    Colorable <|.. ColorableNote
    Expirable <|.. ExpirableNote
    Hoverable <|.. HoverableNote
    Colored <|.. GoldenNote
    Hoverable <|.. SpecialNote
```
