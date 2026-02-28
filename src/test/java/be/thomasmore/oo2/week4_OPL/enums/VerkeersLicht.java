package be.thomasmore.oo2.week4_OPL.enums;

public enum VerkeersLicht {
    ROOD(30), GEEL(5), GROEN(30);
    private int duurSeconden;

    VerkeersLicht(int duurSeconden) {
        this.duurSeconden = duurSeconden;
    }

    public int getDuurSeconden() {
        return duurSeconden;
    }
}
