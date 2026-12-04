package use_case.RecipeManager;

import entity.Recipe;
import entity.Ingredient;
import entity.NutritionInfo;
import use_case.recipe_manager.RecipeManagerInputBoundary;
import use_case.recipe_manager.RecipeManagerInputData;
import use_case.recipe_manager.RecipeManagerOutputBoundary;
import use_case.recipe_manager.RecipeManagerOutputData;

import java.util.List;

/**
 * Handles the use cases for managing saved recipes.
 */
public class RecipeManagerInteractor implements RecipeManagerInputBoundary {

    private final RecipeManagerDataAccessInterface recipeDataAccess;
    private final RecipeManagerOutputBoundary presenter;

    /**
     * Creates a new RecipeManagerInteractor.
     *
     * @param recipeDataAccess the data access object
     * @param presenter the presenter used to display results
     */
    public RecipeManagerInteractor(
            RecipeManagerDataAccessInterface recipeDataAccess,
            RecipeManagerOutputBoundary presenter) {

        this.recipeDataAccess = recipeDataAccess;
        this.presenter = presenter;
    }

    /**
     * Executes the requested recipe-management action.
     *
     * @param inputData the input data containing the requested action
     */
    @Override
    public void execute(RecipeManagerInputData inputData) {

        switch (inputData.getAction()) {

            case ADD_RECIPE:
                addRecipe(inputData.getRecipe());
                break;

            case GET_RECIPES:
                getSavedRecipes();
                break;

            case FIND_RECIPE:
                findRecipe(inputData.getRecipeId());
                break;

            case COPY_RECIPE:
                copyRecipe(inputData.getRecipeId());
                break;

            case EDIT_RECIPE:
                editRecipe(
                        inputData.getRecipeId(),
                        inputData.getNewName(),
                        inputData.getInstructions()
                );
                break;

            case ADD_INGREDIENT:
                addIngredient(
                        inputData.getRecipeId(),
                        inputData.getIngredient(),
                        inputData.getQuantity()
                );
                break;

            case REMOVE_INGREDIENT:
                removeIngredient(
                        inputData.getRecipeId(),
                        inputData.getIngredient()
                );
                break;

            case EDIT_INGREDIENT_QUANTITY:
                editIngredientQuantity(
                        inputData.getRecipeId(),
                        inputData.getIngredient(),
                        inputData.getQuantity()
                );
                break;

            case GET_NUTRITION:
                getRecipeNutrition(inputData.getRecipeId());
                break;

            case DELETE_RECIPE:
                deleteRecipe(inputData.getRecipeId());
                break;
        }
    }

    private void addRecipe(Recipe recipe) {
        if (recipe == null) {
            throw new IllegalArgumentException("Recipe cannot be null.");
        }

        recipeDataAccess.save(recipe);

        presenter.present(new RecipeManagerOutputData(
                "Recipe successfully saved.",
                recipe,
                null,
                null
        ));
    }

    private void getSavedRecipes() {
        List<Recipe> recipes = recipeDataAccess.getAll();

        presenter.present(new RecipeManagerOutputData(
                "Retrieved saved recipes.",
                null,
                recipes,
                null
        ));
    }

    private void findRecipe(String recipeId) {
        Recipe recipe = findRecipeById(recipeId);

        presenter.present(new RecipeManagerOutputData(
                "Recipe found.",
                recipe,
                null,
                null
        ));
    }

    private void copyRecipe(String recipeId) {
        Recipe original = findRecipeById(recipeId);

        Recipe copiedRecipe = original.copy();

        recipeDataAccess.save(copiedRecipe);

        presenter.present(new RecipeManagerOutputData(
                "Recipe successfully copied.",
                copiedRecipe,
                null,
                null
        ));
    }

    private void editRecipe(
            String recipeId,
            String newName,
            List<String> newInstructions) {

        Recipe recipe = findRecipeById(recipeId);

        recipe.editName(newName);
        recipe.editInstructions(newInstructions);

        presenter.present(new RecipeManagerOutputData(
                "Recipe successfully updated.",
                recipe,
                null,
                null
        ));
    }

    private void addIngredient(
            String recipeId,
            Ingredient ingredient,
            double quantity) {

        Recipe recipe = findRecipeById(recipeId);

        recipe.addIngredient(ingredient, quantity);

        presenter.present(new RecipeManagerOutputData(
                "Ingredient successfully added.",
                recipe,
                null,
                null
        ));
    }

    private void removeIngredient(
            String recipeId,
            Ingredient ingredient) {

        Recipe recipe = findRecipeById(recipeId);

        recipe.removeIngredient(ingredient);

        presenter.present(new RecipeManagerOutputData(
                "Ingredient successfully removed.",
                recipe,
                null,
                null
        ));
    }

    private void editIngredientQuantity(
            String recipeId,
            Ingredient ingredient,
            double newQuantity) {

        Recipe recipe = findRecipeById(recipeId);

        recipe.editIngredientQuantity(ingredient, newQuantity);

        presenter.present(new RecipeManagerOutputData(
                "Ingredient quantity successfully updated.",
                recipe,
                null,
                null
        ));
    }

    private void getRecipeNutrition(String recipeId) {
        Recipe recipe = findRecipeById(recipeId);

        NutritionInfo nutritionInfo = recipe.calculateNutrition();

        presenter.present(new RecipeManagerOutputData(
                "Nutrition information retrieved.",
                recipe,
                null,
                nutritionInfo
        ));
    }

    private void deleteRecipe(String recipeId) {
        Recipe recipe = findRecipeById(recipeId);

        recipeDataAccess.delete(recipeId);

        presenter.present(new RecipeManagerOutputData(
                "Recipe successfully deleted.",
                recipe,
                null,
                null
        ));
    }

    /**
     * Finds a recipe using its unique ID.
     *
     * @param recipeId the ID of the recipe
     * @return the matching recipe
     */
    private Recipe findRecipeById(String recipeId) {
        Recipe recipe = recipeDataAccess.findById(recipeId);

        if (recipe == null) {
            throw new IllegalArgumentException("Recipe not found.");
        }

        return recipe;
    }
}