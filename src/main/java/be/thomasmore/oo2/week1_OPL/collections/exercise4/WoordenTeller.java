package be.thomasmore.oo2.week1_OPL.collections.exercise4;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class WoordenTeller {
    public static void main(String[] args) {
        WoordenTeller wt = new WoordenTeller();
        System.out.println(wt.tel("Java is de taal van de programmeur en Java is leuk"));
        wt.printUniekeWoorden("Java is de taal van de programmeur en Java is leuk");
        wt.printUniekeWoordenAlfabetisch("Java is de taal van de programmeur en Java is leuk");
    }

    public int tel(String zin) {
        System.out.println(zin);
        String[] woorden = zin.split(" ");
        Set<String> uniekeWoorden = new HashSet<>();
        Collections.addAll(uniekeWoorden, woorden);
        return uniekeWoorden.size();
    }

    public void printUniekeWoorden(String zin) {
        System.out.println(zin);
        String[] woorden = zin.split(" ");
        Set<String> uniekeWoorden = new HashSet<>();
        Collections.addAll(uniekeWoorden, woorden);
        System.out.println(uniekeWoorden);
    }

    public void printUniekeWoordenAlfabetisch(String zin) {
        System.out.println(zin);
        String[] woorden = zin.split(" ");
        Set<String> uniekeWoorden = new TreeSet<>(String::compareTo);
        Collections.addAll(uniekeWoorden, woorden);
        System.out.println(uniekeWoorden);
    }
}
