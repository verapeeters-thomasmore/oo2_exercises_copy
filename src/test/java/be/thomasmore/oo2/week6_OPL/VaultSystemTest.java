package be.thomasmore.oo2.week6_OPL;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class VaultSystemTest {

    private VaultSystem system = new VaultSystem();

    @Test
    void owner_vaultExistsAndHasOwner() {
        // Stap 2
        Optional<String> owner = system.getOwner(110);
        assertTrue(owner.isPresent());
        assertEquals("Alice", owner.get());
    }

    @Test
    void owner_vaultExistsButNoOwner() {
        // Stap 2
        Optional<String> owner = system.getOwner(309);
        assertTrue(owner.isEmpty());
    }

    @Test
    void owner_vaultDoesNotExist() {
        // Stap 2
        Optional<String> owner = system.getOwner(777);
        assertTrue(owner.isEmpty());
    }

    @Test
    void safeOwnerName_vaultExistsAndHasOwner() {
        // Stap 3
        assertEquals("Alice", system.getSafeOwnerName(110));
    }

    @Test
    void safeOwnerName_emptyOrNonExistentVault() {
        // Stap 3: Bestaande kluis maar waarde is null
        assertEquals("DISPONIBEL", system.getSafeOwnerName(309));

        // Stap 3: Onbestaande kluis
        assertEquals("DISPONIBEL", system.getSafeOwnerName(999));
    }

    @Test
    void testAllUniqueOwnersSorted() {
        // Stap 4
        List<String> owners = system.getAllUniqueOwnersSorted();

        // We verwachten exact 4 unieke namen in deze volgorde:
        assertEquals(4, owners.size(), "De lijst mag geen duplicaten of null-waarden bevatten.");
        assertEquals(List.of("Alice", "Bob", "Charlie", "Zeno"), owners);
    }
    @Test
    void testVaultDescriptionsSorted() {
        List<String> descriptions = system.getVaultDescriptionsSorted();

        // We controleren een paar specifieke entries in de gesorteerde lijst
        assertEquals("Kluis 110 is van Alice", descriptions.get(0));
        assertEquals("Kluis 205 is van Bob", descriptions.get(1)); // 205 was het nummer in de data

        // Check de null-waarde transformatie
        assertTrue(descriptions.contains("Kluis 309 is DISPONIBEL"));
        assertTrue(descriptions.contains("Kluis 780 is DISPONIBEL"));

        // Check of de lijst in totaal 7 items bevat
        assertEquals(7, descriptions.size());
    }
}