package use_case.nutritional_goals_monitor;

import entity.NutritionGoals;

public class HighProteinWarningStrategy implements GoalWarningStrategy {
  @Override
  public String evaluateWarning(NutritionGoals goals) {
    if (goals.getTargetCalories() >= 0 && goals.getTargetCalories() < 1500.0) {
      return "Warning: High-protein mode recommends at least 1,500 kcal.";
    }
    if (goals.getTargetProtein() >= 0 && goals.getTargetProtein() < 100.0) {
      return "Warning: High-protein mode recommends at least 100g protein.";
    }
    return null;
  }
}
