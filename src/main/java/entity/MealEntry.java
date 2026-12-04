package entity;

import java.time.LocalDate;

/**
 * Represents an individual food item recorded in a user's food log.
 */
public class MealEntry {

    private final String foodName;
    private final MealType mealType;
    private final double quantity;
    private final String unit;
    private final NutritionInfo nutritionInfo;
    private final LocalDate date;

    /**
     * Creates a new food log entry.
     *
     * @param foodName the name of the food or recipe
     * @param mealType the meal category
     * @param quantity the quantity consumed
     * @param unit the unit of measurement (grams or servings)
     * @param nutritionInfo the nutritional information consumed
     * @param date the date the food was consumed
     */
    public MealEntry(String foodName, MealType mealType,
                     double quantity, String unit,
                     NutritionInfo nutritionInfo, LocalDate date) {

        if (foodName == null || foodName.trim().isEmpty()) {
            throw new IllegalArgumentException("Food name cannot be empty.");
        }

        if (mealType == null || nutritionInfo == null || date == null) {
            throw new IllegalArgumentException("Invalid meal entry.");
        }

        if (quantity <= 0 || !Double.isFinite(quantity)) {
            throw new IllegalArgumentException("Quantity must be positive.");
        }

        if (unit == null || unit.trim().isEmpty()) {
            throw new IllegalArgumentException("Unit cannot be empty.");
        }

        this.foodName = foodName;
        this.mealType = mealType;
        this.quantity = quantity;
        this.unit = unit;
        this.nutritionInfo = nutritionInfo;
        this.date = date;
    }

    public String getFoodName() {
        return foodName;
    }

    public MealType getMealType() {
        return mealType;
    }

    public double getQuantity() {
        return quantity;
    }

    public String getUnit() {
        return unit;
    }

    public NutritionInfo getNutritionInfo() {
        return nutritionInfo;
    }

    public LocalDate getDate() {
        return date;
    }
}