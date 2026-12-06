package use_case.nutritional_goals_monitor;

import entity.NutritionGoals;

/**
 * Strategy interface for evaluating nutritional goals and generating health warnings.
 */
public interface GoalWarningStrategy {
  String evaluateWarning(NutritionGoals goals);
}
