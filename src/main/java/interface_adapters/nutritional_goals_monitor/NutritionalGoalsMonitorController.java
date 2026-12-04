package interface_adapters.nutritional_goals_monitor;

import use_case.nutritional_goals_monitor.NutritionalGoalsMonitorInputBoundary;
import use_case.nutritional_goals_monitor.NutritionalGoalsMonitorInputData;

/**
 * Controller for the Nutritional Goals Monitor Use Case.
 */
public class NutritionalGoalsMonitorController {
  private final NutritionalGoalsMonitorInputBoundary interactor;

  public NutritionalGoalsMonitorController(NutritionalGoalsMonitorInputBoundary interactor) {
    this.interactor = interactor;
  }

  /**
   * Executes the Nutritional Goals Monitor Use Case to save updated targets.
   *
   * @param username     the active user's username
   * @param caloriesText the target daily calories entered by the user
   * @param proteinText  the target daily protein (g) entered by the user
   * @param carbsText    the target daily carbohydrates (g) entered by the user
   * @param fatText      the target daily fat (g) entered by the user
   */
  public void execute(String username, String caloriesText, String proteinText,
                      String carbsText, String fatText) {
    try {
      double calories = Double.parseDouble(caloriesText.trim());
      double protein = Double.parseDouble(proteinText.trim());
      double carbs = Double.parseDouble(carbsText.trim());
      double fat = Double.parseDouble(fatText.trim());

      NutritionalGoalsMonitorInputData inputData = new NutritionalGoalsMonitorInputData(
          username, calories, protein, carbs, fat
      );
      interactor.execute(inputData);
    } catch (NumberFormatException e) {
      // trigger the Interactor's invalid-input fail view
      interactor.execute(new NutritionalGoalsMonitorInputData(username, -1, 0, 0, 0));
    }
  }

  // connect to current daily progress
  public void loadProgress(String username) {
    interactor.loadProgress(username);
  }
}
