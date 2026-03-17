package be.thomasmore.oo2.week6_OPL;

import java.util.Optional;

public class TriplexV3<T,U,V> {
    private T item1 = null;
    private U item2 = null;
    private V item3 = null;

    public Optional<T> getItem1() {
        return Optional.ofNullable(item1);
    }

    public void setItem1(T item1) {
        this.item1 = item1;
    }

    public Optional<U> getItem2() {
        return Optional.ofNullable(item2);
    }

    public void setItem2(U item2) {
        this.item2 = item2;
    }

    public Optional<V> getItem3() {
        return Optional.ofNullable(item3);
    }

    public void setItem3(V item3) {
        this.item3 = item3;
    }

    public int numberOfItems() {
        int count = 0;
        if (item1 != null) count++;
        if (item2 != null) count++;
        if (item3 != null) count++;
        return count;
    }
}
