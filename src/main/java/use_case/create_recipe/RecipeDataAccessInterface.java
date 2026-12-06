package use_case.create_recipe;

import entity.Recipe;

/**
 * The Data Access Interface for saving user-created recipes.
 */
public interface RecipeDataAccessInterface {

    /**
     * Saves a recipe for a user.
     *
     * @param username the username of the recipe owner
     * @param recipe the recipe to be saved
     */
    void saveRecipe(String username, Recipe recipe);
}
