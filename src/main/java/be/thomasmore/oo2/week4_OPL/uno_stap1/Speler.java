package be.thomasmore.oo2.week4_OPL.uno_stap1;

import java.util.ArrayList;
import java.util.List;

public class Speler {
    private final String naam;
    private final List<UNOKaart> kaarten = new ArrayList<>();

    public Speler(String naam) {
        this.naam = naam;
    }

    public String getNaam() {
        return naam;
    }

    public int getAantalKaarten() {
        return kaarten.size();
    }

    public UNOKaart showKaart(int index) {
        return kaarten.get(index);
    }

    public int totaleWaarde() {
        return kaarten.stream().map(UNOKaart::getWaarde).reduce(Integer::sum).orElse(0);
    }

    public void neemKaart(KaartenDek kaartenDek) {
        kaarten.add(kaartenDek.neemKaart());
    }
}
