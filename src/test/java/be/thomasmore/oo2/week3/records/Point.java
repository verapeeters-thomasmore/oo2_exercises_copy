package be.thomasmore.oo2.week3.records;

public record Point(int x, int y) {
    public static final Point ORIGIN = new Point(0, 0);

    public Point {
        if (x < 0 || y < 0) {
            throw new IllegalArgumentException("Coordinates must be non-negative");
        }
    }

    public Point (int xAndY) {
        this(xAndY, xAndY);
    }

    public Point add(Point other) {
        return new Point(this.x + other.x, this.y + other.y);
    }
}