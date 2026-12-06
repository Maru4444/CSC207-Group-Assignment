
package view;

import entity.Recipe;
import entity.Ingredient;
import entity.NutritionInfo;

import interface_adapters.RecipeManager.RecipeManagerController;
import interface_adapters.RecipeManager.RecipeManagerState;
import interface_adapters.RecipeManager.RecipeManagerViewModel;

import javax.swing.*;
import java.awt.*;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * View for creating, editing, and managing recipes.
 */
public class RecipeManagerView extends JPanel implements PropertyChangeListener {

    private final RecipeManagerController controller;
    private final RecipeManagerViewModel viewModel;

    // Saved recipes
    private final DefaultListModel<Recipe> recipeListModel;
    private final JList<Recipe> recipeList;

    // Shared recipe fields (creation and editing)
    private final JTextField createNameField;
    private final JTextField createServingSizeField;
    private final JTextArea instructionsArea;

    // Ingredient fields
    private final JTextField ingredientNameField;
    private final JTextField caloriesField;
    private final JTextField proteinField;
    private final JTextField carbsField;
    private final JTextField fatField;
    private final JTextField quantityField;

    private final JComboBox<Ingredient> ingredientSelector;

    // Ingredients temporarily stored while creating a recipe
    private final List<Ingredient> draftIngredients;
    private final List<Double> draftQuantities;

    // Information labels
    private final JLabel messageLabel;
    private final JLabel nutritionLabel;
    private final JLabel servingSizeLabel;

    // View state
    private boolean updatingRecipeList = false;
    private boolean editMode = false;

    public RecipeManagerView(
            RecipeManagerController controller,
            RecipeManagerViewModel viewModel) {

        this.controller = controller;
        this.viewModel = viewModel;

        recipeListModel = new DefaultListModel<>();
        recipeList = new JList<>(recipeListModel);

        createNameField = new JTextField(15);
        createServingSizeField = new JTextField(5);
        instructionsArea = new JTextArea(5, 20);

        ingredientNameField = new JTextField(12);
        caloriesField = new JTextField(6);
        proteinField = new JTextField(6);
        carbsField = new JTextField(6);
        fatField = new JTextField(6);
        quantityField = new JTextField(6);

        ingredientSelector = new JComboBox<>();

        draftIngredients = new ArrayList<>();
        draftQuantities = new ArrayList<>();

        messageLabel = new JLabel("Welcome to Recipe Manager.");
        nutritionLabel = new JLabel("Nutrition information will appear here.");
        servingSizeLabel = new JLabel("Serving size: ");

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        buildView();

        viewModel.addPropertyChangeListener(this);

        controller.getSavedRecipes();
    }

    /**
     * Builds the main application layout.
     */
    private void buildView() {

        JLabel title = new JLabel(
                "Recipe Creator and Nutrition Tracker",
                SwingConstants.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 22));
        add(title, BorderLayout.NORTH);

        JPanel mainPanel = new JPanel(new GridLayout(1, 2, 10, 10));

        mainPanel.add(buildRecipeListPanel());

        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));

        rightPanel.add(buildRecipeForm());
        rightPanel.add(buildNutritionPanel());

        mainPanel.add(rightPanel);

        add(new JScrollPane(mainPanel), BorderLayout.CENTER);
        add(messageLabel, BorderLayout.SOUTH);
    }

    /**
     * Builds the saved recipe list and its buttons.
     */
    private JPanel buildRecipeListPanel() {

        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Saved Recipes"));

        recipeList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        recipeList.setCellRenderer((list, recipe, index, selected, focused) -> {
            JLabel label = new JLabel(recipe.getName());
            label.setOpaque(true);
            label.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

            if (selected) {
                label.setBackground(list.getSelectionBackground());
                label.setForeground(list.getSelectionForeground());
            } else {
                label.setBackground(list.getBackground());
                label.setForeground(list.getForeground());
            }

            return label;
        });

        recipeList.addListSelectionListener(event -> {
            if (!event.getValueIsAdjusting() && !updatingRecipeList) {
                Recipe selected = recipeList.getSelectedValue();

                if (selected != null) {
                    editMode = false;
                    populateRecipeForm(selected);
                }
            }
        });

        panel.add(new JScrollPane(recipeList), BorderLayout.CENTER);

        JPanel buttons = new JPanel(new GridLayout(0, 2, 5, 5));

        JButton copyButton = new JButton("Copy Recipe");
        JButton deleteButton = new JButton("Delete Recipe");
        JButton editButton = new JButton("Edit Recipe");
        JButton refreshButton = new JButton("Refresh Recipes");

        copyButton.addActionListener(event -> copyRecipe());
        deleteButton.addActionListener(event -> deleteRecipe());
        editButton.addActionListener(event -> beginEditRecipe());
        refreshButton.addActionListener(event -> controller.getSavedRecipes());

        buttons.add(copyButton);
        buttons.add(deleteButton);
        buttons.add(editButton);
        buttons.add(refreshButton);

        panel.add(buttons, BorderLayout.SOUTH);

        return panel;
    }

    /**
     * Builds the shared recipe creation and editing form.
     */
    private JPanel buildRecipeForm() {

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createTitledBorder("Recipe Details"));

        JPanel recipeFields = new JPanel(new GridLayout(0, 2, 5, 5));

        recipeFields.add(new JLabel("Recipe name:"));
        recipeFields.add(createNameField);

        recipeFields.add(new JLabel("Servings:"));
        recipeFields.add(createServingSizeField);

        panel.add(recipeFields);

        instructionsArea.setLineWrap(true);
        instructionsArea.setWrapStyleWord(true);

        JPanel instructionsPanel = new JPanel(new BorderLayout());
        instructionsPanel.setBorder(
                BorderFactory.createTitledBorder("Instructions (one per line)")
        );
        instructionsPanel.add(new JScrollPane(instructionsArea), BorderLayout.CENTER);

        panel.add(instructionsPanel);

        JPanel ingredientFields = new JPanel(new GridLayout(0, 2, 5, 5));
        ingredientFields.setBorder(
                BorderFactory.createTitledBorder("Ingredient Details")
        );

        ingredientFields.add(new JLabel("Ingredient name:"));
        ingredientFields.add(ingredientNameField);

        ingredientFields.add(new JLabel("Calories per 100g:"));
        ingredientFields.add(caloriesField);

        ingredientFields.add(new JLabel("Protein per 100g:"));
        ingredientFields.add(proteinField);

        ingredientFields.add(new JLabel("Carbs per 100g:"));
        ingredientFields.add(carbsField);

        ingredientFields.add(new JLabel("Fat per 100g:"));
        ingredientFields.add(fatField);

        ingredientFields.add(new JLabel("Quantity (grams):"));
        ingredientFields.add(quantityField);

        panel.add(ingredientFields);

        JButton addIngredientButton = new JButton("Add Ingredient");
        addIngredientButton.addActionListener(event -> addIngredient());

        panel.add(addIngredientButton);

        panel.add(new JLabel("Ingredients in this recipe:"));
        panel.add(ingredientSelector);
        JPanel ingredientButtons = createIngredientButtons();

        panel.add(ingredientButtons);

        JButton saveButton = new JButton("Save Recipe");
        saveButton.addActionListener(event -> saveRecipe());

        panel.add(saveButton);

        setRecipeFormEnabled(true);

        return panel;
    }

    private JPanel createIngredientButtons() {
        JPanel ingredientButtons = new JPanel(new GridLayout(1, 2, 5, 5));

        JButton removeIngredientButton = new JButton("Remove Ingredient");
        JButton updateQuantityButton = new JButton("Update Quantity");

        removeIngredientButton.addActionListener(
                event -> removeIngredient()
        );

        updateQuantityButton.addActionListener(
                event -> editIngredientQuantity()
        );

        ingredientButtons.add(removeIngredientButton);
        ingredientButtons.add(updateQuantityButton);
        return ingredientButtons;
    }

    /**
     * Builds the nutrition information panel.
     */
    private JPanel buildNutritionPanel() {

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(
                BorderFactory.createTitledBorder("Nutrition Information")
        );

        JButton totalNutritionButton =
                new JButton("Calculate Total Nutrition");

        JButton perServingButton =
                new JButton("Calculate Nutrition Per Serving");

        totalNutritionButton.addActionListener(event -> getRecipeNutrition());
        perServingButton.addActionListener(event -> getNutritionPerServing());

        panel.add(totalNutritionButton);
        panel.add(perServingButton);
        panel.add(servingSizeLabel);
        panel.add(nutritionLabel);

        return panel;
    }

    /**
     * Enables or disables the shared recipe form.
     */
    private void setRecipeFormEnabled(boolean enabled) {

        createNameField.setEnabled(enabled);
        createServingSizeField.setEnabled(enabled);
        instructionsArea.setEnabled(enabled);

        ingredientNameField.setEnabled(enabled);
        caloriesField.setEnabled(enabled);
        proteinField.setEnabled(enabled);
        carbsField.setEnabled(enabled);
        fatField.setEnabled(enabled);
        quantityField.setEnabled(enabled);
    }

    /**
     * Displays a selected recipe in the shared form.
     */
    private void populateRecipeForm(Recipe recipe) {

        createNameField.setText(recipe.getName());
        createServingSizeField.setText(
                String.valueOf(recipe.getServingSize())
        );

        instructionsArea.setText(
                String.join("\n", recipe.getInstructions())
        );

        setRecipeFormEnabled(editMode);

        updateIngredientSelector(recipe);

        servingSizeLabel.setText(
                "Serving size: " + recipe.getServingSize()
        );

        messageLabel.setText("Selected recipe: " + recipe.getName());
    }

    /**
     * Enters edit mode for the selected recipe.
     */
    private void beginEditRecipe() {

        Recipe recipe = getSelectedRecipe();

        if (recipe == null) {
            return;
        }

        editMode = true;
        setRecipeFormEnabled(true);

        messageLabel.setText(
                "Editing " + recipe.getName()
                        + ". Make changes and click Save Recipe."
        );
    }

    /**
     * Creates a new recipe or updates the selected recipe.
     */
    private void saveRecipe() {

        String name = createNameField.getText().trim();
        String servingInput = createServingSizeField.getText().trim();

        if (name.isEmpty()) {
            showError("Please enter a recipe name.");
            return;
        }

        try {
            int servingSize = Integer.parseInt(servingInput);

            List<String> instructions = Arrays.asList(
                    instructionsArea.getText().split("\\R")
            );

            if (editMode) {

                Recipe selected = getSelectedRecipe();

                if (selected == null) {
                    return;
                }

                controller.editRecipe(
                        selected.getRecipeId(),
                        name,
                        instructions
                );

                controller.editServingSize(
                        selected.getRecipeId(),
                        servingSize
                );

                editMode = false;
                setRecipeFormEnabled(false);

                messageLabel.setText("Recipe changes saved successfully!");

            } else {

                Recipe recipe = new Recipe(name, servingSize);
                recipe.editInstructions(instructions);

                for (int i = 0; i < draftIngredients.size(); i++) {
                    recipe.addIngredient(
                            draftIngredients.get(i),
                            draftQuantities.get(i)
                    );
                }

                controller.addRecipe(recipe);

                clearCreateForm();

                messageLabel.setText("Recipe saved successfully!");
            }

        } catch (NumberFormatException exception) {
            showError("Please enter a valid numerical serving size.");
        } catch (IllegalArgumentException exception) {
            showError(exception.getMessage());
        }
    }

    /**
     * Adds an ingredient to a new recipe or selected existing recipe.
     */
    private void addIngredient() {

        try {
            String name = ingredientNameField.getText().trim();

            if (name.isEmpty()) {
                showError("Enter an ingredient name.");
                return;
            }

            double calories = Double.parseDouble(caloriesField.getText().trim());
            double protein = Double.parseDouble(proteinField.getText().trim());
            double carbs = Double.parseDouble(carbsField.getText().trim());
            double fat = Double.parseDouble(fatField.getText().trim());
            double quantity = Double.parseDouble(quantityField.getText().trim());

            NutritionInfo nutrition = new NutritionInfo(
                    calories, protein, carbs, fat
            );

            Ingredient ingredient = new Ingredient(name, "MANUAL", nutrition);

            if (editMode) {

                Recipe selected = getSelectedRecipe();

                if (selected == null) {
                    return;
                }

                controller.addIngredient(
                        selected.getRecipeId(),
                        ingredient,
                        quantity
                );

                messageLabel.setText("Ingredient added to saved recipe.");

            } else {

                Recipe validationRecipe = new Recipe("Temporary Recipe", 1);
                validationRecipe.addIngredient(ingredient, quantity);

                draftIngredients.add(ingredient);
                draftQuantities.add(quantity);

                ingredientSelector.addItem(ingredient);

                messageLabel.setText(
                        "Ingredient added. It will be saved with the recipe."
                );
            }

            clearIngredientFields();

        } catch (NumberFormatException exception) {
            showError("Enter valid numbers for nutrition and quantity.");
        } catch (IllegalArgumentException exception) {
            showError(exception.getMessage());
        }
    }

    /**
     * Clears the ingredient entry fields.
     */
    private void clearIngredientFields() {
        ingredientNameField.setText("");
        caloriesField.setText("");
        proteinField.setText("");
        carbsField.setText("");
        fatField.setText("");
        quantityField.setText("");
    }

    /**
     * Clears the form after creating a new recipe.
     */
    private void clearCreateForm() {

        createNameField.setText("");
        createServingSizeField.setText("");
        instructionsArea.setText("");

        clearIngredientFields();

        draftIngredients.clear();
        draftQuantities.clear();

        ingredientSelector.removeAllItems();

        editMode = false;
        setRecipeFormEnabled(true);
    }

    /**
     * Copies the selected recipe.
     */
    private void copyRecipe() {
        Recipe recipe = getSelectedRecipe();

        if (recipe != null) {
            controller.copyRecipe(recipe.getRecipeId());
        }
    }


    private void deleteRecipe() {

        Recipe recipe = getSelectedRecipe();

        if (recipe == null) {
            return;
        }

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete " + recipe.getName() + "?",
                "Delete Recipe",
                JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {
            controller.deleteRecipe(recipe.getRecipeId());
            clearCreateForm();
        }
    }


    private void removeIngredient() {
        if (!editMode) {
            showError("Click Edit Recipe before removing ingredients.");
            return;
        }

        Recipe recipe = getSelectedRecipe();
        if (recipe == null) {
            return;
        }

        Ingredient ingredient =
                (Ingredient) ingredientSelector.getSelectedItem();

        if (ingredient == null) {
            showError("Please select an ingredient to remove.");
            return;
        }

        int confirmation = JOptionPane.showConfirmDialog(
                this,
                "Remove " + ingredient.getName() + " from this recipe?",
                "Confirm Removal",
                JOptionPane.YES_NO_OPTION
        );

        if (confirmation == JOptionPane.YES_OPTION) {
            controller.removeIngredient(recipe.getRecipeId(), ingredient);
        }
    }

    /**
     * Updates the quantity of an ingredient.
     */
    private void editIngredientQuantity() {
        if (!editMode) {
            showError("Click Edit Recipe before updating ingredient quantities.");
            return;
        }

        Recipe recipe = getSelectedRecipe();
        if (recipe == null) {
            return;
        }

        Ingredient ingredient =
                (Ingredient) ingredientSelector.getSelectedItem();

        if (ingredient == null) {
            showError("Please select an ingredient.");
            return;
        }

        try {
            double newQuantity = Double.parseDouble(quantityField.getText());

            if (newQuantity <= 0) {
                showError("Quantity must be greater than zero.");
                return;
            }

            controller.editIngredientQuantity(
                    recipe.getRecipeId(),
                    ingredient,
                    newQuantity
            );

        } catch (NumberFormatException e) {
            showError("Please enter a valid quantity.");
        }
    }

    /**
     * Displays the selected recipe's total nutrition.
     */
    private void getRecipeNutrition() {

        Recipe recipe = getSelectedRecipe();

        if (recipe != null) {
            controller.getRecipeNutrition(recipe.getRecipeId());
        }
    }

    /**
     * Displays the selected recipe's nutrition per serving.
     */
    private void getNutritionPerServing() {

        Recipe recipe = getSelectedRecipe();

        if (recipe != null) {
            controller.getNutritionPerServing(recipe.getRecipeId());
        }
    }

    /**
     * Returns the currently selected recipe.
     */
    private Recipe getSelectedRecipe() {

        Recipe recipe = recipeList.getSelectedValue();

        if (recipe == null) {
            showError("Please select a recipe first.");
        }

        return recipe;
    }

    /**
     * Updates the ingredient dropdown.
     */
    private void updateIngredientSelector(Recipe recipe) {

        ingredientSelector.removeAllItems();

        for (Ingredient ingredient : recipe.getIngredients()) {
            ingredientSelector.addItem(ingredient);
        }

        ingredientSelector.setRenderer((list, ingredient, index, selected, focused) -> {

            JLabel label = new JLabel(ingredient.getName());
            label.setOpaque(true);

            if (selected) {
                label.setBackground(list.getSelectionBackground());
                label.setForeground(list.getSelectionForeground());
            } else {
                label.setBackground(list.getBackground());
                label.setForeground(list.getForeground());
            }

            return label;
        });
    }

    /**
     * Updates the view when the ViewModel changes.
     */
    @Override
    public void propertyChange(PropertyChangeEvent event) {

        if ("state".equals(event.getPropertyName())) {
            SwingUtilities.invokeLater(this::refreshView);
        }
    }

    /**
     * Refreshes the saved recipe list without losing the selection.
     */
    private void refreshView() {

        RecipeManagerState state = viewModel.getState();

        String selectedId = null;

        Recipe previousSelection = recipeList.getSelectedValue();

        if (previousSelection != null) {
            selectedId = previousSelection.getRecipeId();
        }

        if (state.getRecipe() != null) {
            selectedId = state.getRecipe().getRecipeId();
        }

        updatingRecipeList = true;

        try {
            recipeListModel.clear();

            for (Recipe recipe : state.getRecipes()) {
                recipeListModel.addElement(recipe);
            }

            if (selectedId != null) {
                for (int i = 0; i < recipeListModel.size(); i++) {

                    Recipe recipe = recipeListModel.getElementAt(i);

                    if (recipe.getRecipeId().equals(selectedId)) {
                        recipeList.setSelectedIndex(i);
                        break;
                    }
                }
            }
        } finally {
            updatingRecipeList = false;
        }

        Recipe selected = recipeList.getSelectedValue();

        if (selected != null) {
            populateRecipeForm(selected);
        }

        if (state.getNutritionInfo() != null) {
            displayNutrition(state.getNutritionInfo());
        }

        if (state.getMessage() != null) {
            messageLabel.setText(state.getMessage());
        }
    }

    /**
     * Displays nutrition information.
     */
    private void displayNutrition(NutritionInfo nutrition) {

        nutritionLabel.setText(String.format(
                "<html>Calories: %.2f kcal<br>" +
                        "Protein: %.2f g<br>" +
                        "Carbohydrates: %.2f g<br>" +
                        "Fat: %.2f g</html>",
                nutrition.getCalories(),
                nutrition.getProtein(),
                nutrition.getCarbs(),
                nutrition.getFat()
        ));
    }

    /**
     * Displays an error dialog.
     */
    private void showError(String message) {

        JOptionPane.showMessageDialog(
                this,
                message,
                "Recipe Manager Error",
                JOptionPane.ERROR_MESSAGE
        );
    }
}
