
package interface_adapters.food_tracker;

import use_case.food_tracker.FoodTrackerOutputBoundary;
import use_case.food_tracker.FoodTrackerOutputData;

/**
 * Presenter for the Food Tracker use case.
 */
public class FoodTrackerPresenter implements FoodTrackerOutputBoundary {

    private final FoodTrackerViewModel viewModel;

    public FoodTrackerPresenter(FoodTrackerViewModel viewModel) {
        this.viewModel = viewModel;
    }

    @Override
    public void prepareSuccessView(FoodTrackerOutputData outputData) {

        FoodTrackerState state = viewModel.getState();

        state.setEntries(outputData.getEntries());

        state.setConsumedCalories(
                outputData.getDailyNutrition().getCalories());

        state.setConsumedProtein(
                outputData.getDailyNutrition().getProtein());

        state.setConsumedCarbs(
                outputData.getDailyNutrition().getCarbs());

        state.setConsumedFat(
                outputData.getDailyNutrition().getFat());

        state.setErrorMessage(null);

        viewModel.setState(state);
        viewModel.firePropertyChanged();
    }

    @Override
    public void prepareFailView(String errorMessage) {

        FoodTrackerState state = viewModel.getState();

        state.setErrorMessage(errorMessage);

        viewModel.setState(state);
        viewModel.firePropertyChanged();
    }
}