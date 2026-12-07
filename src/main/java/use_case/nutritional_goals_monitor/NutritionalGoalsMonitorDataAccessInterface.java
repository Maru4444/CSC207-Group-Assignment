package use_case.nutritional_goals_monitor;

import entity.NutritionGoals;
import entity.NutritionInfo;

/** DAO interface for the Nutrition Goals Monitor UseCase. */
public interface NutritionalGoalsMonitorDataAccessInterface {
  /**
   * Saves the user's set nutrition goals.
   *
   * @param username the name of the user
   * @param goals the goal mode chosen
   */
  void saveGoals(String username, NutritionGoals goals);

  /**
   * Returns the user's nutritional goals.
   *
   * @param username the username to look up
   * @return the nutrition goal of the user with the given username
   */
  NutritionGoals getGoals(String username);

  /**
   * Returns the user's consumed total of the day.
   *
   * @param username the username to look up
   * @return Nutrition Info object of today's consumed
   */
  NutritionInfo getTodayConsumed(String username);
}
