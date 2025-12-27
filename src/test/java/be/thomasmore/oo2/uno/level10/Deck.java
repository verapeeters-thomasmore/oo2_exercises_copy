package be.thomasmore.oo2.uno.level10;

import be.thomasmore.oo2.week3_OPL.uno.UNOKaart;

import java.util.List;
import java.util.stream.Stream;

public class Deck {
    private final List<UNOKaart> cards;
    private int index = 0;

    private Deck(List<UNOKaart> cards) {
        this.cards = cards;
    }

    public static Deck createDeckFromString(String cardText) {
        String[] cards = cardText.split(" ");
        return new Deck(Stream.of(cards).map(UNOKaart::valueOf).toList());
    }

    public UNOKaart drawOne() {
        if (index >= cards.size()) {
            index = 0;
        }
        return cards.get(index++);
    }

    public List<UNOKaart> drawMany(int count) {
        return Stream.generate(this::drawOne).limit(count).toList();
    }
}
