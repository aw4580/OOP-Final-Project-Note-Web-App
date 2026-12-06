import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class NoteData {

    private String type;
    private String textContent;
    private Coordinate position = new Coordinate(0, 0);
    private String expireTime;
    private String color;
    private String hoverMessage;

    private static final Gson GSON = new GsonBuilder()
                .serializeNulls()
                .create();

    public String getType() {
        return type;
    }
    public void setType(String type) {
        this.type = type;
    }

    public String getText() {
        return textContent;
    }
    public void setText(String text) {
        this.textContent = text;
    }

    public int[] getCoordinates() {
        return position.getCoordinate();
    }
    public void setCoordinate(Coordinate position) {
        this.position.setCoordinate(position);
    }
    public void setCoordinates(Integer x, Integer y) {
        position.setCoordinate(x, y);
    }

    public String getExpireTime() {
        return expireTime;
    }
    public void setExpireTime(String expireTime) {
        this.expireTime = expireTime;
    }

    public String getColor() {
        return color;
    }
    public void setColor(String color) {
        this.color = color;
    }

    public String getHoverMessage() {
        return hoverMessage;
    }
    public void setHoverMessage(String hoverMessage) {
        this.hoverMessage = hoverMessage;
    }

    public String toJson() {
        return GSON.toJson(this);
    }
}
