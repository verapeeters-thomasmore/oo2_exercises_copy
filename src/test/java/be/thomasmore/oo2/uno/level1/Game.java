package be.thomasmore.oo2.uno.level1;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Game {
    private final Deck deck;
    private final List<Player> players = new ArrayList<>();
    private int playerIndex = 0;
    private int direction = 1;
    private UNOCard currentCardOnPile;

    public Game(String inputLine) {
        deck = Deck.createDeckFromString(inputLine);

        for (int i=0; i<4; i++) {
            Player player = new Player(i);
            player.addCards(deck.drawMany(7));
            players.add(player);
        }

        currentCardOnPile = deck.drawOne();
        handleCurrentCard();
        nextPlayer();

        for (int i=0; i<4; i++) {
            Player player = players.get(i);
            System.out.println(player);
        }
    }

    private void handleCurrentCard() {
        if (currentCardOnPile == UNOCard.PLUS2) {
            getNextPlayer().addCards(deck.drawMany(2));
            nextPlayer();
        }
        else if (currentCardOnPile == UNOCard.SKIP) {
            nextPlayer();
        }
        else if (currentCardOnPile == UNOCard.TURN) {
            direction = direction * -1;
        }
    }

    private Player getNextPlayer() {
        return players.get(nextPlayerIndex());
    }

    private void nextPlayer() {
        playerIndex = nextPlayerIndex();
    }

    private int nextPlayerIndex() {
        int nextPlayerIndex = playerIndex+direction;
        if (nextPlayerIndex >= players.size()) {
            return 0;
        }
        else if (nextPlayerIndex < 0) {
            return players.size()-1;
        }
        return nextPlayerIndex;
    }

    public String play() {
        System.out.println("Top of the pile is " + currentCardOnPile);
        while (playerFinished().isEmpty()) {
            System.out.print("Player " + (playerIndex+1) + " plays ");
            currentCardOnPile = players.get(playerIndex).getNextCard(currentCardOnPile);
            System.out.println(currentCardOnPile);
            handleCurrentCard();
            nextPlayer();
        }
        Player playerWhoWon = playerFinished().get();
        return "Player " + (playerWhoWon.getPlayerNumber() + 1) + " won!";
    }

    private Optional<Player> playerFinished() {
        return players.stream().filter(p -> !p.hasCards()).findFirst();
    }

    public List<Player> getPlayers() {
        return players;
    }
}
