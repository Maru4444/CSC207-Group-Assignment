package use_case.nutritional_goals_monitor;

import entity.NutritionGoals;

/** The High protein warning strategy. Has minimum safe calories and minimum protein suggestions. */
public class HighProteinWarningStrategy implements GoalWarningStrategy {

  private static final double MIN_SAFE_CALORIES = 1500.0;
  private static final double MIN_PROTEIN = 100.0;

  @Override
  public String evaluateWarning(NutritionGoals goals) {
    if (goals.getTargetCalories() >= 0 && goals.getTargetCalories() < MIN_SAFE_CALORIES) {
      return "Warning: High-protein mode recommends at least 1,200 kcal.";
    }
    if (goals.getTargetProtein() >= 0 && goals.getTargetProtein() < MIN_PROTEIN) {
      return "Warning: High-protein mode recommends at least 100g protein.";
    }
    return null;
  }
}
