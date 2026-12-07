package entity;

/** An entity that represents the nutritional goals inputted by the user. */
public class NutritionGoals {
  private final double targetCalories;
  private final double targetProtein;
  private final double targetCarbs;
  private final double targetFat;

  /**
   * Creates a NutritionGoal object with target calories, carbs, proteins and fat.
   *
   * @param targetCalories the target goal calories (kcal) of user
   * @param targetCarbs the target goal carbs (g) of user
   * @param targetFat the target goal fat (g) of user
   * @param targetProtein the target goal protein (g) of user
   */
  public NutritionGoals(
      double targetCalories, double targetProtein, double targetCarbs, double targetFat) {
    this.targetCalories = targetCalories;
    this.targetProtein = targetProtein;
    this.targetCarbs = targetCarbs;
    this.targetFat = targetFat;
  }

  public double getTargetCalories() {
    return targetCalories;
  }

  public double getTargetProtein() {
    return targetProtein;
  }

  public double getTargetCarbs() {
    return targetCarbs;
  }

  public double getTargetFat() {
    return targetFat;
  }
}
