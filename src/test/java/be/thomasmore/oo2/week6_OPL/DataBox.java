package be.thomasmore.oo2.week6_OPL;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Een generieke container die een lijst van items van type T beheert.
 */
public class DataBox<T> {
    private List<T> items = new ArrayList<>();

    /**
     * Stap 1: Voegt een item toe aan de box.
     */
    public void add(T item) {
        items.add(item);
    }

    public int getSize() {
        return items.size();
    }

    /**
     * Stap 2: Verwijdert alle duplicaten uit de lijst met behulp van streams.
     */
    public void removeDuplicates() {
        items = items.stream()
                .distinct()
                .toList();
    }

    /**
     * Stap 3: Zet alle items om naar hun String-representatie.
     */
    public List<String> getItemsAsStrings() {
        return items.stream()
                .map(item -> item == null ? "null" : item.toString())
                .toList();
    }

    /**
     * Stap 4: Hulpmethoden voor inspectie van de lijst.
     */
    public int getFirstOccurrence(T item) {
        return items.indexOf(item);
    }


    /**
     * Stap 5: Haalt veilig een item op basis van index.
     */
    public Optional<T> getItem(int index) {
        if (index < 0 || index >= items.size()) {
            return Optional.empty();
        }
        return Optional.of(items.get(index));
    }

    /**
     * Stap 6: Returnt de inhoud en maakt de box onmiddellijk leeg.
     */
    public List<T> flush() {
        List<T> currentItems = new ArrayList<>(items);
        items.clear();
        return currentItems;
    }
}