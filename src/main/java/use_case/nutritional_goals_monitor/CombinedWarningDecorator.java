package use_case.nutritional_goals_monitor;

import entity.NutritionGoals;

/**
 * Decorator Pattern: wraps an existing GoalWarningStrategy to layer an additional dietary rule on
 * top at runtime without subclass explosion.
 */
public class CombinedWarningDecorator implements GoalWarningStrategy {
  private final GoalWarningStrategy wrappedStrategy;
  private final GoalWarningStrategy additionalRule;

  /**
   * Construct the decorator.
   *
   * @param wrappedStrategy the first strategy
   * @param additionalRule additional strategy
   */
  public CombinedWarningDecorator(
      GoalWarningStrategy wrappedStrategy, GoalWarningStrategy additionalRule) {
    this.wrappedStrategy = wrappedStrategy;
    this.additionalRule = additionalRule;
  }

  @Override
  public String evaluateWarning(NutritionGoals goals) {
    String primaryWarning = wrappedStrategy.evaluateWarning(goals);
    String secondaryWarning = additionalRule.evaluateWarning(goals);

    if (primaryWarning != null && secondaryWarning != null) {
      return primaryWarning + " | " + secondaryWarning;
    }
    return primaryWarning != null ? primaryWarning : secondaryWarning;
  }
}
