package interface_adapter.nutritional_goals_monitor;

import use_case.nutritional_goals_monitor.NutritionalGoalsMonitorInputBoundary;
import use_case.nutritional_goals_monitor.NutritionalGoalsMonitorInputData;

public class NutritionalGoalsMonitorController {
  private final NutritionalGoalsMonitorInputBoundary interactor;

  public NutritionalGoalsMonitorController(NutritionalGoalsMonitorInputBoundary interactor) {
    this.interactor = interactor;
  }

  public void execute(String username, String caloriesText, String proteinText,
                      String carbsText, String fatText) {
    try {
      double calories = Double.parseDouble(caloriesText);
      double protein = Double.parseDouble(proteinText);
      double carbs = Double.parseDouble(carbsText);
      double fat = Double.parseDouble(fatText);

      NutritionalGoalsMonitorInputData inputData = new NutritionalGoalsMonitorInputData(
          username, calories, protein, carbs, fat
      );
      interactor.execute(inputData);
    } catch (NumberFormatException e) {
      // Optionally pass parse error via Presenter or handle in View
      interactor.execute(new NutritionalGoalsMonitorInputData(username, -1, 0, 0, 0));
    }
  }

  public void loadProgress(String username) {
    interactor.loadProgress(username);
  }
}
