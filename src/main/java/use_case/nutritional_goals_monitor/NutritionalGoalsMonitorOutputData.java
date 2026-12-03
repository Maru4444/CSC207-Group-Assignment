package use_case.nutritional_goals_monitor;

import entity.NutritionGoals;
import entity.NutritionInfo;

/**
 * Output Data for the Nutritional Goals Monitor Use Case
 */
public class NutritionalGoalsMonitorOutputData {
  private final NutritionGoals goals;
  private final NutritionInfo consumed;
  private final NutritionInfo remaining;

  public NutritionalGoalsMonitorOutputData(NutritionGoals goals, NutritionInfo consumed,
                            NutritionInfo remaining) {
    this.goals = goals;
    this.consumed = consumed;
    this.remaining = remaining;
  }

  public NutritionGoals getGoals() { return goals; }
  public NutritionInfo getConsumed() { return consumed; }
  public NutritionInfo getRemaining() { return remaining; }
}
