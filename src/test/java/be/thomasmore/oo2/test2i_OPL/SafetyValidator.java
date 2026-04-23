package be.thomasmore.oo2.test2i_OPL;

public interface SafetyValidator<T> {
    boolean isAllowed(T item);
}
