package use_case.nutritional_goals_monitor;

import entity.NutritionGoals;
import entity.NutritionInfo;

/**
 * The Nutritional Goals Monitor Interactor.
 */
public class NutritionalGoalsMonitorInteractor implements NutritionalGoalsMonitorInputBoundary {
  private final NutritionalGoalsMonitorDataAccessInterface dataAccess;
  private final NutritionalGoalsMonitorOutputBoundary presenter;
  private GoalWarningStrategy warningStrategy = new StandardHealthWarningStrategy();

  public NutritionalGoalsMonitorInteractor(NutritionalGoalsMonitorDataAccessInterface dataAccess,
                            NutritionalGoalsMonitorOutputBoundary presenter) {
    this.dataAccess = dataAccess;
    this.presenter = presenter;
  }

  @Override
  public void execute(NutritionalGoalsMonitorInputData inputData) {
    if (inputData.getCalories() < 0 || inputData.getProtein() < 0
        || inputData.getCarbs() < 0 || inputData.getFat() < 0) {
      presenter.prepareFailView("Nutritional goals cannot be negative.");
      return;
    }

    if (inputData.getWarningStrategy() != null) {
      this.warningStrategy = inputData.getWarningStrategy();
    }

    NutritionGoals goals = new NutritionGoals(
        inputData.getCalories(),
        inputData.getProtein(),
        inputData.getCarbs(),
        inputData.getFat()
    );
    dataAccess.saveGoals(inputData.getUsername(), goals);
    buildAndPresentProgress(inputData.getUsername(), goals);
  }

  @Override
  public void loadProgress(String username) {
    NutritionGoals goals = dataAccess.getGoals(username);
    buildAndPresentProgress(username, goals);
  }

  private void buildAndPresentProgress(String username, NutritionGoals goals) {
    NutritionInfo consumed = dataAccess.getTodayConsumed(username);
    NutritionInfo remaining = new NutritionInfo(
        goals.getTargetCalories() - consumed.getCalories(),
        goals.getTargetProtein() - consumed.getProtein(),
        goals.getTargetCarbs() - consumed.getCarbs(),
        goals.getTargetFat() - consumed.getFat()
    );
    String warningMessage = warningStrategy.evaluateWarning(goals);
    presenter.prepareSuccessView(new NutritionalGoalsMonitorOutputData(goals, consumed, remaining, warningMessage));
  }

  /*
  private String buildWarningMessage(NutritionGoals goals) {
    if (goals.getTargetCalories() >= 0 && goals.getTargetCalories() < MIN_SAFE_CALORIES) {
      return "Warning: Daily calorie target is below 1,200 kcal. Ensure your targets meet basic nutritional needs.";
    }
    if (goals.getTargetProtein() >= 0 && goals.getTargetProtein() < MIN_SAFE_PROTEIN) {
      return "Warning: Daily protein target is below 30g.";
    }
    return null;
  }
*/
}
