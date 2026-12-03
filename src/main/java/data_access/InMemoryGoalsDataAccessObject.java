package data_access;

import entity.NutritionGoals;
import entity.NutritionInfo;
import use_case.nutritional_goals_monitor.NutritionalGoalsMonitorDataAccessInterface;

import java.util.HashMap;
import java.util.Map;

/* Goal of this class is to test UseCase 3 for the time being, removable
Based on the in lab one
 */
public class InMemoryGoalsDataAccessObject implements NutritionalGoalsMonitorDataAccessInterface {
    private final Map<String, NutritionGoals> goalsByUser = new HashMap<>();

    @Override
    public void saveGoals(String username, NutritionGoals goals) {
        goalsByUser.put(username, goals);
    }

    @Override
    public NutritionGoals getGoals(String username) {
        return goalsByUser.getOrDefault(username, new NutritionGoals(2000, 150, 200, 65));
    }

    @Override
    public NutritionInfo getTodayConsumed(String username) {
        // Sample consumed values so you can see progress calculations in the UI
        return new NutritionInfo(1150, 85, 120, 32);
    }
}
