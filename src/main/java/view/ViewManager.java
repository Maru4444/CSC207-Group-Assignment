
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

    private final CardLayout cardLayout;
    private final JPanel cards;

    public ViewManager(
            ViewManagerModel viewManagerModel,
            FoodTrackerView foodTrackerView,
            NutritionalGoalsMonitorView goalsMonitorView) {

        cardLayout = new CardLayout();
        cards = new JPanel(cardLayout);

        cards.add(foodTrackerView, FOOD_TRACKER);
        cards.add(goalsMonitorView, GOALS_MONITOR);

        JButton foodTrackerButton =
                new JButton(FOOD_TRACKER);

        JButton goalsButton =
                new JButton(GOALS_MONITOR);

        foodTrackerButton.addActionListener(e ->
                viewManagerModel.setActiveView(FOOD_TRACKER));

        goalsButton.addActionListener(e ->
                viewManagerModel.setActiveView(GOALS_MONITOR));

        JPanel navigationPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER));

        navigationPanel.add(foodTrackerButton);
        navigationPanel.add(goalsButton);

        setLayout(new BorderLayout());

        add(navigationPanel, BorderLayout.NORTH);
        add(cards, BorderLayout.CENTER);

        viewManagerModel.addPropertyChangeListener(this);

        cardLayout.show(cards, viewManagerModel.getActiveView());
    }

    @Override
    public void propertyChange(PropertyChangeEvent evt) {
        if ("activeView".equals(evt.getPropertyName())) {
            cardLayout.show(
                    cards,
                    (String) evt.getNewValue());
        }
    }
}