package be.thomasmore.oo2.week1.toegangscontrole;

import java.util.List;

import static be.thomasmore.oo2.utilities.FileUtils.readAndMapCSV;

public class Toegangscontrole {
    private final List<Lid> leden;
    private final List<Inschrijving> inschrijvingen;

    public Toegangscontrole() {
        leden = readAndMapCSV("week1/ledenlijst.csv", parts -> new Lid(parts[0], parts[1]));
        inschrijvingen = readAndMapCSV("week1/inschrijvingen.csv", parts -> new Inschrijving(parts[0], parts[1]));
    }

    public void printBadges(List<String> bezoekers) {
    }

}
