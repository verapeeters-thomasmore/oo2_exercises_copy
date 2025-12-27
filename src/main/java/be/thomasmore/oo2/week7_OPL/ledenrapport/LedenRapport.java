package be.thomasmore.oo2.week7_OPL.ledenrapport;

import be.thomasmore.oo2.utilities.Duplex;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class LedenRapport {
    public List<LidEvent> genereerRapport(int jaartal, List<Lid> ledenVorigJaar, List<Lid> ledenHuidigJaar) {
        List<LidEvent> rapport = new ArrayList<>();

        rapport.addAll(ledenVorigJaar.stream()
                .filter(lid -> !ledenHuidigJaar.contains(lid))
                .map(lid -> new LidEvent(jaartal, lid, null, LidEventType.UITGESCHREVEN))
                .toList()
        );

        rapport.addAll(ledenHuidigJaar.stream()
                .filter(lid -> !ledenVorigJaar.contains(lid))
                .map(lid -> new LidEvent(jaartal, null, lid, LidEventType.NIEUW))
                .toList()
        );

        rapport.addAll(ledenHuidigJaar.stream()
                .map(lid -> zoekLid(lid, ledenVorigJaar))
                .filter(Optional::isPresent)
                .map(Optional::get)
                .filter(this::lidIsVerhuisd)
                .map(lid -> new LidEvent(jaartal, lid.first(), lid.second(), LidEventType.VERHUISD))
                .toList()
        );

        return rapport;
    }

    private boolean lidIsVerhuisd(Duplex<Lid, Lid> lidDuplex) {
        return !lidDuplex.first().address().equals(lidDuplex.second().address());
    }

    private Optional<Duplex<Lid, Lid>> zoekLid(Lid lid, List<Lid> leden) {
        return leden.stream().filter(lid::equals).map(gevondenLid -> new Duplex<>(lid, gevondenLid)).findFirst();
    }

}
