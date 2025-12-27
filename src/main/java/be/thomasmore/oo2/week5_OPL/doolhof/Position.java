package be.thomasmore.oo2.week5_OPL.doolhof;

// Record voor een onveranderlijke (immutable) toestand
record Position(int x, int y, boolean hitWall) {
    public boolean isInvalid() {
        return hitWall;
    }
}
