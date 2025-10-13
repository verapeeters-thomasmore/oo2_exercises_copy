package be.thomasmore.oo2.week1.generics;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class GenericsTest {

    // Generic method
    public <T> void swap(T[] array, int i, int j) {
        T temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }

    // Generic method with a constraint on the type of the elements in the array
    public <T extends Number> double average(T[] array) {
        if (array.length == 0) {
            throw new IllegalArgumentException("Array cannot be empty");
        }
        double sum = 0;
        for (T element : array) {
            sum += element.doubleValue();
        }
        return sum / array.length;
    }

    @Test
    public void testSwapInteger() {
        Integer[] array = {1, 2, 3};
        swap(array, 0, 2);
        assertEquals(3, array[0]);
        assertEquals(2, array[1]);
        assertEquals(1, array[2]);
    }

    @Test
    public void testSwapString() {
        String[] array = {"One", "Two", "Three"};
        swap(array, 0, 2);
        assertEquals("Three", array[0]);
        assertEquals("Two", array[1]);
        assertEquals("One", array[2]);
    }

    @Test
    public void testAverage() {
        Integer[] intArray = {1, 2, 3, 4, 5};
        Double[] doubleArray = {1.0, 2.0, 3.0, 4.0, 5.0};
        String[] stringArray = {"1.0", "2.0", "3.0", "4.0", "5.0"};

        assertEquals(3, average(intArray));
        assertEquals(3.0, average(doubleArray));
        // assertEquals(3.0, average(stringArray)); Compiler error: String does not extend Number
    }
}
