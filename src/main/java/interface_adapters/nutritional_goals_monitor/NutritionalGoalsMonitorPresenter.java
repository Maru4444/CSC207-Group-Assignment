package interface_adapters.nutritional_goals_monitor;

import use_case.nutritional_goals_monitor.NutritionalGoalsMonitorOutputBoundary;
import use_case.nutritional_goals_monitor.NutritionalGoalsMonitorOutputData;

/** The Presenter for the Nutritional Goals Monitor Case. */
public class NutritionalGoalsMonitorPresenter implements NutritionalGoalsMonitorOutputBoundary {

  private final NutritionalGoalsMonitorViewModel viewModel;

  /**
   * Construct the Presenter for the Nutritional Goals Monitor Case.
   *
   * @param viewModel for the nutritional goals monitor use case
   */
  public NutritionalGoalsMonitorPresenter(NutritionalGoalsMonitorViewModel viewModel) {
    this.viewModel = viewModel;
  }

  @Override
  public void prepareSuccessView(NutritionalGoalsMonitorOutputData outputData) {
    NutritionalGoalsMonitorState state = viewModel.getState();
    state.setTargetCalories(outputData.getGoals().getTargetCalories());
    state.setTargetProtein(outputData.getGoals().getTargetProtein());
    state.setTargetCarbs(outputData.getGoals().getTargetCarbs());
    state.setTargetFat(outputData.getGoals().getTargetFat());

    state.setConsumedCalories(outputData.getConsumed().getCalories());
    state.setConsumedProtein(outputData.getConsumed().getProtein());
    state.setConsumedCarbs(outputData.getConsumed().getCarbs());
    state.setConsumedFat(outputData.getConsumed().getFat());

    state.setRemainingCalories(outputData.getRemaining().getCalories());
    state.setRemainingProtein(outputData.getRemaining().getProtein());
    state.setRemainingCarbs(outputData.getRemaining().getCarbs());
    state.setRemainingFat(outputData.getRemaining().getFat());

    state.setErrorMessage(null);
    state.setWarningMessage(outputData.getWarningMessage());
    viewModel.setState(state);
    viewModel.firePropertyChanged();
  }

  @Override
  public void prepareFailView(String errorMessage) {
    NutritionalGoalsMonitorState state = viewModel.getState();
    state.setErrorMessage(errorMessage);
    state.setWarningMessage(null);
    viewModel.setState(state);
    viewModel.firePropertyChanged();
  }
}
