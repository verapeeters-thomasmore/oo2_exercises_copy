package be.thomasmore.oo2.week6_OPL;

import java.util.*;

public class VaultSystem {
    private final Map<Integer, String> vaults;

    public VaultSystem() {
        vaults = new HashMap<>();
        vaults.put(110, "Alice");
        vaults.put(205, "Bob");
        vaults.put(309, null);
        vaults.put(440, "Alice");
        vaults.put(502, "Zeno");
        vaults.put(615, "Charlie");
        vaults.put(780, null);
    }

    /**
     * Stap 2: Haal de eigenaar op verpakt in een Optional.
     */
    public Optional<String> getOwner(int vaultId) {
        return Optional.ofNullable(vaults.get(vaultId));
    }






    /**
     * Stap 3: Retourneer de naam of "DISPONIBEL" als er geen eigenaar is.
     */
    public String getSafeOwnerName(int vaultId) {
        return getOwner(vaultId).orElse("DISPONIBEL");
    }

    /**
     * Stap 4: Haal alle unieke eigenaars op, gesorteerd en zonder null-waarden.
     */
    public List<String> getAllUniqueOwnersSorted() {
        return vaults.values().stream()
                .filter(Objects::nonNull) // Filtert de null-waarden (309, 780) eruit
                .distinct()               // Zorgt dat "Alice" (110, 440) slechts één keer voorkomt
                .sorted()                 // Sorteert alfabetisch: Alice, Bob, Charlie, Zeno
                .toList();
    }

    /**
     * Stap 5: Returnt een gesorteerde lijst van kluisbeschrijvingen in het formaat
     * "Kluis [nummer] is van [eigenaar]" of "DISPONIBEL".
     */
    public List<String> getVaultDescriptionsSorted() {
        return vaults.entrySet().stream()
                .sorted(Map.Entry.comparingByKey()) // Sorteer op kluisnummer (sleutel)
                .map(entry -> {
                    String owner = entry.getValue() == null ? "DISPONIBEL" : "van " + entry.getValue();
                    return String.format("Kluis %d is %s", entry.getKey(), owner);
                })
                .toList();
    }
}