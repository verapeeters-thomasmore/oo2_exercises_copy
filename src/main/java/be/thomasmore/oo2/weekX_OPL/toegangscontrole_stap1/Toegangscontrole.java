package be.thomasmore.oo2.weekX_OPL.toegangscontrole_stap1;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class Toegangscontrole {
    private final List<Lid> leden;
    private final List<Inschrijving> inschrijvingen;

    public Toegangscontrole(Supplier<List<Lid>> ledenSupplier, Supplier<List<Inschrijving>> inschrijvingenSupplier) {
        leden = ledenSupplier.get();
        inschrijvingen = inschrijvingenSupplier.get();
    }

    public void printBadges(List<String> bezoekers, Consumer<Map.Entry<Lid, String>> printContents) {
        List<Lid> bezoekersDieLidZijn = bezoekers
                .stream()
                .map(this::zoekLid)
                .filter(Optional::isPresent)
                .map(Optional::get)
                .toList();

        bezoekersDieLidZijn.stream()
                .map(this::zoekInschrijving)
                .filter(Optional::isPresent)
                .map(Optional::get)
                .forEach(printContents);
    }

    private Optional<Map.Entry<Lid, String>> zoekInschrijving(Lid lid) {
        return inschrijvingen.stream()
                .filter(inschrijving -> inschrijving.lidnummer().equals(lid.lidnummer()))
                .findFirst()
                .map(inschrijving -> Map.entry(lid, inschrijving.rol()));
    }

    private Optional<Lid> zoekLid(String bezoeker) {
        return leden.stream()
                .filter(lid -> lid.naam().equals(bezoeker))
                .findFirst();
    }
}
