package be.thomasmore.oo2.week2_OPL;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertEquals;

import static be.thomasmore.oo2.utilities.FileUtils.readAndMapCSV;

public class RecipesTest {
    private List<Recipe> recipesFromCsv;

    public RecipesTest() {
        recipesFromCsv = readAndMapCSV("week2/recipes.csv", this::mapToRecipe);
    }

    private Recipe mapToRecipe(String[] parts) {
        String name = parts[0];
        String type = parts[1];
        String ingredientsString = parts[2].substring(1, parts[2].length() - 1); // Remove []
        List<Ingredient> ingredients = Arrays.stream(ingredientsString.split(","))
                .map(s -> {
                    String[] ingredientParts = s.trim().split(" ", 3);
                    return new Ingredient(ingredientParts[2], Double.parseDouble(ingredientParts[0]), ingredientParts[1]);
                })
                .collect(Collectors.toList());
        String allergensString = parts[3].substring(1, parts[3].length() - 1); // Remove []
        List<String> allergens = Arrays.stream(allergensString.split(","))
                .map(String::trim)
                .collect(Collectors.toList());
        return new Recipe(name, type, ingredients, allergens);
    }

    @Test
    public void printRecipes() {
        recipesFromCsv.forEach(System.out::println);
    }

    @Test
    public void recipesIndiaas() {
        String result = recipesFromCsv.stream()
                .filter(recipe -> recipe.getType().equals("Indiaas"))
                .map(recipe -> "--- " + recipe.getName() + " ---")
                .collect(Collectors.joining("\n"));
        assertEquals("--- Kip Curry ---\n" +
                "--- Biryani ---\n" +
                "--- Samosa ---", result);
    }

    @Test
    public void recipesWithAllergenSesam() {
        String result = recipesFromCsv.stream()
                .filter(recipe -> recipe.getAllergens().contains("sesam"))
                .map(Recipe::getName)
                .collect(Collectors.joining(", "));
        assertEquals("Falafel Wrap, Hummus Schotel", result);
    }

    @Test
    public void recipesWithsIngredientAardappelen() {
        String result = recipesFromCsv.stream()
                .filter(recipe -> recipe.getIngredients().stream()
                        .anyMatch(ingredient -> ingredient.getName().equals("aardappelen")))
                .map(Recipe::getName)
                .collect(Collectors.joining(", "));
        assertEquals("Fish and Chips, Goulash, Moussaka, Samosa", result);
    }

    @Test
    public void recipesWithsIngredientAardappelenOrEieren() {
        String result = recipesFromCsv.stream()
                .filter(recipe -> recipe.getIngredients().stream()
                        .anyMatch(ingredient -> ingredient.getName().equals("aardappelen") || ingredient.getName().equals("eieren")))
                .map(Recipe::getName)
                .collect(Collectors.joining(", "));
        assertEquals("Fish and Chips, Goulash, Moussaka, Pannenkoeken, Samosa, Crêpes", result);
    }

    @Test
    public void recipesWithsIngredientChampignonsPrint() {
        List<String> result = recipesFromCsv.stream()
                .filter(recipe -> recipe.getIngredients().stream()
                        .anyMatch(ingredient -> ingredient.getName().equals("champignons")))
                .map(Recipe::print)
                .toList();

        result.stream().forEach(System.out::println);

        assertEquals(3, result.size());
        assertEquals("===== Tom Yum Soep (Thais) =====\n" +
                "   150.0 g garnalen\n" +
                "   2.0 stengels citroengras\n" +
                "   100.0 g champignons\n" +
                "   2.0 stuks chilipeper", result.get(0));
    }

    @Test
    public void allergens() {
        List<String> result = recipesFromCsv.stream()
                .flatMap(recipe -> recipe.getAllergens().stream())
                .distinct()
                .sorted()
                .toList();

        System.out.println(result);

        assertEquals(9, result.size());
        assertEquals("[eieren, geen, gluten, pinda's, schaaldieren, sesam, soja, vis, zuivel]", result.toString());
    }

    @Test
    public void allergensWithRecipes() {
        List<String> result = recipesFromCsv.stream()
                .flatMap(recipe -> recipe.getAllergens().stream())
                .distinct()
                .sorted()
                .map(allergen -> allergen + ": "
                        + recipesFromCsv.stream()
                        .filter(recipe -> recipe.getAllergens().contains(allergen))
                        .map(Recipe::getName)
                        .collect(Collectors.joining(", "))
                )
                .toList();

        result.stream().forEach(System.out::println);

        assertEquals(9, result.size());
        assertEquals("eieren: Caesar Salade, Pad Thai, Ramen, Fish and Chips, Pannenkoeken, Crêpes", result.get(0));
        assertEquals("geen: Kip Curry, Goulash, Ratatouille, Gazpacho, Groene Curry", result.get(1));
        assertEquals("pinda's: Pad Thai", result.get(3));
    }

    //TODO
    @Test
    public void ingredients() {
        List<Ingredient> result = recipesFromCsv.stream()
                .flatMap(recipe -> recipe.getIngredients().stream())
                .toList();

        result.stream().forEach(System.out::println);

//        assertEquals(3, recipesFromCsv.size());
    }

}
