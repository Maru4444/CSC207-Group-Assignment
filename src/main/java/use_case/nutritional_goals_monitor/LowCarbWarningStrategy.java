package use_case.nutritional_goals_monitor;

import entity.NutritionGoals;

/**
 * Strategy enforcing low-carb / ketogenic dietary guidelines (at least 1,200 kcal and at most 50g
 * carbs).
 */
public class LowCarbWarningStrategy implements GoalWarningStrategy {
  private static final double MIN_SAFE_CALORIES = 1200.0;
  private static final double MAX_KETO_CARBS = 50.0;
  private static final double MIN_KETO_FATS = 50.0;

  @Override
  public String evaluateWarning(NutritionGoals goals) {
    if (goals.getTargetCalories() >= 0 && goals.getTargetCalories() < MIN_SAFE_CALORIES) {
      return "Warning: Daily calorie target is below 1,200 kcal.";
    }
    if (goals.getTargetCarbs() > MAX_KETO_CARBS) {
      return "Warning: Low-carb / Keto mode recommends 50g or less of daily carbs.";
    }
    if (goals.getTargetFat() >= 0 && goals.getTargetFat() < MIN_KETO_FATS) {
      return "Low-carb / Keto mode recommends 50g or more of daily fats.";
    }
    return null;
  }
}
