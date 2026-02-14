package be.thomasmore.oo2.week2_OPL;

import java.util.List;

public class IngredientWithRecipes {
    private String ingredient;
    private List<Recipe> recipes;

    public IngredientWithRecipes(String ingredient, List<Recipe> recipes) {
        this.ingredient = ingredient;
        this.recipes = recipes;
    }

    public String getIngredient() {
        return ingredient;
    }

    public void setIngredient(String ingredient) {
        this.ingredient = ingredient;
    }

    public List<Recipe> getRecipes() {
        return recipes;
    }

    public void setRecipes(List<Recipe> recipes) {
        this.recipes = recipes;
    }
}
