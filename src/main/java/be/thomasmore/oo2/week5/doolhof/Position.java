package be.thomasmore.oo2.week5.doolhof;

// Record voor een onveranderlijke (immutable) toestand
record Position(int x, int y, boolean hitWall) {
    public boolean isInvalid() {
        return hitWall;
    }
}
