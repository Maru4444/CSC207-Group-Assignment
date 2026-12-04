package use_case.recipe_manager;

import entity.Recipe;
import entity.NutritionInfo;

import java.util.List;

/**
 * Stores the output data returned by recipe management.
 */
public class RecipeManagerOutputData {

    private final String message;
    private final Recipe recipe;
    private final List<Recipe> recipes;
    private final NutritionInfo nutritionInfo;

    public RecipeManagerOutputData(
            String message,
            Recipe recipe,
            List<Recipe> recipes,
            NutritionInfo nutritionInfo) {

        this.message = message;
        this.recipe = recipe;
        this.recipes = recipes;
        this.nutritionInfo = nutritionInfo;
    }

    public String getMessage() {
        return message;
    }

    public Recipe getRecipe() {
        return recipe;
    }

    public List<Recipe> getRecipes() {
        return recipes;
    }

    public NutritionInfo getNutritionInfo() {
        return nutritionInfo;
    }
}
