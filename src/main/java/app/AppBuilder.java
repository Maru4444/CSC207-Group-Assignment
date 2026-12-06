
package app;

import data_access.FileGoalsDataAccessObject;
import data_access.InMemoryFoodTrackerDataAccessObject;
import data_access.InMemoryRecipeManagerDataAccessObject;

import interface_adapters.ViewManagerModel;

import interface_adapters.food_tracker.FoodTrackerController;
import interface_adapters.food_tracker.FoodTrackerPresenter;
import interface_adapters.food_tracker.FoodTrackerViewModel;

import interface_adapters.nutritional_goals_monitor.NutritionalGoalsMonitorController;
import interface_adapters.nutritional_goals_monitor.NutritionalGoalsMonitorPresenter;
import interface_adapters.nutritional_goals_monitor.NutritionalGoalsMonitorViewModel;

import interface_adapters.RecipeManager.RecipeManagerController;
import interface_adapters.RecipeManager.RecipeManagerPresenter;
import interface_adapters.RecipeManager.RecipeManagerViewModel;

import use_case.food_tracker.FoodTrackerInteractor;
import use_case.nutritional_goals_monitor.NutritionalGoalsMonitorInteractor;
import use_case.RecipeManager.RecipeManagerInteractor;

import view.FoodTrackerView;
import view.NutritionalGoalsMonitorView;
import view.RecipeManagerView;
import view.ViewManager;

import javax.swing.*;

public class AppBuilder {

    private final ViewManagerModel viewManagerModel =
            new ViewManagerModel();

    // Shared data access objects
    private final InMemoryFoodTrackerDataAccessObject foodTrackerDataAccessObject =
            new InMemoryFoodTrackerDataAccessObject();

    private final FileGoalsDataAccessObject goalsDataAccessObject =
            new FileGoalsDataAccessObject(
                    "data/goals.json",
                    foodTrackerDataAccessObject
            );

    private final InMemoryRecipeManagerDataAccessObject recipeManagerDataAccessObject =
            new InMemoryRecipeManagerDataAccessObject();

    // Food Tracker
    private FoodTrackerView foodTrackerView;
    private FoodTrackerViewModel foodTrackerViewModel;

    // Nutritional Goals Monitor
    private NutritionalGoalsMonitorView nutritionalGoalsView;
    private NutritionalGoalsMonitorViewModel nutritionalGoalsViewModel;

    // Recipe Manager
    private RecipeManagerView recipeManagerView;
    private RecipeManagerViewModel recipeManagerViewModel;
    // ---------------- FOOD TRACKER ----------------

    public AppBuilder addFoodTrackerView() {
        foodTrackerViewModel = new FoodTrackerViewModel();
        foodTrackerView = new FoodTrackerView(foodTrackerViewModel);
        return this;
    }

    public AppBuilder addFoodTrackerUseCase() {
        FoodTrackerPresenter presenter =
                new FoodTrackerPresenter(foodTrackerViewModel);

        FoodTrackerInteractor interactor =
                new FoodTrackerInteractor(
                        foodTrackerDataAccessObject,
                        presenter
                );

        FoodTrackerController controller =
                new FoodTrackerController(interactor);

        foodTrackerView.setController(controller);
        return this;
    }

    // ---------------- NUTRITIONAL GOALS MONITOR ----------------

    public AppBuilder addNutritionalGoalsView() {
        nutritionalGoalsViewModel =
                new NutritionalGoalsMonitorViewModel();

        nutritionalGoalsView =
                new NutritionalGoalsMonitorView(
                        nutritionalGoalsViewModel
                );

        return this;
    }

    public AppBuilder addNutritionalGoalsUseCase() {
        NutritionalGoalsMonitorPresenter presenter =
                new NutritionalGoalsMonitorPresenter(
                        nutritionalGoalsViewModel
                );

        NutritionalGoalsMonitorInteractor interactor =
                new NutritionalGoalsMonitorInteractor(
                        goalsDataAccessObject,
                        presenter
                );

        NutritionalGoalsMonitorController controller =
                new NutritionalGoalsMonitorController(interactor);

        nutritionalGoalsView.setController(controller);
        return this;
    }

    // ---------------- RECIPE MANAGER ----------------

    public AppBuilder addRecipeCreatorView() {
        recipeManagerViewModel = new RecipeManagerViewModel();
        return this;
    }

    public AppBuilder addRecipeCreatorUseCase() {
        RecipeManagerPresenter presenter =
                new RecipeManagerPresenter(recipeManagerViewModel);

        RecipeManagerInteractor interactor =
                new RecipeManagerInteractor(
                        recipeManagerDataAccessObject,
                        presenter
                );

        RecipeManagerController controller =
                new RecipeManagerController(interactor);

        recipeManagerView =
                new RecipeManagerView(
                        controller,
                        recipeManagerViewModel
                );

        return this;
    }

    // ---------------- BUILD APPLICATION ----------------

    public JFrame build() {

        ViewManager viewManager = new ViewManager(
                viewManagerModel,
                foodTrackerView,
                nutritionalGoalsView,
                recipeManagerView
        );

        JFrame application =
                new JFrame("Recipe Creator & Nutrition Tracker");

        application.setDefaultCloseOperation(
                WindowConstants.EXIT_ON_CLOSE
        );

        application.setContentPane(viewManager);

        viewManagerModel.setActiveView("Food Tracker");

        return application;
    }
}