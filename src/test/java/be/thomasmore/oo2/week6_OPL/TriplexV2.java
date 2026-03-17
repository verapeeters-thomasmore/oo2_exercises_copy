package be.thomasmore.oo2.week6_OPL;

public class TriplexV2<T,U,V> {
    private T item1 = null;
    private U item2 = null;
    private V item3 = null;

    public T getItem1() {
        return item1;
    }

    public void setItem1(T item1) {
        this.item1 = item1;
    }

    public U getItem2() {
        return item2;
    }

    public void setItem2(U item2) {
        this.item2 = item2;
    }

    public V getItem3() {
        return item3;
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
