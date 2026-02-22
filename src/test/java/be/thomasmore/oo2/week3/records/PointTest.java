package be.thomasmore.oo2.week3.records;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

public class PointTest {
    @Test
    public void testPointCreation() {
        Point point = new Point(3, 4);

        assertEquals(3, point.x());
        assertEquals(4, point.y());
    }

    @Test
    public void testPointEquality() {
        Point point1 = new Point(5, 6);
        Point point2 = new Point(5, 6);
        Point point3 = new Point(7, 8);

        assertEquals(point1, point2);
        assertEquals(point1.hashCode(), point2.hashCode());
        assertNotEquals(point1, point3);
    }

    @Test
    public void testPointToString() {
        Point point = new Point(1, 2);
        String expectedString = "Point[x=1, y=2]";

        assertEquals(expectedString, point.toString());
    }

    @Test
    public void testPointAddition() {
        Point point1 = new Point(2, 3);
        Point point2 = new Point(4, 5);
        Point result = point1.add(point2);

        assertEquals(new Point(6, 8), result);
    }

    @Test
    public void testPointNegativeCoordinates() {
        try {
            new Point(-1, 2);
        } catch (IllegalArgumentException e) {
            assertEquals("Coordinates must be non-negative", e.getMessage());
        }

        try {
            new Point(2, -3);
        } catch (IllegalArgumentException e) {
            assertEquals("Coordinates must be non-negative", e.getMessage());
        }
    }

    @Test
    public void testPointWithSingleCoordinate() {
        Point point = new Point(5);
        assertEquals(5, point.x());
        assertEquals(5, point.y());
    }

    @Test
    public void testPointOrigin() {
        Point origin = Point.ORIGIN;
        assertEquals(0, origin.x());
        assertEquals(0, origin.y());
    }
}
