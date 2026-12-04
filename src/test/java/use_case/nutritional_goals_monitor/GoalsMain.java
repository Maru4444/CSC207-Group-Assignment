package use_case.nutritional_goals_monitor;

import data_access.InMemoryGoalsDataAccessObject;
import interface_adapters.nutritional_goals_monitor.NutritionalGoalsMonitorController;
import interface_adapters.nutritional_goals_monitor.NutritionalGoalsMonitorPresenter;
import interface_adapters.nutritional_goals_monitor.NutritionalGoalsMonitorViewModel;
import view.NutritionalGoalsMonitorView;

import javax.swing.*;

/**
 * This is a tester of the UI for Nutritional Goals Monitor, can be deleted after.
 * For team members to see
 */
public class GoalsMain {
  public static void main(String[] args) {
    JFrame frame = new JFrame("Nutritional Goals Tracker");
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setSize(450, 400);

    NutritionalGoalsMonitorViewModel viewModel = new NutritionalGoalsMonitorViewModel();
    NutritionalGoalsMonitorView view = new NutritionalGoalsMonitorView(viewModel);

    InMemoryGoalsDataAccessObject dao = new InMemoryGoalsDataAccessObject(
    );
    NutritionalGoalsMonitorPresenter presenter = new NutritionalGoalsMonitorPresenter(viewModel);
    NutritionalGoalsMonitorInputBoundary interactor = new NutritionalGoalsMonitorInteractor(dao, presenter);
    NutritionalGoalsMonitorController controller = new NutritionalGoalsMonitorController(interactor);

    view.setController(controller);

    frame.add(view);
    frame.setVisible(true);
  }
}
