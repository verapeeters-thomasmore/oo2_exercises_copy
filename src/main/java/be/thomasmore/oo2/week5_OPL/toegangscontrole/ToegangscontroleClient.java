package be.thomasmore.oo2.week5_OPL.toegangscontrole;

import java.util.List;

import static be.thomasmore.oo2.utilities.FileUtils.readAllLinesFromResource;
import static be.thomasmore.oo2.utilities.FileUtils.readAndMapCSV;

public class ToegangscontroleClient {
    public static void main(String[] args) {
        Toegangscontrole toegangscontrole = new Toegangscontrole(
                () -> readAndMapCSV("week2/ledenlijst.csv", parts -> new Lid(parts[0], parts[1])),
                () -> readAndMapCSV("week2/inschrijvingen.csv", parts -> new Inschrijving(parts[0], parts[1]))
        );

        List<String> bezoekers;

        bezoekers = readAllLinesFromResource("week2/bezoekers.txt");

        toegangscontrole.printBadges(bezoekers, entry -> {
            String lidNummer = entry.getKey().lidnummer();
            String naam = entry.getKey().naam();
            String rol = entry.getValue();
            System.out.println(lidNummer + ": " + naam + " (" + rol + ")");
        });
    }
}
