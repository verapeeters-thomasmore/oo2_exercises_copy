package be.thomasmore.oo2.week4_OPL.enums;

public enum JackpotNiveau {
    BRONS(10, "Bruin"), ZILVER(25, "Grijs"), GOUD(50, "Geel");

    private int minimaleInzet;
    private String kleur;

    JackpotNiveau(int minimaleInzet, String kleur) {
        this.minimaleInzet = minimaleInzet;
        this.kleur = kleur;
    }

    public String getKleur() {
        return kleur;
    }

    public int getMinimaleInzet() {
        return minimaleInzet;
    }
}
