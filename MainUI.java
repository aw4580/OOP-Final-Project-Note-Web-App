public class MainUI {
    private final Coordinate position = new Coordinate(0, 0);

    public synchronized int[] getCoordinates() {
        return position.getCoordinate();
    }

    public synchronized void move(Integer x, Integer y) {
        position.setCoordinate(x, y);
    }

    public synchronized void move(Coordinate position) {
        this.position.setCoordinate(position);
    }
}
