package use_case.nutritional_goals_monitor;

import entity.NutritionGoals;
import entity.NutritionInfo;

/** Output Data for the Nutritional Goals Monitor Use Case. */
public class NutritionalGoalsMonitorOutputData {
  private final NutritionGoals goals;
  private final NutritionInfo consumed;
  private final NutritionInfo remaining;
  private final String warningMessage;

  /**
   * Constructs the Output Data for the Nutritional Goals Monitor Use Case.
   *
   * @param goals the goal nutrients
   * @param consumed the amount consumed
   * @param remaining remaining nutrients left from goal amount
   * @param warningMessage the goal mode
   */
  public NutritionalGoalsMonitorOutputData(
      NutritionGoals goals,
      NutritionInfo consumed,
      NutritionInfo remaining,
      String warningMessage) {
    this.goals = goals;
    this.consumed = consumed;
    this.remaining = remaining;
    this.warningMessage = warningMessage;
  }

  public NutritionGoals getGoals() {
    return goals;
  }

  public NutritionInfo getConsumed() {
    return consumed;
  }

  public NutritionInfo getRemaining() {
    return remaining;
  }

  public String getWarningMessage() {
    return warningMessage;
  }
}
