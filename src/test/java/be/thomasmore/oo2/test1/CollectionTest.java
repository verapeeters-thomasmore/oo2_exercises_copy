package be.thomasmore.oo2.test1;

import be.thomasmore.oo2.utilities.FileUtils;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CollectionTest {

    @Test
    void woordenLijst_zonderStreams() {
        // Oefening op Map en Set (zonder Stream!)
        // Verzamel de woorden in woorden.txt in een map waarvan de sleutel een letter is
        // en de waarde een lijst van unieke (!) woorden die met die letter beginnen
        // Zoek daarna de letter (en het aantal) die het vaakst voorkomt als eerste letter

        List<String> lines = FileUtils.readAllLinesFromResource("test1/woorden.txt");

        int maxCount = 0;
        String maxLetter = "";

        assertEquals(31, maxCount);
        assertEquals("S", maxLetter);
    }

}
