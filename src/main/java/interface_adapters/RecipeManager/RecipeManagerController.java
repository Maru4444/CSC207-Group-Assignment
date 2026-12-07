package interface_adapters.RecipeManager;

import entity.Recipe;
import entity.Ingredient;

import use_case.RecipeManager.RecipeManagerInputBoundary;
import use_case.RecipeManager.RecipeManagerInputData;

import java.util.List;

/** Controller for the Recipe Manager use case. */
public class RecipeManagerController {

  private final RecipeManagerInputBoundary interactor;

  /**
   * Constructor for Controller for the Recipe Manager use case.
   *
   * @param interactor for the Recipe Manager use case
   */
  public RecipeManagerController(RecipeManagerInputBoundary interactor) {
    this.interactor = interactor;
  }

  /**
   * Add recipe to input data.
   *
   * @param recipe has a Recipe entity
   */
  public void addRecipe(Recipe recipe) {
    interactor.execute(
        new RecipeManagerInputData(
            RecipeManagerInputData.Action.ADD_RECIPE, null, recipe, null, null, null, 0, 0));
  }

  /** Grab the saved recipes from input. */
  public void getSavedRecipes() {
    interactor.execute(
        new RecipeManagerInputData(
            RecipeManagerInputData.Action.GET_RECIPES, null, null, null, null, null, 0, 0));
  }

  /**
   * find recipe user is looking for.
   *
   * @param recipeId ID of the recipe
   */
  public void findRecipe(String recipeId) {
    interactor.execute(
        new RecipeManagerInputData(
            RecipeManagerInputData.Action.FIND_RECIPE, recipeId, null, null, null, null, 0, 0));
  }

  /**
   * Copy a recipe.
   *
   * @param recipeId ID of the recipe.
   */
  public void copyRecipe(String recipeId) {
    interactor.execute(
        new RecipeManagerInputData(
            RecipeManagerInputData.Action.COPY_RECIPE, recipeId, null, null, null, null, 0, 0));
  }

  /**
   * Edit a recipe.
   *
   * @param instructions edit the recipe instructions.
   * @param newName give a new name to recipe
   * @param recipeId get recipe ID
   */
  public void editRecipe(String recipeId, String newName, List<String> instructions) {

    interactor.execute(
        new RecipeManagerInputData(
            RecipeManagerInputData.Action.EDIT_RECIPE,
            recipeId,
            null,
            newName,
            instructions,
            null,
            0,
            0));
  }

  /**
   * Add an ingredient to a recipe.
   *
   * @param ingredient the ingredient you want to add
   * @param quantity the amount of the ingredient
   * @param recipeId the ID of the recipe
   */
  public void addIngredient(String recipeId, Ingredient ingredient, double quantity) {

    interactor.execute(
        new RecipeManagerInputData(
            RecipeManagerInputData.Action.ADD_INGREDIENT,
            recipeId,
            null,
            null,
            null,
            ingredient,
            quantity,
            0));
  }

  /**
   * remove an ingredient from a recipe.
   *
   * @param ingredient the ingredient to be removed
   * @param recipeId the ID of the recipe
   */
  public void removeIngredient(String recipeId, Ingredient ingredient) {

    interactor.execute(
        new RecipeManagerInputData(
            RecipeManagerInputData.Action.REMOVE_INGREDIENT,
            recipeId,
            null,
            null,
            null,
            ingredient,
            0,
            0));
  }

  /**
   * edit the quantity of the ingredient.
   *
   * @param ingredient the ingredient of the recipe
   * @param newQuantity changed quantity
   * @param recipeId the ID of the recipe
   */
  public void editIngredientQuantity(String recipeId, Ingredient ingredient, double newQuantity) {

    interactor.execute(
        new RecipeManagerInputData(
            RecipeManagerInputData.Action.EDIT_INGREDIENT_QUANTITY,
            recipeId,
            null,
            null,
            null,
            ingredient,
            newQuantity,
            0));
  }

  /**
   * Edit the serving size of the recipe.
   *
   * @param recipeId the ID of the recipe
   * @param servingSize the new serving size of the recipe
   */
  public void editServingSize(String recipeId, int servingSize) {
    interactor.execute(
        new RecipeManagerInputData(
            RecipeManagerInputData.Action.EDIT_SERVING_SIZE,
            recipeId,
            null,
            null,
            null,
            null,
            0,
            servingSize));
  }

  /**
   * Get the serving size.
   *
   * @param recipeId the ID of the recipe to get
   */
  public void getServingSize(String recipeId) {
    interactor.execute(
        new RecipeManagerInputData(
            RecipeManagerInputData.Action.GET_SERVING_SIZE,
            recipeId,
            null,
            null,
            null,
            null,
            0,
            0));
  }

  /**
   * get the nutrition information of a recipe.
   *
   * @param recipeId ID of recipe to get
   */
  public void getRecipeNutrition(String recipeId) {
    interactor.execute(
        new RecipeManagerInputData(
            RecipeManagerInputData.Action.GET_NUTRITION, recipeId, null, null, null, null, 0, 0));
  }

  /**
   * Get nutrition per serving of a recipe.
   *
   * @param recipeId the ID of the recipe
   */
  public void getNutritionPerServing(String recipeId) {
    interactor.execute(
        new RecipeManagerInputData(
            RecipeManagerInputData.Action.GET_NUTRITION_PER_SERVING,
            recipeId,
            null,
            null,
            null,
            null,
            0,
            0));
  }

  /**
   * Delete the recipe.
   *
   * @param recipeId the recipe ID to be deleted
   */
  public void deleteRecipe(String recipeId) {
    interactor.execute(
        new RecipeManagerInputData(
            RecipeManagerInputData.Action.DELETE_RECIPE, recipeId, null, null, null, null, 0, 0));
  }
}
