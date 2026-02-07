package be.thomasmore.oo2.week1_OPL.toegangscontrole;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static be.thomasmore.oo2.utilities.FileUtils.readAndMapCSV;

public class Toegangscontrole {
    private final List<Lid> leden;
    private final List<Inschrijving> inschrijvingen;

    public Toegangscontrole() {
        leden = readAndMapCSV("week1/ledenlijst.csv", parts -> new Lid(parts[0], parts[1]));
        inschrijvingen = readAndMapCSV("week1/inschrijvingen.csv", parts -> new Inschrijving(parts[0], parts[1]));
    }

    public void printBadges(List<String> bezoekers) {
        List<Lid> bezoekersDieLidZijn = new ArrayList<>();
        for (String bezoeker: bezoekers) {
            for (Lid lid: leden) {
                if (lid.getNaam().equals(bezoeker))
                    bezoekersDieLidZijn.add(lid);
            }
        }

        Map<Lid, String> bezoekersDieIngeschrevenZijn = new HashMap<>();
        for (Lid lid: bezoekersDieLidZijn) {
            for (Inschrijving inschrijving: inschrijvingen) {
                if (inschrijving.getLidnummer().equals(lid.getLidnummer())) {
                    bezoekersDieIngeschrevenZijn.put(lid, inschrijving.getRol());
                }
            }
        }

        for (Lid lid : bezoekersDieIngeschrevenZijn.keySet()) {
            String lidNummer = lid.getLidnummer();
            String naam = lid.getNaam();
            String rol = bezoekersDieIngeschrevenZijn.get(lid);
            System.out.println(lidNummer + ": " + naam + " (" + rol + ")");
        }
    }

}
