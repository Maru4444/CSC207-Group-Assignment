package use_case.food_tracker;

/**
 * Output boundary for the Food Tracker use case.
 */
public interface FoodTrackerOutputBoundary {

    void prepareSuccessView(FoodTrackerOutputData outputData);

    void prepareFailView(String errorMessage);
}