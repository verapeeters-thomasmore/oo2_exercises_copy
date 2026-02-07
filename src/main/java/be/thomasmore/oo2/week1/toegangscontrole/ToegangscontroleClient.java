package be.thomasmore.oo2.week1.toegangscontrole;

import java.util.Collections;
import java.util.List;

public class ToegangscontroleClient {
    public static void main(String[] args) {
        Toegangscontrole toegangscontrole = new Toegangscontrole();

        List<String> bezoekers = Collections.emptyList();

        toegangscontrole.printBadges(bezoekers);
    }
}
