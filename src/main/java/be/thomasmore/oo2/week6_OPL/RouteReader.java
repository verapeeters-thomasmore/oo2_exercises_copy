package be.thomasmore.oo2.week6_OPL;

import java.awt.*;
import java.util.List;

public class RouteReader {
    public Route readRoute(String routeText) {
        String[] parts = routeText.split(";");
        String[] stringParts = parts[0].split(",");
        Point start = new Point(Integer.parseInt(stringParts[0]), Integer.parseInt(stringParts[1]));
        String[] directions = parts[1].split(",");

        return new Route(start, List.of(directions));
    }

}
