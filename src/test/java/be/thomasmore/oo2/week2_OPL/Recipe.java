package be.thomasmore.oo2.week2_OPL;

import java.util.List;

public class Recipe {
    private String name;
    private String type;
    private List<Ingredient> ingredients;
    private List<String> allergens;

    public Recipe(String name, String type, List<Ingredient> ingredients, List<String> allergens) {
        this.name = name;
        this.type = type;
        this.ingredients = ingredients;
        this.allergens = allergens;
    }

    public String print() {
        String result = "===== " + name + " (" + type + ") =====\n";
        result += ingredients.stream()
                .map(ingredient -> "   " + ingredient.toString())
                .collect(java.util.stream.Collectors.joining("\n"));
        return result;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public List<Ingredient> getIngredients() {
        return ingredients;
    }

    public void setIngredients(List<Ingredient> ingredients) {
        this.ingredients = ingredients;
    }

    public List<String> getAllergens() {
        return allergens;
    }

    public void setAllergens(List<String> allergens) {
        this.allergens = allergens;
    }


    @Override
    public String toString() {
        return "Recipe{" +
                "name='" + name + '\'' +
                ", type='" + type + '\'' +
                ", ingredients=" + ingredients +
                ", allergens=" + allergens +
                '}';
    }

}
