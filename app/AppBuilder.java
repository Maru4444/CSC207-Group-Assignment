package app;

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
  private final JPanel cardPanel = new JPanel();
  private final CardLayout cardLayout = new CardLayout();
  private final ViewManagerModel viewManagerModel = new ViewManagerModel();
  private final ViewManager viewManager = new ViewManager(cardPanel, cardLayout, viewManagerModel);

  // 1. Shared Data Access Objects (DAOs)
  private final InMemoryFoodTrackerDataAccessObject foodTrackerDataAccessObject =
      new InMemoryFoodTrackerDataAccessObject();
  private final FileGoalsDataAccessObject goalsDataAccessObject =
      new FileGoalsDataAccessObject("data/goals.json", foodTrackerDataAccessObject);
  //may be able to remove recipe manager from here, since only using goals and food tracker
  private final InMemoryRecipeManagerDataAccessObject recipeManagerDataAccessObject =
      new InMemoryRecipeManagerDataAccessObject();

  // 2. Views & ViewModels
  private NutritionalGoalsMonitorView nutritionalGoalsView;
  private NutritionalGoalsMonitorViewModel nutritionalGoalsViewModel;

  // TODO (Ebuka): Declare View & ViewModel fields here
  // private RecipeCreatorView recipeCreatorView;
  // private RecipeCreatorViewModel recipeCreatorViewModel;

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
   * Placeholder hook for the RecipeCreator view so Main.java can chain it in advance.
   */
  public AppBuilder addRecipeCreatorView() {
    // TODO (Ebuka): Initialize ViewModel & View and add to cardPanel
    // recipeCreatorViewModel = new RecipeCreatorViewModel();
    // recipeCreatorView = new RecipeCreatorView(recipeCreatorViewModel);
    // cardPanel.add(recipeCreatorView, recipeCreatorView.getViewName());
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
   * Placeholder hook for the RecipeCreator use case.
   */
  public AppBuilder addRecipeCreatorUseCase() {
    // TODO (Ebuka): Wire Presenter, Interactor (using recipeManagerDataAccessObject), and Controller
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
}
