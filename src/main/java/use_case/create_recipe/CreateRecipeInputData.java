package use_case.create_recipe;

import entity.Ingredient;
import java.util.List;

/** The Input Data for the Create Recipe use case. */
public class CreateRecipeInputData {

  private final String username;
  private final String name;
  private final int servingSize;
  private final List<Ingredient> ingredients;
  private final List<Double> quantities;
  private final List<String> instructions;

  /**
   * Creates the input data for the recipe.
   *
   * @param instructions instructions to put into the recipe
   * @param username the username of the user
   * @param ingredients the ingredients to include in the recipe
   * @param name the name of the recipe
   * @param quantities the quantity of the recipe
   * @param servingSize each serving size
   */
  public CreateRecipeInputData(
      String username,
      String name,
      int servingSize,
      List<Ingredient> ingredients,
      List<Double> quantities,
      List<String> instructions) {
    this.username = username;
    this.name = name;
    this.servingSize = servingSize;
    this.ingredients = ingredients;
    this.quantities = quantities;
    this.instructions = instructions;
  }

  public String getUsername() {
    return username;
  }

  public String getName() {
    return name;
  }

  public int getServingSize() {
    return servingSize;
  }

  public List<Ingredient> getIngredients() {
    return ingredients;
  }

  public List<Double> getQuantities() {
    return quantities;
  }

  public List<String> getInstructions() {
    return instructions;
  }
}
