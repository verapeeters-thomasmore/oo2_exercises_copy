package be.thomasmore.oo2.uno.level1;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Player {
    private final int playerNumber;
    List<UNOCard> cards = new ArrayList<>();

    public Player(int playerNumber) {
        this.playerNumber = playerNumber;
    }

    public void addCard(UNOCard card){
        cards.add(card);
        cards.sort(Comparator.comparingInt(UNOCard::getValue));
    }

    public void addCards(List<UNOCard> newCards){
        cards.addAll(newCards);
        cards.sort(Comparator.comparingInt(UNOCard::getValue).reversed());
    }

    public UNOCard getNextCard(UNOCard cardOnTop) {
        UNOCard nextCard = cards.getFirst();
        cards.remove(nextCard);
        return nextCard;
    }

    @Override
    public String toString() {
        return "Player{" +
                "cards=" + cards +
                ", cardTotal=" + getHandValue() +
                '}';
    }

    public boolean hasCards() {
        return !cards.isEmpty();
    }

    public int getPlayerNumber() {
        return playerNumber;
    }

    public int getHandValue() {
        return cards.stream().map(UNOCard::getValue).reduce(Integer::sum).orElse(0);
    }
}
