package use_case.create_recipe;

import entity.Ingredient;
import java.util.List;

/**
 * The Input Boundary for the Create Recipe use case.
 */
public interface CreateRecipeInputBoundary {

    void execute(CreateRecipeInputData inputData);

    /**
     * Searches for foods matching the provided query.
     *
     * @param query the food name or search term
     */
    void searchFoods(String query);

    /**
     * Retrieves the nutritional information for a selected food.
     *
     * @param fdcId the USDA FoodData Central ID of the selected food
     */
    void selectFood(String fdcId);

    /**
     * Calculates nutrition for the current ingredients without saving.
     *
     * @param ingredients the selected ingredients
     * @param quantities the quantity of each ingredient in grams
     * @param servingSize the number of servings
     */
    void previewNutrition(List<Ingredient> ingredients,
                          List<Double> quantities,
                          int servingSize);
}
