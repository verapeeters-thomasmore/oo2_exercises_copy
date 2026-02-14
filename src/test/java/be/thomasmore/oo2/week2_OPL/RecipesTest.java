package be.thomasmore.oo2.week2_OPL;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import static be.thomasmore.oo2.utilities.FileUtils.readAndMapCSV;
import static java.util.Comparator.comparing;
import static org.junit.jupiter.api.Assertions.assertEquals;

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
    public void allRecipes() {
        recipesFromCsv.forEach(System.out::println);

        assertEquals(35, recipesFromCsv.size());
        assertEquals("Spaghetti Bolognese", recipesFromCsv.get(0).getName());
        assertEquals("Italiaans", recipesFromCsv.get(0).getType());
        assertEquals("[500.0 g pasta, 300.0 g gehakt, 500.0 ml tomatensaus, 1.0 stuks ui]", recipesFromCsv.get(0).getIngredients().toString());
        assertEquals("[gluten]", recipesFromCsv.get(0).getAllergens().toString());
        assertEquals("Sushi Schotel", recipesFromCsv.get(1).getName());
        assertEquals("Japans", recipesFromCsv.get(1).getType());
        assertEquals("[300.0 g rijst, 200.0 g verse vis, 5.0 vellen zeewier, 50.0 ml sojasaus]", recipesFromCsv.get(1).getIngredients().toString());
        assertEquals("[vis, soja]", recipesFromCsv.get(1).getAllergens().toString());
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
    public void recipesWithoutAnyAllergens() {
        List<String> result = recipesFromCsv.stream()
                .filter(recipe -> recipe.getAllergens().contains("geen"))
                .map(Recipe::getName)
                .toList();

        assertEquals(5, result.size());
        assertEquals("[Kip Curry, Goulash, Ratatouille, Gazpacho, Groene Curry]", result.toString());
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
    public void allergensWithGroupedRecipes() {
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

    @Test
    public void ingredients() {
        List<Ingredient> result = recipesFromCsv.stream()
                .flatMap(recipe -> recipe.getIngredients().stream())
                .sorted(comparing(Ingredient::getName))
                .toList();

        result.stream().forEach(System.out::println);

        assertEquals(152, result.size());
        assertEquals("300.0 g aardappelen", result.get(0).toString());
        assertEquals("500.0 g aardappelpuree", result.get(4).toString());
        assertEquals("2.0 stuks aubergine", result.get(5).toString());
    }

    @Test
    public void ingredientNames() {
        List<String> result = recipesFromCsv.stream()
                .flatMap(recipe -> recipe.getIngredients().stream())
                .map(ingredient -> ingredient.getName())
                .distinct()
                .sorted()
                .toList();

        result.stream().forEach(System.out::println);

        assertEquals(95, result.size());
        assertEquals("aardappelen", result.get(0).toString());
        assertEquals("aardappelpuree", result.get(1).toString());
        assertEquals("aubergine", result.get(2).toString());
        assertEquals("bakpoeder", result.get(3).toString());
    }

    @Test
    public void ingredientNamesWithRecipes() {
        List<String> result = recipesFromCsv.stream()
                .flatMap(recipe -> recipe.getIngredients().stream())
                .map(Ingredient::getName)
                .distinct()
                .sorted()
                .map(ingredientName -> ingredientName + ": " +
                        recipesFromCsv.stream()
                                .filter(recipe -> recipe.getIngredients()
                                        .stream()
                                        .anyMatch(ingredient -> ingredient.getName().equals(ingredientName)))
                                .map(Recipe::getName)
                                .collect(Collectors.joining(", "))
                )
                .toList();

        result.stream().forEach(System.out::println);

        assertEquals(95, result.size());
        assertEquals("aardappelen: Fish and Chips, Goulash, Moussaka, Samosa", result.get(0).toString());
        assertEquals("aardappelpuree: Shepherd's Pie", result.get(1).toString());
        assertEquals("aubergine: Moussaka, Ratatouille", result.get(2).toString());
        assertEquals("bakpoeder: Pannenkoeken", result.get(3).toString());
    }

    @Test
    public void ingredientNamesWithNumberOfRecipes() {
        List<String> result = recipesFromCsv.stream()
                .flatMap(recipe -> recipe.getIngredients().stream())
                .map(Ingredient::getName)
                .distinct()
                .sorted()
                .map(ingredientName -> ingredientName + ": " +
                        recipesFromCsv.stream()
                                .filter(recipe -> recipe.getIngredients()
                                        .stream()
                                        .anyMatch(ingredient -> ingredient.getName().equals(ingredientName)))
                                .count()
                )
                .toList();

        result.stream().forEach(System.out::println);

        assertEquals(95, result.size());
        assertEquals("aardappelen: 4", result.get(0).toString());
        assertEquals("aardappelpuree: 1", result.get(1).toString());
        assertEquals("aubergine: 2", result.get(2).toString());
        assertEquals("bakpoeder: 1", result.get(3).toString());
    }

    @Test
    public void ingredientNamesSortedOnNumberOfRecipes() {
        List<IngredientWithRecipes> result = recipesFromCsv.stream()
                .flatMap(recipe -> recipe.getIngredients().stream())
                .map(Ingredient::getName)
                .distinct()
                .map(ingredientName -> new IngredientWithRecipes(
                        ingredientName,
                        recipesFromCsv.stream()
                                .filter(recipe -> recipe.getIngredients()
                                        .stream()
                                        .anyMatch(ingredient -> ingredient.getName().equals(ingredientName)))
                                .toList())
                )
                .sorted((ingLeft, ingrRight) -> Integer.compare(ingrRight.getRecipes().size(), ingLeft.getRecipes().size()))
                .toList();

        List<String> resultStrings = result.stream()
                .map(ingredientWithRecipes -> ingredientWithRecipes.getIngredient() + ": " +
                        ingredientWithRecipes.getRecipes().stream()
                                .map(Recipe::getName)
                                .collect(Collectors.joining(", ")))
                .toList();

        resultStrings.stream().forEach(System.out::println);


        assertEquals(95, result.size());
        assertEquals(95, resultStrings.size());
        assertEquals("kip: Kip Curry, Paella, Biryani, Kip Paprikash, Quesadilla, Groene Curry", resultStrings.get(0));
        assertEquals("kaas: Tacos, Rundvleesburger, Lasagne, Burrito, Quesadilla", resultStrings.get(1));
        assertEquals("rijst: Sushi Schotel, Kip Curry, Paella, Burrito", resultStrings.get(2));
        assertEquals("garnalen: Pad Thai, Dim Sum, Tom Yum Soep, Tempura", resultStrings.get(3));
    }

}
