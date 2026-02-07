package be.thomasmore.oo2.week1_OPL.equals_and_hashcode;

import java.util.Objects;

public class Punt {
    private int x;
    private int y;

    public Punt(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Punt punt = (Punt) o;
        return x == punt.x && y == punt.y;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }
}
