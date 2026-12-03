import io.javalin.Javalin;
import io.javalin.validation.ValidationException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class CoordinateServer {
    public static void main(String[] args) throws IOException {
        int port = 8080;
        String page = Files.readString(Path.of("index.html"));
        String styles = Files.readString(Path.of("styles.css"));
        String script = Files.readString(Path.of("eventListener.js"));
        MainUI mainUI = new MainUI();

        Javalin.create(config -> {
            config.routes.exception(ValidationException.class, (error, ctx) -> ctx.status(400));
            config.routes.get("/", ctx -> ctx.html(page));
            config.routes.get("/styles.css", ctx -> ctx.contentType("text/css").result(styles));
            config.routes.get("/eventListener.js", ctx -> ctx.contentType("text/javascript").result(script));
            config.routes.post("/move", ctx -> mainUI.move(
                    ctx.formParamAsClass("x", Integer.class).get(),
                    ctx.formParamAsClass("y", Integer.class).get()));
        }).start("127.0.0.1", port);
    }
}
