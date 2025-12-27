package be.thomasmore.oo2.uno.level10;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Game {
    private final Deck deck;
//    private final List<Player> players = new ArrayList<>();

    public Game(String inputFile) {
        try {
            List<String> lines = Files.readAllLines(Path.of(inputFile));
            deck = Deck.createDeckFromString(lines.getFirst());

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
