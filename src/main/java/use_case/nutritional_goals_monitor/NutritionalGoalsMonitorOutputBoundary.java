package use_case.nutritional_goals_monitor;

/** The output boundary for the Nutritional Goals Monitor Use Case. */
public interface NutritionalGoalsMonitorOutputBoundary {

  /**
   * Prepares the success view for the Nutritional Goals Monitor Use Case.
   *
   * @param outputData the output data
   */
  void prepareSuccessView(NutritionalGoalsMonitorOutputData outputData);

  /**
   * Prepares the failure view for the Nutritional Goals Monitor Use Case.
   *
   * @param errorMessage the explanation of the failure
   */
  void prepareFailView(String errorMessage);
}
