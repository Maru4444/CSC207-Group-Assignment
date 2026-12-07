package use_case.nutritional_goals_monitor;

import entity.NutritionGoals;

/** Strategy interface for evaluating nutritional goals and generating health warnings. */
public interface GoalWarningStrategy {
  /**
   * Evaluate which warning to use based on which goal mode is used.
   *
   * @param goals the goal mode
   */
  String evaluateWarning(NutritionGoals goals);
}
