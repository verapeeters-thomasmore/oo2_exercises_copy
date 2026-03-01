package be.thomasmore.oo2.week4_OPL.uno_stap1;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class KaartenDek {
    private final Queue<UNOKaart> kaarten = new LinkedList<>();

    public KaartenDek(List<UNOKaart> cards) {
        kaarten.addAll(cards);
    }

    public UNOKaart neemKaart() {
        return kaarten.remove();
    }
}
