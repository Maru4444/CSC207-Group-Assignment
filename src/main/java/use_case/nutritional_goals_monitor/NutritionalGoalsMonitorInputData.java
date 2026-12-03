package use_case.nutritional_goals_monitor;

/**
 * The Input Data for the Nutritional Goals Monitor
 */
public class NutritionalGoalsMonitorInputData {
  private final String username;
  private final double calories;
  private final double protein;
  private final double carbs;
  private final double fat;

  public NutritionalGoalsMonitorInputData(String username, double calories,
                           double protein, double carbs, double fat) {
    this.username = username;
    this.calories = calories;
    this.protein = protein;
    this.carbs = carbs;
    this.fat = fat;
  }

  public String getUsername() { return username; }
  public double getCalories() { return calories; }
  public double getProtein() { return protein; }
  public double getCarbs() { return carbs; }
  public double getFat() { return fat; }
}
