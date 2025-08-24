package main;

import java.util.List;

public class IngredientResponse {

    public List<Ingredient> ingredients;

    public IngredientResponse() {
    }

    public IngredientResponse(List<Ingredient> ingredients) {
        this.ingredients = ingredients;
    }

    public List<Ingredient> getIngredients() {
        return ingredients;
    }

    public void setIngredients(List<Ingredient> ingredients) {
        this.ingredients = ingredients;
    }
}
