package use_case.food_tracker;

import java.time.LocalDate;

/**
 * Input boundary for the Food Tracker use case.
 */
public interface FoodTrackerInputBoundary {

    /**
     * Logs a food item for the user.
     */
    void execute(FoodTrackerInputData inputData);

    /**
     * Loads the user's food entries for a selected date.
     */
    void loadDailyLog(String username, LocalDate date);
}