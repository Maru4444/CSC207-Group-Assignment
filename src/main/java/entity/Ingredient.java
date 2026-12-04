/**
 * Note from Anisha - remove after:
 * may want to connect this to NutritionInfo (as in have an object such as NutritionInfo nutritionPer100g something like that
 * ay also want to add a scale method in NutritionInfo? for multiply the nutrition amount, I won't do this in the case another solution is found
 */
package entity;

/**
 * An entity representing an individual food ingredient.
 */
public class Ingredient {

    private final String name;
    private final String fdcId;
    private final NutritionInfo nutritionInfo;

    /**
     * Creates a new Ingredient.
     *
     * @param name the name of the ingredient
     * @param fdcId the USDA FoodData Central ID
     * @param nutritionInfo nutritional information per 100 grams
     */
    public Ingredient(String name, String fdcId,
                      NutritionInfo nutritionInfo) {
        this.name = name;
        this.fdcId = fdcId;
        this.nutritionInfo = nutritionInfo;
    }

    public String getName() {
        return name;
    }

    public String getFdcId() {
        return fdcId;
    }

    public NutritionInfo getNutritionInfo() {
        return nutritionInfo;
    }
}