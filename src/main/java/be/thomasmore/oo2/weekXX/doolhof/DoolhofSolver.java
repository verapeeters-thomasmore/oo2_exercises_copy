package be.thomasmore.oo2.weekXX.doolhof;

import be.thomasmore.oo2.utilities.FileUtils;

import java.util.List;

public class DoolhofSolver {

    public static void main(String[] args) {
        // 1. Inladen van het doolhof
        List<String> maze = FileUtils.readAllLinesFromResource("week7/doolhof.txt");

        // 2. Streamen door de routes
        System.out.println("--- Winnende Routes ---");

        FileUtils.readAllLinesFromResource("week7/routes.txt")
                .stream()
                .filter(line -> !line.isBlank())
                .forEach(line -> {
                     // Parsing: "x,y;N,Z,O..."
                     String[] parts = line.split(";");
                     String[] coords = parts[0].split(",");
                     String[] moves = parts[1].split(",");

                     Position startPos = new Position(
                         Integer.parseInt(coords[0]),
                         Integer.parseInt(coords[1]),
                         false
                     );

                     // Gebruik reduce om de volledige route af te leggen
                    Position finalPos = startPos;
                    for (String move : moves) {
                        finalPos = movePerson(finalPos, move, maze);
                    }

                    if (finalPos.isInvalid()) {
                         System.out.println("Fout! Start " + parts[0] + " is op een muur gebotst");
                     }
                     else if (maze.get(finalPos.y()).charAt(finalPos.x()) != 'E') {
                         System.out.println("Fout! Start " + parts[0] + " is niet op de uitgang geëindigd.");
                     }
                     else {
                         System.out.println("Succes! Start " + parts[0] + " bereikte de uitgang.");
                     }
                 });

    }

    private static Position movePerson(Position p, String move, List<String> maze) {
        // Als we al een fout hadden, blijven we in die fouttoestand (short-circuit imitatie)
        if (p.isInvalid()) return p;

        int nx = p.x(), ny = p.y();
        switch (move) {
            case "N" -> ny--;
            case "Z" -> ny++;
            case "O" -> nx++;
            case "W" -> nx--;
        }

        // Check Muur
        if (maze.get(ny).charAt(nx) == '#') {
            return new Position(nx, ny, true);
        }

        // Geldige stap
        return new Position(nx, ny, false);
    }
}