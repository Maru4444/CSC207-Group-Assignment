
package interface_adapters.RecipeManager;

import entity.Recipe;
import entity.Ingredient;

import use_case.RecipeManager.RecipeManagerInputBoundary;
import use_case.RecipeManager.RecipeManagerInputData;

import java.util.List;

/**
 * Controller for the Recipe Manager use case.
 */
public class RecipeManagerController {

    private final RecipeManagerInputBoundary interactor;

    public RecipeManagerController(RecipeManagerInputBoundary interactor) {
        this.interactor = interactor;
    }

    public void addRecipe(Recipe recipe) {
        interactor.execute(new RecipeManagerInputData(
                RecipeManagerInputData.Action.ADD_RECIPE,
                null, recipe, null, null, null, 0, 0
        ));
    }

    public void getSavedRecipes() {
        interactor.execute(new RecipeManagerInputData(
                RecipeManagerInputData.Action.GET_RECIPES,
                null, null, null, null, null, 0, 0
        ));
    }

    public void findRecipe(String recipeId) {
        interactor.execute(new RecipeManagerInputData(
                RecipeManagerInputData.Action.FIND_RECIPE,
                recipeId, null, null, null, null, 0, 0
        ));
    }

    public void copyRecipe(String recipeId) {
        interactor.execute(new RecipeManagerInputData(
                RecipeManagerInputData.Action.COPY_RECIPE,
                recipeId, null, null, null, null, 0, 0
        ));
    }

    public void editRecipe(
            String recipeId,
            String newName,
            List<String> instructions) {

        interactor.execute(new RecipeManagerInputData(
                RecipeManagerInputData.Action.EDIT_RECIPE,
                recipeId, null, newName, instructions, null, 0, 0
        ));
    }

    public void addIngredient(
            String recipeId,
            Ingredient ingredient,
            double quantity) {

        interactor.execute(new RecipeManagerInputData(
                RecipeManagerInputData.Action.ADD_INGREDIENT,
                recipeId, null, null, null, ingredient, quantity, 0
        ));
    }

    public void removeIngredient(
            String recipeId,
            Ingredient ingredient) {

        interactor.execute(new RecipeManagerInputData(
                RecipeManagerInputData.Action.REMOVE_INGREDIENT,
                recipeId, null, null, null, ingredient, 0, 0
        ));
    }

    public void editIngredientQuantity(
            String recipeId,
            Ingredient ingredient,
            double newQuantity) {

        interactor.execute(new RecipeManagerInputData(
                RecipeManagerInputData.Action.EDIT_INGREDIENT_QUANTITY,
                recipeId, null, null, null, ingredient, newQuantity, 0
        ));
    }

    public void editServingSize(String recipeId, int servingSize) {
        interactor.execute(new RecipeManagerInputData(
                RecipeManagerInputData.Action.EDIT_SERVING_SIZE,
                recipeId, null, null, null, null, 0, servingSize
        ));
    }

    public void getServingSize(String recipeId) {
        interactor.execute(new RecipeManagerInputData(
                RecipeManagerInputData.Action.GET_SERVING_SIZE,
                recipeId, null, null, null, null, 0, 0
        ));
    }

    public void getRecipeNutrition(String recipeId) {
        interactor.execute(new RecipeManagerInputData(
                RecipeManagerInputData.Action.GET_NUTRITION,
                recipeId, null, null, null, null, 0, 0
        ));
    }

    public void getNutritionPerServing(String recipeId) {
        interactor.execute(new RecipeManagerInputData(
                RecipeManagerInputData.Action.GET_NUTRITION_PER_SERVING,
                recipeId, null, null, null, null, 0, 0
        ));
    }

    public void deleteRecipe(String recipeId) {
        interactor.execute(new RecipeManagerInputData(
                RecipeManagerInputData.Action.DELETE_RECIPE,
                recipeId, null, null, null, null, 0, 0
        ));
    }
}
