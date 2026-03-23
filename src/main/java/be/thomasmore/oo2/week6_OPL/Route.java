package be.thomasmore.oo2.week6_OPL;

import java.awt.*;
import java.util.List;

public record Route (Point start, List<String> directions) {
//    Point calculateEndpoint() {
//        Point end = new Point(start.x, start.y);
//        return directions.stream()
//                .map(nextDirection -> {
//                    switch (nextDirection) {
//                        case "N": return new Point(0, -1);
//                        case "S": return new Point(0, 1);
//                        case "O": return new Point(1, 0);
//                        case "W": return new Point(-1, 0);
//                        default: throw new IllegalArgumentException("Invalid direction: " + nextDirection);
//                    }
//                });
//    }
}
