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

    public boolean isUitgespeeld() {
        return kaarten.isEmpty();
    }

    public UNOKaart volgendeKaart(KaartenDek kaartenDek) {
        UNOKaart laatsteKaart = kaartenDek.getLaatstAfgelegdeKaart();

        List<UNOKaart> geldigeKaarten = new ArrayList<>(kaarten.stream().filter(kaart -> kaart.isGeldigOp(laatsteKaart)).toList());
        if (geldigeKaarten.isEmpty()) {
            neemKaart(kaartenDek);
            return null;
        }

        geldigeKaarten.sort((kaart1, kaart2) -> kaart2.getWaarde() - kaart1.getWaarde());

        UNOKaart volgendeKaart = geldigeKaarten.getFirst();
        kaartenDek.legKaart(volgendeKaart);
        kaarten.remove(volgendeKaart);
        return volgendeKaart;
    }
}
