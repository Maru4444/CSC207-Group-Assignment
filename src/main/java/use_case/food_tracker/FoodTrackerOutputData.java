package use_case.food_tracker;

import entity.MealEntry;
import entity.NutritionInfo;

import java.util.List;

/**
 * Stores the information returned by the Food Tracker use case.
 */
public class FoodTrackerOutputData {

    private final List<MealEntry> entries;
    private final NutritionInfo dailyNutrition;

    public FoodTrackerOutputData(List<MealEntry> entries,
                                 NutritionInfo dailyNutrition) {
        this.entries = entries;
        this.dailyNutrition = dailyNutrition;
    }

    public List<MealEntry> getEntries() {
        return entries;
    }

    public NutritionInfo getDailyNutrition() {
        return dailyNutrition;
    }
}