package be.thomasmore.oo2.week1.generics;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SwapTest {
    @Test
    public void testSwapStrings() {
        String[] arr = new String[]{"a", "b", "c", "d"};
        System.out.println("strings - before swap");
        System.out.println(Arrays.toString(arr));
        swap(arr, 1, 3);
        System.out.println("strings - after swap 1,3");
        System.out.println(Arrays.toString(arr));

        assertEquals("[a, d, c, b]", Arrays.toString(arr));
    }

    @Test
    public void testSwapInts() {
        Integer[] arr = new Integer[]{0, 1, 2, 3, 4, 5};
        System.out.println("Integers - before swap");
        System.out.println(Arrays.toString(arr));
        swap(arr, 1, 3);
        System.out.println("Integers - after swap 1,3");
        System.out.println(Arrays.toString(arr));

        assertEquals("[0, 3, 2, 1, 4, 5]", Arrays.toString(arr));
    }

    public static <T> void swap(T[] array, int index1, int index2) {
        System.out.println("generic swap called");
        T temp = array[index1];
        array[index1] = array[index2];
        array[index2] = temp;
    }

//    public static void swap(String[] array, int index1, int index2) {
//        System.out.println("Strings swap called");;
//        String temp = array[index1];
//        array[index1] = array[index2];
//        array[index2] = temp;
//    }
//
//    public static void swap(Integer[] array, int index1, int index2) {
//        System.out.println("Integer swap called");;
//        Integer temp = array[index1];
//        array[index1] = array[index2];
//        array[index2] = temp;
//    }


}
