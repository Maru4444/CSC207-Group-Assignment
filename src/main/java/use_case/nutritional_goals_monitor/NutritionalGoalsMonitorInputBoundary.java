package use_case.nutritional_goals_monitor;

/**
 * Input Boundary for actions which are related to monitoring nutritional goals
 */
public interface NutritionalGoalsMonitorInputBoundary {
  /**
   * Saves updated nutritional goals and recalculates daily progress.
   *
   * @param inputData the input data
   */
  void execute(NutritionalGoalsMonitorInputData inputData);

  /**
   * Loads the user's saved nutritional goals and today's intake progress.
   *
   * @param username the active user's username
   */
  void loadProgress(String username);
}
