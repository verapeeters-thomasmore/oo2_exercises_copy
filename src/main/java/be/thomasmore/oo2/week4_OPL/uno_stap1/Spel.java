package be.thomasmore.oo2.week4_OPL.uno_stap1;

import java.util.List;

public class Spel {
    private static final int KAARTEN_PER_SPELER = 7;

    private final List<Speler> spelers;
    private final KaartenDek kaartenDek;
    private Speler huidigeSpeler;
    private int richting = 1;
    private int spelerIndex = 0;

    public Spel(List<Speler> spelers, KaartenDek kaartenDek) {
        this.spelers = spelers;
        this.kaartenDek = kaartenDek;
    }

    public void start() {
        deelKaarten();

        spelerIndex = 0;
        huidigeSpeler = spelers.get(spelerIndex);

        while (!spelerIsUitgespeeld()) {
            UNOKaart unoKaart = huidigeSpeler.volgendeKaart(kaartenDek);
            switch (unoKaart) {
                case BLAUW_SKIP, GEEL_SKIP, ROOD_SKIP, GROEN_SKIP -> skip();
                case BLAUW_DRAAI, GEEL_DRAAI, ROOD_DRAAI, GROEN_DRAAI -> draaiRichting();
                case BLAUW_PLUS2, GEEL_PLUS2, ROOD_PLUS2, GROEN_PLUS2 -> plus2();
                case null, default -> {}
            }
            skip();
        }
    }

    private void plus2() {
        skip();
        huidigeSpeler.neemKaart(kaartenDek);
    }

    private void draaiRichting() {
        richting = -richting;
    }

    private void skip() {
        spelerIndex = spelerIndex + richting;
        if (spelerIndex >= spelers.size()) {
            spelerIndex = 0;
        } else if (spelerIndex < 0) {
            spelerIndex = spelers.size()-1;
        }
        huidigeSpeler = spelers.get(spelerIndex);
    }

    private boolean spelerIsUitgespeeld() {
        return spelers.stream().anyMatch(Speler::isUitgespeeld);
    }

    private void deelKaarten() {
        for (int i = 0; i< KAARTEN_PER_SPELER; i++) {
            spelers.forEach(speler -> speler.neemKaart(kaartenDek));
        }

        kaartenDek.legKaart(kaartenDek.volgendeKaart());
    }
}
