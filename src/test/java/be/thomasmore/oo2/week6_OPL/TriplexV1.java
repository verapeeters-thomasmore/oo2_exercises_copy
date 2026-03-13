package be.thomasmore.oo2.week6_OPL;

public class TriplexV1<T> {
    private T item1 = null;
    private T item2 = null;
    private T item3 = null;

    public T getItem1() {
        return item1;
    }

    public void setItem1(T item1) {
        this.item1 = item1;
    }

    public T getItem2() {
        return item2;
    }

    public void setItem2(T item2) {
        this.item2 = item2;
    }

    public T getItem3() {
        return item3;
    }

    public void setItem3(T item3) {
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
