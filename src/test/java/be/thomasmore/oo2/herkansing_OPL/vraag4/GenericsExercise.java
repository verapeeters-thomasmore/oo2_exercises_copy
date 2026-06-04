package be.thomasmore.oo2.herkansing_OPL.vraag4;

import java.util.List;

public class GenericsExercise {
    public <T> void verwerkLijst(List<T> getallen) {
        // Logica voor getallen
    }

    public static void main(String[] args) {
        GenericsExercise demo = new GenericsExercise();
        demo.verwerkLijst(List.of(1, 2, 3));
        demo.verwerkLijst(List.of("a", "b", "c"));
    }
}
