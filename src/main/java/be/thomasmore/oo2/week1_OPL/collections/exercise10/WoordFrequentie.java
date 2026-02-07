package be.thomasmore.oo2.week1_OPL.collections.exercise10;

import java.util.HashMap;
import java.util.Map;

//een alternatieve oplossing van dezelfde oefening vind je in test week1_OPL/collections/MapTest.java
public class WoordFrequentie {
    public static void main(String[] args) {
        WoordFrequentie wf = new WoordFrequentie();
        wf.printWoordfrequentie("Java is de taal van de programmeur en Java is leuk");
        wf.printWoordfrequentie("Java© is:\tDE taal van de Programmeur...\n EN Java is leuk!!!");
    }

    public void printWoordfrequentie(String zin) {
        System.out.println("----------");
        System.out.println(zin);
        String[] woorden = zin.replaceAll("[^a-zA-Z\\s]", "").toLowerCase().split("\\s+");
        Map<String, Integer> frequenties = new HashMap<>();

        for (String woord : woorden) {
            frequenties.put(woord, frequenties.getOrDefault(woord, 0) + 1);
        }

        System.out.println(frequenties);
    }

}
