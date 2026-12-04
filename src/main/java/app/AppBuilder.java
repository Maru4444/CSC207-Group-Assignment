
package app;

import data_access.InMemoryFoodTrackerDataAccessObject;
import data_access.InMemoryGoalsDataAccessObject;

import interface_adapters.ViewManagerModel;

import interface_adapters.food_tracker.FoodTrackerController;
import interface_adapters.food_tracker.FoodTrackerPresenter;
import interface_adapters.food_tracker.FoodTrackerViewModel;

import interface_adapters.nutritional_goals_monitor.NutritionalGoalsMonitorController;
import interface_adapters.nutritional_goals_monitor.NutritionalGoalsMonitorPresenter;
import interface_adapters.nutritional_goals_monitor.NutritionalGoalsMonitorViewModel;

import use_case.food_tracker.FoodTrackerInteractor;
import use_case.nutritional_goals_monitor.NutritionalGoalsMonitorInteractor;

import view.FoodTrackerView;
import view.NutritionalGoalsMonitorView;
import view.ViewManager;

import javax.swing.*;

public class AppBuilder {

    public JFrame build() {

        // View Manager Model
        ViewManagerModel viewManagerModel =
                new ViewManagerModel();

        // Food Tracker
        FoodTrackerViewModel foodTrackerViewModel =
                new FoodTrackerViewModel();

        FoodTrackerPresenter foodTrackerPresenter =
                new FoodTrackerPresenter(foodTrackerViewModel);

        InMemoryFoodTrackerDataAccessObject foodTrackerDataAccess =
                new InMemoryFoodTrackerDataAccessObject();

        FoodTrackerInteractor foodTrackerInteractor =
                new FoodTrackerInteractor(
                        foodTrackerDataAccess,
                        foodTrackerPresenter
                );

        FoodTrackerController foodTrackerController =
                new FoodTrackerController(foodTrackerInteractor);

        FoodTrackerView foodTrackerView =
                new FoodTrackerView(foodTrackerViewModel);

        foodTrackerView.setController(foodTrackerController);

        // Nutritional Goals Monitor
        NutritionalGoalsMonitorViewModel goalsViewModel =
                new NutritionalGoalsMonitorViewModel();

        NutritionalGoalsMonitorPresenter goalsPresenter =
                new NutritionalGoalsMonitorPresenter(goalsViewModel);

        InMemoryGoalsDataAccessObject goalsDataAccess =
                new InMemoryGoalsDataAccessObject();

        NutritionalGoalsMonitorInteractor goalsInteractor =
                new NutritionalGoalsMonitorInteractor(
                        goalsDataAccess,
                        goalsPresenter
                );

        NutritionalGoalsMonitorController goalsController =
                new NutritionalGoalsMonitorController(goalsInteractor);

        NutritionalGoalsMonitorView goalsView =
                new NutritionalGoalsMonitorView(goalsViewModel);

        goalsView.setController(goalsController);

        // View Manager
        ViewManager viewManager =
                new ViewManager(
                        viewManagerModel,
                        foodTrackerView,
                        goalsView
                );

        // Application Window
        JFrame frame = new JFrame("Recipe Creator and Nutrition Tracker");

        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.setContentPane(viewManager);
        frame.setSize(900, 650);
        frame.setLocationRelativeTo(null);

        return frame;
    }
}