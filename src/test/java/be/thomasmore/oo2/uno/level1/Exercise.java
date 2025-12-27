package be.thomasmore.oo2.uno.level1;

import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class Exercise {
    public static void main(String[] args) {
        try {
            URL url = Exercise.class.getClassLoader().getResource("uno/input.txt");

            List<String> lines = Files.readAllLines(Paths.get(url.toURI()));

            Game game = new Game(lines.getFirst());

            String playLog = game.play();

            System.out.println(playLog);

            List<Player> players = game.getPlayers();
            int totalValue = players.stream().mapToInt(Player::getHandValue).sum();
            System.out.println(totalValue);
        } catch (IOException | URISyntaxException e) {
            throw new RuntimeException(e);
        }
    }
}
