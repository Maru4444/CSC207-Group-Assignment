
package view;

import interface_adapters.ViewManagerModel;
import interface_adapters.ViewManagerModelListener;

import javax.swing.*;
import java.awt.*;
import java.beans.PropertyChangeEvent;

/**
 * Manages navigation between the application's views.
 */
public class ViewManager extends JPanel
        implements ViewManagerModelListener {

    private static final String FOOD_TRACKER = "Food Tracker";
    private static final String GOALS_MONITOR =
            "Nutritional Goals Monitor";
    private static final String RECIPE_MANAGER =
            "Recipe Manager";

    private final CardLayout cardLayout;
    private final JPanel cards;
    private final NutritionalGoalsMonitorView goalsMonitorView;

    public ViewManager(
            ViewManagerModel viewManagerModel,
            FoodTrackerView foodTrackerView,
            NutritionalGoalsMonitorView goalsMonitorView,
            RecipeManagerView recipeManagerView) {

        cardLayout = new CardLayout();
        cards = new JPanel(cardLayout);
        this.goalsMonitorView = goalsMonitorView;

        // Register the three screens.
        cards.add(foodTrackerView, FOOD_TRACKER);
        cards.add(goalsMonitorView, GOALS_MONITOR);
        cards.add(recipeManagerView, RECIPE_MANAGER);

        // Navigation buttons.
        JButton foodTrackerButton =
                new JButton(FOOD_TRACKER);

        JButton goalsButton =
                new JButton(GOALS_MONITOR);

        JButton recipeButton =
                new JButton(RECIPE_MANAGER);

        foodTrackerButton.addActionListener(e ->
                viewManagerModel.setActiveView(FOOD_TRACKER));

        goalsButton.addActionListener(e ->
                viewManagerModel.setActiveView(GOALS_MONITOR));

        recipeButton.addActionListener(e ->
                viewManagerModel.setActiveView(RECIPE_MANAGER));

        JPanel navigationPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER));

        navigationPanel.add(foodTrackerButton);
        navigationPanel.add(goalsButton);
        navigationPanel.add(recipeButton);

        setLayout(new BorderLayout());

        add(navigationPanel, BorderLayout.NORTH);
        add(cards, BorderLayout.CENTER);

        viewManagerModel.addPropertyChangeListener(this);

        cardLayout.show(
                cards,
                viewManagerModel.getActiveView()
        );
    }

    @Override
    public void propertyChange(PropertyChangeEvent evt) {
        if ("activeView".equals(evt.getPropertyName())) {

            String activeView = (String) evt.getNewValue();

            cardLayout.show(cards, activeView);

            // Refresh nutrition progress when opening Goals Monitor.
            if (GOALS_MONITOR.equals(activeView)) {
                goalsMonitorView.refreshProgress();
            }
        }
    }
}