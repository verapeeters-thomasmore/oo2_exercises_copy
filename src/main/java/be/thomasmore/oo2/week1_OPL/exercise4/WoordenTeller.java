package be.thomasmore.oo2.week1_OPL.exercise4;

import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class WoordenTeller {
    public static void main(String[] args) {
        WoordenTeller wt = new WoordenTeller();
        System.out.println(wt.tel("Java is de taal van de programmeur en Java is leuk"));
    }

    private int tel(String zin) {
        System.out.println(zin);
        String[] woorden = zin.split(" ");
        Set<String> uniekeWoorden = new HashSet<>();
        Collections.addAll(uniekeWoorden, woorden);
        return uniekeWoorden.size();
    }
}
