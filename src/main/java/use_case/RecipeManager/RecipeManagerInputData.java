package use_case.recipe_manager;

import entity.Recipe;
import entity.Ingredient;

import java.util.List;

/**
 * Stores the input data required for recipe management.
 */
public class RecipeManagerInputData {

    public enum Action {
        ADD_RECIPE,
        GET_RECIPES,
        FIND_RECIPE,
        COPY_RECIPE,
        EDIT_RECIPE,
        ADD_INGREDIENT,
        REMOVE_INGREDIENT,
        EDIT_INGREDIENT_QUANTITY,
        GET_NUTRITION,
        DELETE_RECIPE
    }

    private final Action action;
    private final String recipeId;
    private final Recipe recipe;
    private final String newName;
    private final List<String> instructions;
    private final Ingredient ingredient;
    private final double quantity;

    public RecipeManagerInputData(
            Action action,
            String recipeId,
            Recipe recipe,
            String newName,
            List<String> instructions,
            Ingredient ingredient,
            double quantity) {

        this.action = action;
        this.recipeId = recipeId;
        this.recipe = recipe;
        this.newName = newName;
        this.instructions = instructions;
        this.ingredient = ingredient;
        this.quantity = quantity;
    }

    public Action getAction() {
        return action;
    }

    public String getRecipeId() {
        return recipeId;
    }

    public Recipe getRecipe() {
        return recipe;
    }

    public String getNewName() {
        return newName;
    }

    public List<String> getInstructions() {
        return instructions;
    }

    public Ingredient getIngredient() {
        return ingredient;
    }

    public double getQuantity() {
        return quantity;
    }
}