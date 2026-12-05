package use_case.create_recipe;

import entity.Ingredient;
import java.util.List;

/**
 * The Input Data for the Create Recipe use case.
 */
public class CreateRecipeInputData {

    private final String username;
    private final String name;
    private final int servingSize;
    private final List<Ingredient> ingredients;
    private final List<Double> quantities;
    private final List<String> instructions;

    public CreateRecipeInputData(String username, String name, int servingSize,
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
