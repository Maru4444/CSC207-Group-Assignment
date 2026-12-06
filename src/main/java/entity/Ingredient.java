package entity;

/**
 * Represents an ingredient that can be added to a recipe.
 */
public class Ingredient {

    private final String name;
    private final String fdcId;
    private final NutritionInfo nutritionPer100g;

    /**
     * Creates a new Ingredient object
     *
     * @param fdcId the USDA FoodData Central ID
     * @param name the name of the ingredient
     * @param nutritionPer100g nutritional information per 100g
     */
    public Ingredient(String name, String fdcId, NutritionInfo nutritionPer100g) {

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Ingredient must have a name.");
        }
        if (fdcId == null || fdcId.isBlank()) {
            throw new IllegalArgumentException("Food ID cannot be empty.");
        }
        if (nutritionPer100g == null) {
            throw new IllegalArgumentException("Nutrition information must be given.");
        }

        this.name = name;
        this.fdcId = fdcId;
        this.nutritionPer100g = nutritionPer100g;
    }

    public String getName() {
        return name;
    }
    public String getFdcId() {
        return fdcId;
    }
    public NutritionInfo getNutritionPer100g() {
        return nutritionPer100g;
    }
}
