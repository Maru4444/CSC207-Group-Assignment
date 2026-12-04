package entity;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * An entity representing a recipe created by a user.
 */
public class Recipe {

    private final String recipeId;
    private String name;
    private List<Ingredient> ingredients;
    private List<Double> quantities;
    private List<String> instructions;

    /**
     * Creates a new Recipe.
     *
     * @param name the name of the recipe
     */
    public Recipe(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Recipe name cannot be empty.");
        }

        this.recipeId = UUID.randomUUID().toString();
        this.name = name;
        this.ingredients = new ArrayList<>();
        this.quantities = new ArrayList<>();
        this.instructions = new ArrayList<>();
    }

    public String getRecipeId() {
        return recipeId;
    }

    public String getName() {
        return name;
    }

    public List<Ingredient> getIngredients() {
        return new ArrayList<>(ingredients);
    }

    public List<Double> getQuantities() {
        return new ArrayList<>(quantities);
    }

    public List<String> getInstructions() {
        return new ArrayList<>(instructions);
    }

    /**
     * Changes the recipe name.
     *
     * @param newName the new recipe name
     */
    public void editName(String newName) {
        if (newName == null || newName.trim().isEmpty()) {
            throw new IllegalArgumentException("Recipe name cannot be empty.");
        }

        this.name = newName;
    }

    /**
     * Adds an ingredient and its quantity to the recipe.
     *
     * @param ingredient the ingredient to add
     * @param quantity the quantity in grams
     */
    public void addIngredient(Ingredient ingredient, double quantity) {
        if (ingredient == null || quantity <= 0) {
            throw new IllegalArgumentException("Invalid ingredient or quantity.");
        }

        ingredients.add(ingredient);
        quantities.add(quantity);
    }

    /**
     * Removes an ingredient from the recipe.
     *
     * @param ingredient the ingredient to remove
     */
    public void removeIngredient(Ingredient ingredient) {
        for (int i = 0; i < ingredients.size(); i++) {
            if (ingredients.get(i).getFdcId().equals(ingredient.getFdcId())) {
                ingredients.remove(i);
                quantities.remove(i);
                return;
            }
        }
    }

    /**
     * Changes the quantity of an existing ingredient.
     *
     * @param ingredient the ingredient to modify
     * @param newQuantity the new quantity in grams
     */
    public void editIngredientQuantity(Ingredient ingredient,
                                       double newQuantity) {
        if (newQuantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive.");
        }

        for (int i = 0; i < ingredients.size(); i++) {
            if (ingredients.get(i).getFdcId().equals(ingredient.getFdcId())) {
                quantities.set(i, newQuantity);
                return;
            }
        }

        throw new IllegalArgumentException("Ingredient not found.");
    }

    /**
     * Replaces the recipe instructions.
     *
     * @param newInstructions the updated instructions
     */
    public void editInstructions(List<String> newInstructions) {
        if (newInstructions == null) {
            throw new IllegalArgumentException("Instructions cannot be null.");
        }

        this.instructions = new ArrayList<>(newInstructions);
    }

    /**
     * Calculates the total nutritional information
     * based on all ingredients and their quantities.
     *
     * @return total nutritional information for the recipe
     */
    public NutritionInfo calculateNutrition() {
        NutritionInfo total = new NutritionInfo(0, 0, 0, 0);

        for (int i = 0; i < ingredients.size(); i++) {
            NutritionInfo nutrition = ingredients.get(i).getNutritionInfo();

            double multiplier = quantities.get(i) / 100.0;

            NutritionInfo adjusted = new NutritionInfo(
                    nutrition.getCalories() * multiplier,
                    nutrition.getProtein() * multiplier,
                    nutrition.getCarbs() * multiplier,
                    nutrition.getFat() * multiplier
            );

            total = total.add(adjusted);
        }

        return total;
    }

    /**
     * Creates an independent copy of this recipe.
     *
     * @return a new recipe with the same ingredients and instructions
     */
    public Recipe copy() {
        Recipe newRecipe = new Recipe("Copy of " + this.name);

        newRecipe.ingredients = new ArrayList<>(this.ingredients);
        newRecipe.quantities = new ArrayList<>(this.quantities);
        newRecipe.instructions = new ArrayList<>(this.instructions);

        return newRecipe;
    }
}