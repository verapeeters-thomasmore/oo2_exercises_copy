package be.thomasmore.oo2.week4_OPL.uno_stap2;

import java.util.List;

public class Spel {
    private static final int KAARTEN_PER_SPELER = 7;

    private final List<Speler> spelers;
    private final KaartenDek kaartenDek;

    public Spel(List<Speler> spelers, KaartenDek kaartenDek) {
        this.spelers = spelers;
        this.kaartenDek = kaartenDek;
    }

    public void start() {
        deelKaarten();
    }

    private void deelKaarten() {
        for (int i = 0; i< KAARTEN_PER_SPELER; i++) {
            spelers.forEach(speler -> speler.neemKaart(kaartenDek));
        }
    }
}
