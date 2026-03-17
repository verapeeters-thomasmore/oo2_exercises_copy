package be.thomasmore.oo2.week6_OPL;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class DataBoxTest {
    record Game(int id, String name, double price) {
    }

    private final DataBox<String> boxWithStrings = new DataBox<>();
    private final DataBox<Game> boxWithGames = new DataBox<>();

    @Test
    void testAddAndSizeStrings() {
        boxWithStrings.add("Item 1");
        boxWithStrings.add("Item 2");

        int size = boxWithStrings.getSize();

        assertEquals(2, size, "Na het toevoegen van twee objecten moet de size 2 zijn.");
    }

    @Test
    void testAddAndSizeBoxOfGames() {
        boxWithGames.add(new Game(1, "The Legend of Zelda: Ocarina of Time", 19.99));
        boxWithGames.add(new Game(2, "Super Mario Odyssey", 49.99));

        int size = boxWithGames.getSize();

        assertEquals(2, size, "Na het toevoegen van twee objecten moet de size 2 zijn.");
    }

    @Test
    void testRemoveDuplicates() {
        boxWithStrings.add("Java");
        boxWithStrings.add("Java");
        boxWithStrings.add("Python");

        boxWithStrings.removeDuplicates();

        assertEquals(2, boxWithStrings.getSize(), "Duplicaten moeten verwijderd zijn.");
    }

    @Test
    void testRemoveDuplicatesBoxOfGames() {
        boxWithGames.add(new Game(101, "Minecraft", 29.99));
        boxWithGames.add(new Game(101, "Minecraft", 29.99));
        boxWithGames.add(new Game(102, "Terraria", 9.99));

        boxWithGames.removeDuplicates();

        assertEquals(2, boxWithGames.getSize(), "Duplicaten moeten verwijderd zijn.");
    }

    @Test
    void testAsStrings() {
        // We testen hier specifiek met een andere box-type (Integer)
        DataBox<Integer> numberBox = new DataBox<>();
        numberBox.add(10);
        numberBox.add(20);

        List<String> result = numberBox.getItemsAsStrings();

        assertEquals("10", result.get(0));
        assertEquals("20", result.get(1));
        assertTrue(result.get(0) instanceof String);
    }

    @Test
    void testAsStringsBoxOfGames() {
        boxWithGames.add(new Game(50, "Portal", 9.99));
        boxWithGames.add(new Game(51, "Half-Life 2", 14.99));

        List<String> result = boxWithGames.getItemsAsStrings();

        assertEquals("Game[id=50, name=Portal, price=9.99]", result.get(0));
        assertEquals("Game[id=51, name=Half-Life 2, price=14.99]", result.get(1));
    }

    @Test
    void testSearchAndSize() {
        boxWithStrings.add("Appel");
        boxWithStrings.add("Peer");
        boxWithStrings.add("Banaan");

        assertEquals(3, boxWithStrings.getSize());
        assertEquals(1, boxWithStrings.getFirstOccurrence("Peer"));
        assertEquals(-1, boxWithStrings.getFirstOccurrence("Kers"));
    }

    @Test
    void testSearchAndSizeBoxOfGames() {
        Game hollowKnight = new Game(7, "Hollow Knight", 14.99);
        Game celeste = new Game(8, "Celeste", 19.99);
        Game stardewValley = new Game(9, "Stardew Valley", 14.99);
        Game undertale = new Game(10, "Undertale", 9.99);

        boxWithGames.add(hollowKnight);
        boxWithGames.add(celeste);
        boxWithGames.add(stardewValley);

        assertEquals(3, boxWithGames.getSize());
        assertEquals(1, boxWithGames.getFirstOccurrence(celeste));
        assertEquals(-1, boxWithGames.getFirstOccurrence(undertale));
    }

    @Test
    void testExistsAtIndex() {
        boxWithStrings.add("Eerste");

        Optional<String> valid = boxWithStrings.getItem(0);
        Optional<String> invalid = boxWithStrings.getItem(99);

        assertTrue(valid.isPresent());
        assertEquals("Eerste", valid.get());
        assertTrue(invalid.isEmpty());
    }

    @Test
    void testExistsAtIndexBoxOfGames() {
        Game doom = new Game(99, "DOOM", 19.93);
        boxWithGames.add(doom);

        Optional<Game> valid = boxWithGames.getItem(0);
        Optional<Game> invalid = boxWithGames.getItem(99);

        assertTrue(valid.isPresent());
        assertEquals(doom, valid.get());
        assertTrue(invalid.isEmpty());
    }

    @Test
    void testFlush() {
        boxWithStrings.add("Data");
        List<String> result = boxWithStrings.flush();

        assertEquals(1, result.size());
        assertEquals(0, boxWithStrings.getSize(), "Na een flush moet de box leeg zijn.");
    }

    @Test
    void testFlushBoxOfGames() {
        boxWithGames.add(new Game(77, "Elden Ring", 59.99));
        boxWithGames.add(new Game(78, "Bloodborne", 39.99));

        List<Game> result = boxWithGames.flush();

        assertEquals(2, result.size());
        assertEquals(0, boxWithGames.getSize(), "Na een flush moet de box leeg zijn.");
    }

}