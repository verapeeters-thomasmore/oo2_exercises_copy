package be.thomasmore.oo2.weekX_OPL.toegangscontrole_stap3;

import java.util.List;

import static be.thomasmore.oo2.utilities.FileUtils.readAllLinesFromResource;
import static be.thomasmore.oo2.utilities.FileUtils.readAndMapCSV;

public class ToegangscontroleClient {
    public static void main(String[] args) {
        Toegangscontrole toegangscontrole = new Toegangscontrole(
                () -> readAndMapCSV("week1/ledenlijst.csv", parts -> new Lid(parts[0], parts[1])),
                () -> readAndMapCSV("week1/inschrijvingen.csv", parts -> new Inschrijving(parts[0], parts[1]))
        );

        List<String> bezoekers;

        bezoekers = readAllLinesFromResource("week1/bezoekers.txt");

        toegangscontrole.printBadges(bezoekers, entry -> {
            String lidNummer = entry.getKey().getLidnummer();
            String naam = entry.getKey().getNaam();
            String rol = entry.getValue();
            System.out.println(lidNummer + ": " + naam + " (" + rol + ")");
        });
    }
}
