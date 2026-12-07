package interface_adapters.nutritional_goals_monitor;

/** Stores the state of the Nutritional Goals Monitor view. */
public class NutritionalGoalsMonitorState {
  private String username = "default_user";
  private double targetCalories;
  private double targetProtein;
  private double targetCarbs;
  private double targetFat;

  private double consumedCalories;
  private double consumedProtein;
  private double consumedCarbs;
  private double consumedFat;

  private double remainingCalories;
  private double remainingProtein;
  private double remainingCarbs;
  private double remainingFat;

  private String errorMessage;
  private String warningMessage;

  // Getters & Setters
  public String getUsername() {
    return username;
  }

  public void setUsername(String username) {
    this.username = username;
  }

  public double getTargetCalories() {
    return targetCalories;
  }

  public void setTargetCalories(double targetCalories) {
    this.targetCalories = targetCalories;
  }

  public double getTargetProtein() {
    return targetProtein;
  }

  public void setTargetProtein(double targetProtein) {
    this.targetProtein = targetProtein;
  }

  public double getTargetCarbs() {
    return targetCarbs;
  }

  public void setTargetCarbs(double targetCarbs) {
    this.targetCarbs = targetCarbs;
  }

  public double getTargetFat() {
    return targetFat;
  }

  public void setTargetFat(double targetFat) {
    this.targetFat = targetFat;
  }

  public double getConsumedCalories() {
    return consumedCalories;
  }

  public void setConsumedCalories(double consumedCalories) {
    this.consumedCalories = consumedCalories;
  }

  public double getConsumedProtein() {
    return consumedProtein;
  }

  public void setConsumedProtein(double consumedProtein) {
    this.consumedProtein = consumedProtein;
  }

  public double getConsumedCarbs() {
    return consumedCarbs;
  }

  public void setConsumedCarbs(double consumedCarbs) {
    this.consumedCarbs = consumedCarbs;
  }

  public double getConsumedFat() {
    return consumedFat;
  }

  public void setConsumedFat(double consumedFat) {
    this.consumedFat = consumedFat;
  }

  public double getRemainingCalories() {
    return remainingCalories;
  }

  public void setRemainingCalories(double remainingCalories) {
    this.remainingCalories = remainingCalories;
  }

  public double getRemainingProtein() {
    return remainingProtein;
  }

  public void setRemainingProtein(double remainingProtein) {
    this.remainingProtein = remainingProtein;
  }

  public double getRemainingCarbs() {
    return remainingCarbs;
  }

  public void setRemainingCarbs(double remainingCarbs) {
    this.remainingCarbs = remainingCarbs;
  }

  public double getRemainingFat() {
    return remainingFat;
  }

  public void setRemainingFat(double remainingFat) {
    this.remainingFat = remainingFat;
  }

  public String getErrorMessage() {
    return errorMessage;
  }

  public void setErrorMessage(String errorMessage) {
    this.errorMessage = errorMessage;
  }

  public String getWarningMessage() {
    return warningMessage;
  }

  public void setWarningMessage(String warningMessage) {
    this.warningMessage = warningMessage;
  }
}
