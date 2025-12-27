package be.thomasmore.oo2.week2_OPL.toegangscontrole;

import javax.swing.text.html.Option;
import java.util.*;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Toegangscontrole {
    private final List<Lid> leden;
    private final List<Inschrijving> inschrijvingen;

    public Toegangscontrole(Supplier<List<Lid>> ledenSupplier, Supplier<List<Inschrijving>> inschrijvingenSupplier) {
        leden = ledenSupplier.get();
        inschrijvingen = inschrijvingenSupplier.get();
    }

    public void printBadges(List<String> bezoekers, Consumer<Map.Entry<Lid, String>> printContents) {
        List<Lid> bezoekersDieLidZijn = new ArrayList<>();
        for (String bezoeker: bezoekers) {
            Optional<Lid> gevondenLid = zoekLid(bezoeker, lid -> lid.getNaam().equals(bezoeker));
            if (gevondenLid.isPresent()) {
                bezoekersDieLidZijn.add(gevondenLid.get());
            }
        }

        Map<Lid, String> bezoekersDieIngeschrevenZijn = new HashMap<>();
        for (Lid lid: bezoekersDieLidZijn) {
            Optional<Map.Entry<Lid, String>> gevondenInschrijving = zoekInschrijving(lid, inschrijving -> inschrijving.getLidnummer().equals(lid.getLidnummer()));
            if (gevondenInschrijving.isPresent()) {
                bezoekersDieIngeschrevenZijn.put(gevondenInschrijving.get().getKey(), gevondenInschrijving.get().getValue());
            }
        }

        for (Map.Entry<Lid, String> entry: bezoekersDieIngeschrevenZijn.entrySet()) {
            printContents.accept(entry);
        }
    }

    private Optional<Map.Entry<Lid, String>> zoekInschrijving(Lid lid, Predicate<Inschrijving> filter) {
        for (Inschrijving inschrijving: inschrijvingen) {
            if (filter.test(inschrijving)) return Optional.of(Map.entry(lid, inschrijving.getRol()));
        }
        return Optional.empty();
    }

    private Optional<Lid> zoekLid(String bezoeker, Predicate<Lid> filter) {
        for (Lid lid: leden) {
            if (filter.test(lid)) return Optional.of(lid);
        }
        return Optional.empty();
    }
}
