import com.google.gson.Gson;
import io.javalin.Javalin;
import io.javalin.validation.ValidationException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class NoteServer {
    private static final Gson GSON = new Gson();
    // Maximum top-left position for a 120 × 120 note on the 800 × 600 board.
    private static final int MAX_NOTE_X = 680;
    private static final int MAX_NOTE_Y = 480;

    public static void main(String[] args) throws IOException {
        int port = 8080;
        String page = Files.readString(Path.of("index.html"));
        String styles = Files.readString(Path.of("styles.css"));
        String script = Files.readString(Path.of("eventListener.js"));
        String renderer = Files.readString(Path.of("noteRenderer.js"));
        NoteDBManager noteDB = new NoteSQLiteManager("notes.db");

        Javalin.create(config -> {
            config.routes.exception(ValidationException.class,
                    (error, ctx) -> ctx.status(400).result("Enter two integer coordinates."));
            config.routes.exception(IllegalArgumentException.class,
                    (error, ctx) -> ctx.status(400).result(error.getMessage()));
            config.routes.get("/", ctx -> ctx.html(page));
            config.routes.get("/styles.css", ctx -> ctx.contentType("text/css").result(styles));
            config.routes.get("/eventListener.js", ctx -> ctx.contentType("text/javascript").result(script));
            config.routes.get("/expirableNote.js",
                    ctx -> ctx.contentType("text/javascript").result(ExpirableNote.BROWSER_SCRIPT));
            config.routes.get("/hoverableNote.js",
                    ctx -> ctx.contentType("text/javascript").result(HoverableNote.BROWSER_SCRIPT));
            config.routes.get("/colorableNote.js",
                    ctx -> ctx.contentType("text/javascript").result(ColorableNote.BROWSER_SCRIPT));
            config.routes.get("/noteRenderer.js",
                    ctx -> ctx.contentType("text/javascript").result(renderer));
            config.routes.get("/notes", ctx -> {
                String notesJson = GSON.toJson(noteDB.readAll().stream()
                        .map(Note::getNoteData).toList());
                ctx.contentType("application/json").result(notesJson);
            });
            config.routes.post("/notes", ctx -> {
                int x = ctx.formParamAsClass("x", Integer.class).get();
                int y = ctx.formParamAsClass("y", Integer.class).get();
                if (x < 0 || x > MAX_NOTE_X || y < 0 || y > MAX_NOTE_Y) {
                    throw new IllegalArgumentException(
                            "X must be between 0 and " + MAX_NOTE_X
                            + " and Y between 0 and " + MAX_NOTE_Y + ".");
                }
                Note note = NoteHandler.create(
                        ctx.formParam("notetype"),
                        x,
                        y,
                        ctx.formParam("text"),
                        ctx.formParam("color"),
                        ctx.formParam("hoverMessage"),
                        ctx.formParam("expireTime"));
                noteDB.writeOne(note);
                ctx.contentType("application/json").result(GSON.toJson(note.getNoteData()));
            });
        }).start("127.0.0.1", port);
    }
}
