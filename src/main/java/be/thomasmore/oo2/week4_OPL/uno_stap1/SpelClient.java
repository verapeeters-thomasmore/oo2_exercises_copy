package be.thomasmore.oo2.week4_OPL.uno_stap1;

import be.thomasmore.oo2.utilities.FileUtils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SpelClient {
    public static void main(String[] args) {
        Map<String, Integer> finaleScores = FileUtils.readAllLinesFromResource("week4/uno.txt")
                .stream()
                .map(SpelClient::mapLijnNaarKaartenDek)
                .map(SpelClient::speelSpel)
                .collect(
                        () -> new HashMap<>(Map.of("Speler 1", 0, "Speler 2", 0, "Speler 3", 0, "Speler 4", 0)), // Setup
                        (scores, spelers) -> {
                            for (Speler speler : spelers)
                                scores.compute(speler.getNaam(), (naam, vorigeScore) -> vorigeScore + speler.totaleWaarde());
                }, (_, _) -> {
                });

        System.out.println("Eindscores:");
        System.out.println("-----------");
        finaleScores.entrySet().stream()
                .sorted(Map.Entry.comparingByValue())
                .forEach(entry -> System.out.println(entry.getKey() + " heeft " + entry.getValue() + " punten."));
    }

    private static List<Speler> speelSpel(KaartenDek kaartenDek) {
        System.out.println("Nieuw spel");
        System.out.println("----------");

        List<Speler> spelers = List.of(
                new Speler("Speler 1"),
                new Speler("Speler 2"),
                new Speler("Speler 3"),
                new Speler("Speler 4")
        );

        new Spel(spelers, kaartenDek).start();
        spelers.forEach(speler -> {
            System.out.println(speler.getNaam() + " heeft " + speler.totaleWaarde() + " punten.");
        });
        System.out.println();
        return spelers;
    }

    private static KaartenDek mapLijnNaarKaartenDek(String lijn) {
        ArrayList<UNOKaart> kaarten = new ArrayList<>();

        for (String code: lijn.split(" "))
            kaarten.add(UNOKaart.fromCode(code));

        return new KaartenDek(kaarten);
    }
}
