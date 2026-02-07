package be.thomasmore.oo2.week1_OPL.toegangscontrole;

import java.util.List;

import static be.thomasmore.oo2.utilities.FileUtils.readAllLinesFromResource;

public class ToegangscontroleClient {
    public static void main(String[] args) {
        Toegangscontrole toegangscontrole = new Toegangscontrole();

        List<String> bezoekers;
        bezoekers = readAllLinesFromResource("week1/bezoekers.txt");

        toegangscontrole.printBadges(bezoekers);
    }
}
