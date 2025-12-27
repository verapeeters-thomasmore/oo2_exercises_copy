package be.thomasmore.oo2.uno.level1;

import java.util.List;
import java.util.stream.Stream;

public class Deck {
    private final List<UNOCard> cards;
    private int index = 0;

    private Deck(List<UNOCard> cards) {
        this.cards = cards;
    }

    public static Deck createDeckFromString(String cardText) {

        return new Deck(
                Stream.of(cardText.split("\\.*"))
                        .map(String::valueOf)
                        .map(UNOCard::fromCode)
                        .toList());
    }

    public UNOCard drawOne() {
        if (index >= cards.size()) {
            index = 0;
        }
        return cards.get(index++);
    }

    public List<UNOCard> drawMany(int count) {
        return Stream.generate(this::drawOne).limit(count).toList();
    }
}
