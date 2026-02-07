package be.thomasmore.oo2.week1_OPL.collections;

import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

//exercise 9 and 10
public class MapTest {
    @Test
    void map_simple() {
        // Naam (Sleutel) -> Telefoonnummer (Waarde)
        Map<String, String> telefoonboek = new HashMap<>();

        // 2. Contacten toevoegen
        telefoonboek.put("Jan Pieters", "0475-123456");
        telefoonboek.put("Marie De Vos", "0498-765432");
        telefoonboek.put("Tom Willems", "0486-112233");

        System.out.println("Telefoonboek: " + telefoonboek);

        // 3. Nummer ophalen
        String janNummer = telefoonboek.get("Jan Pieters");
        System.out.println("Nummer van Jan Pieters: " + janNummer);
        assertEquals("0475-123456", janNummer);

        // 4. Naam controleren
        assertTrue(telefoonboek.containsKey("Tom Willems"));
        assertFalse(telefoonboek.containsKey("Dirk Jacobs"));

        // 5. Bestaande sleutel updaten
        telefoonboek.put("Jan Pieters", "0475-998877"); // Update het nummer van Jan
        janNummer = telefoonboek.get("Jan Pieters");
        System.out.println("Nieuw nummer van Jan Pieters: " + janNummer);
        assertEquals("0475-998877", janNummer);
    }

    @Test
    void map_advanced() {
        String zin = "Java is de beste programmeertaal, en Java is ook erg leuk!";

        // 1. Maak de Map aan: Woord (Sleutel) -> Totaal aantal keer (Waarde)
        Map<String, Integer> woordFrequentie = new HashMap<>();

        // 2. Maak de string schoon (optioneel) en splits deze in woorden (op een eenvoudige manier)
        // Verwijder leestekens, zet alles om naar kleine letters en split op spaties
        String schoneZin = zin.toLowerCase().replaceAll("[^a-zA-Z\\s]", "");
        String[] woorden = schoneZin.split("\\s+"); // \s is de escapecode voor whitespace

        System.out.println("Analyseren van de woorden...");

        // 3. en 4. Loop door de woorden en tel de frequentie
        for (String woord : woorden) {
            if (woord.isEmpty()) continue; // Lege strings negeren

            // Optie 1: Gebruik getOrDefault
            // Haal de huidige telling op (of 0 als het woord nog niet bestaat), en tel er 1 bij op
            int huidigeTelling = woordFrequentie.getOrDefault(woord, 0);
            woordFrequentie.put(woord, huidigeTelling + 1);

            // Optie 2: Alternatief met containsKey()
            /*
            if (woordFrequentie.containsKey(woord)) {
                woordFrequentie.put(woord, woordFrequentie.get(woord) + 1);
            } else {
                woordFrequentie.put(woord, 1);
            }
            */
        }

        // 5. Resultaat afdrukken
        System.out.println("\n--- Woordfrequentie ---");
        for (Map.Entry<String, Integer> entry : woordFrequentie.entrySet()) {
            System.out.println("'" + entry.getKey() + "': " + entry.getValue() + " keer");
        }
        System.out.println("------------------------");

        assertEquals(2, woordFrequentie.get("is"));
        assertEquals(9, woordFrequentie.size());
    }
}
