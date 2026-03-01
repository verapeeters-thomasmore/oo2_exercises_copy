package be.thomasmore.oo2.week4_OPL.uno_stap1;

import be.thomasmore.oo2.utilities.FileUtils;

import java.util.ArrayList;
import java.util.List;

public class SpelClient {
    public static void main(String[] args) {
        FileUtils.readAllLinesFromResource("week4/uno.txt")
                .stream()
                .map(SpelClient::mapLijnNaarKaartenDek)
                .forEach(SpelClient::speelSpel);
    }

    static List<Speler> speelSpel(KaartenDek kaartenDek) {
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

    static KaartenDek mapLijnNaarKaartenDek(String lijn) {
        ArrayList<UNOKaart> kaarten = new ArrayList<>();

        for (String code : lijn.split(" "))
            kaarten.add(UNOKaart.fromCode(code));

        return new KaartenDek(kaarten);
    }
}
