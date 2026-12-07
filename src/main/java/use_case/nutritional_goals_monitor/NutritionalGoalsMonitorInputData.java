package use_case.nutritional_goals_monitor;

/** The Input Data for the Nutritional Goals Monitor. */
public class NutritionalGoalsMonitorInputData {
  private final String username;
  private final double calories;
  private final double protein;
  private final double carbs;
  private final double fat;
  private final GoalWarningStrategy warningStrategy;

  /**
   * Construct the input data.
   *
   * @param username the name of the user
   * @param carbs the target carbs
   * @param protein the target protein
   * @param fat the target fat
   * @param calories the target calories
   * @param warningStrategy the goal mode
   */
  public NutritionalGoalsMonitorInputData(
      String username,
      double calories,
      double protein,
      double carbs,
      double fat,
      GoalWarningStrategy warningStrategy) {
    this.username = username;
    this.calories = calories;
    this.protein = protein;
    this.carbs = carbs;
    this.fat = fat;
    this.warningStrategy = warningStrategy;
  }

  /**
   * Constructs the input data. Overloaded constructor. Gives a default Warning Strategy.
   *
   * @param username the name of the user
   * @param carbs the target carbs
   * @param protein the target protein
   * @param fat the target fat
   * @param calories the target calories
   */
  public NutritionalGoalsMonitorInputData(
      String username, double calories, double protein, double carbs, double fat) {
    this(username, calories, protein, carbs, fat, new StandardHealthWarningStrategy());
  }

  public String getUsername() {
    return username;
  }

  public double getCalories() {
    return calories;
  }

  public double getProtein() {
    return protein;
  }

  public double getCarbs() {
    return carbs;
  }

  public double getFat() {
    return fat;
  }

  public GoalWarningStrategy getWarningStrategy() {
    return warningStrategy;
  }
}
