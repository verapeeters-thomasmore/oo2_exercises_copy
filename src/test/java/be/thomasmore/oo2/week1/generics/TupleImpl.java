package be.thomasmore.oo2.week1.generics;

public class TupleImpl<T, U> implements Tuple<T, U> {
    private final T first;
    private final U second;

    public TupleImpl(T first, U second) {
        this.first = first;
        this.second = second;
    }

    @Override
    public T getFirst() {
        return first;
    }

    @Override
    public U getSecond() {
        return second;
    }
}
