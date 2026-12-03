public class Coordinate {
    private Integer xPosition;
    private Integer yPosition;

    public Coordinate(int x, int y) {
        setCoordinate(x, y);
    }

    public int[] getCoordinate() {
        return new int[] {xPosition, yPosition};
    }

    public void setCoordinate(Integer x, Integer y) {
        if (x == null || y == null) {
            throw new IllegalArgumentException("Both coordinate values are required");
        }
        xPosition = x;
        yPosition = y;
    }

    public void setCoordinate(Coordinate position) {
        setCoordinate(position.xPosition, position.yPosition);
    }
}
