package use_case.create_recipe;

import entity.Ingredient;
import java.util.List;

/**
 * The Data Access Interface for searching foods
 * and retrieving their nutritional information.
 */
public interface FoodDataAccessInterface {

    /**
     * Searches for foods matching the given query.
     *
     * @param query the food name or search term
     * @return a list of matching ingredients
     */
    List<Ingredient> searchFoods(String query);

    /**
     * Retrieves a food using its USDA FoodData Central ID.
     *
     * @param fdcId the USDA FoodData Central ID
     * @return the ingredient corresponding to the given FDC ID
     */
    Ingredient getFoodById(String fdcId);
}
