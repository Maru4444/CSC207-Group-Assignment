package app;

import data_access.CreateRecipeDataAccessAdapter;
import data_access.FileGoalsDataAccessObject;
import data_access.InMemoryFoodTrackerDataAccessObject;
import data_access.InMemoryRecipeManagerDataAccessObject;
import data_access.UsdaFoodDataAccessObject;

import interface_adapters.ViewManagerModel;
import interface_adapters.create_recipe.CreateRecipeController;
import interface_adapters.create_recipe.CreateRecipePresenter;
import interface_adapters.create_recipe.CreateRecipeViewModel;
import interface_adapters.nutritional_goals_monitor.NutritionalGoalsMonitorController;
import interface_adapters.nutritional_goals_monitor.NutritionalGoalsMonitorPresenter;
import interface_adapters.nutritional_goals_monitor.NutritionalGoalsMonitorViewModel;

import use_case.create_recipe.CreateRecipeInputBoundary;
import use_case.create_recipe.CreateRecipeInteractor;
import use_case.create_recipe.CreateRecipeOutputBoundary;
import use_case.create_recipe.FoodDataAccessInterface;
import use_case.create_recipe.RecipeDataAccessInterface;
import use_case.nutritional_goals_monitor.NutritionalGoalsMonitorInputBoundary;
import use_case.nutritional_goals_monitor.NutritionalGoalsMonitorInteractor;
import use_case.nutritional_goals_monitor.NutritionalGoalsMonitorOutputBoundary;

import view.CreateRecipeView;
import data_access.FileGoalsDataAccessObject;
import data_access.InMemoryFoodTrackerDataAccessObject;
import data_access.InMemoryRecipeManagerDataAccessObject;
import interface_adapters.ViewManagerModel;
import interface_adapters.nutritional_goals_monitor.NutritionalGoalsMonitorController;
import interface_adapters.nutritional_goals_monitor.NutritionalGoalsMonitorPresenter;
import interface_adapters.nutritional_goals_monitor.NutritionalGoalsMonitorViewModel;
import use_case.nutritional_goals_monitor.NutritionalGoalsMonitorInputBoundary;
import use_case.nutritional_goals_monitor.NutritionalGoalsMonitorInteractor;
import use_case.nutritional_goals_monitor.NutritionalGoalsMonitorOutputBoundary;
import view.NutritionalGoalsMonitorView;
import view.ViewManager;

import javax.swing.*;
import java.awt.*;

public class AppBuilder {
    // Replace with the logged-in user once we have a login/dashboard.
    private static final String CURRENT_USERNAME = "demo_user";

    private final JPanel cardPanel = new JPanel();
    private final CardLayout cardLayout = new CardLayout();
    private final ViewManagerModel viewManagerModel = new ViewManagerModel();
    private final ViewManager viewManager = new ViewManager(cardPanel, cardLayout, viewManagerModel);

    // 1. Shared Data Access Objects (DAOs)
    private final InMemoryFoodTrackerDataAccessObject foodTrackerDataAccessObject =
            new InMemoryFoodTrackerDataAccessObject();
    private final FileGoalsDataAccessObject goalsDataAccessObject =
            new FileGoalsDataAccessObject("data/goals.json", foodTrackerDataAccessObject);
    private final InMemoryRecipeManagerDataAccessObject recipeManagerDataAccessObject =
            new InMemoryRecipeManagerDataAccessObject();
    private final FoodDataAccessInterface foodDataAccessObject =
            new UsdaFoodDataAccessObject(readUsdaApiKey());

    // 2. Views & ViewModels
    private NutritionalGoalsMonitorView nutritionalGoalsView;
    private NutritionalGoalsMonitorViewModel nutritionalGoalsViewModel;

    private CreateRecipeView createRecipeView;
    private CreateRecipeViewModel createRecipeViewModel;

    public AppBuilder() {
        cardPanel.setLayout(cardLayout);
    }

    // 3. View Registration Methods
    public AppBuilder addNutritionalGoalsView() {
        nutritionalGoalsViewModel = new NutritionalGoalsMonitorViewModel();
        nutritionalGoalsView = new NutritionalGoalsMonitorView(nutritionalGoalsViewModel);
        cardPanel.add(nutritionalGoalsView, nutritionalGoalsView.getViewName());
        return this;
    }

    /**
     * Adds the Create Recipe view to the card panel.
     */
    public AppBuilder addRecipeCreatorView() {
        createRecipeViewModel = new CreateRecipeViewModel();
        createRecipeView = new CreateRecipeView(createRecipeViewModel);
        cardPanel.add(createRecipeView, createRecipeView.getViewName());
        return this;
    }

    // 4. Use Case Wiring Methods
    public AppBuilder addNutritionalGoalsUseCase() {
        final NutritionalGoalsMonitorOutputBoundary presenter =
                new NutritionalGoalsMonitorPresenter(nutritionalGoalsViewModel);
        final NutritionalGoalsMonitorInputBoundary interactor =
                new NutritionalGoalsMonitorInteractor(goalsDataAccessObject, presenter);
        final NutritionalGoalsMonitorController controller =
                new NutritionalGoalsMonitorController(interactor);

        nutritionalGoalsView.setController(controller);
        return this;
    }

    /**
     * Wires the Create Recipe use case. Call addRecipeCreatorView() first.
     */
    public AppBuilder addRecipeCreatorUseCase() {
        final RecipeDataAccessInterface recipeDataAccess =
                new CreateRecipeDataAccessAdapter(recipeManagerDataAccessObject);
        final CreateRecipeOutputBoundary presenter =
                new CreateRecipePresenter(createRecipeViewModel);
        final CreateRecipeInputBoundary interactor =
                new CreateRecipeInteractor(recipeDataAccess, foodDataAccessObject, presenter);
        final CreateRecipeController controller =
                new CreateRecipeController(interactor);

        createRecipeView.setCreateRecipeController(controller);
        createRecipeView.setUsername(CURRENT_USERNAME);
        return this;
    }

    public JFrame build() {
        final JFrame application = new JFrame("Recipe Creator & Nutrition Tracker");
        application.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        application.add(cardPanel);

        // Start on the Nutritional Goals view until a main dashboard/nav bar is added
        viewManagerModel.setState(nutritionalGoalsView.getViewName());
        viewManagerModel.notifyViewChanged();

        return application;
    }

    /**
     * Reads the USDA API key from the USDA_API_KEY environment variable,
     * falling back to the rate-limited DEMO_KEY.
     */
    private static String readUsdaApiKey() {
        final String key = System.getenv("USDA_API_KEY");
        return key == null || key.isBlank() ? "DEMO_KEY" : key;
    }
}
